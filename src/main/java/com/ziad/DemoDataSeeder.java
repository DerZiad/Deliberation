package com.ziad;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.ziad.enums.Gender;
import com.ziad.models.AcademicYear;
import com.ziad.models.CourseModule;
import com.ziad.models.Institution;
import com.ziad.models.OnlineRegistration;
import com.ziad.models.Professor;
import com.ziad.models.Program;
import com.ziad.models.Semester;
import com.ziad.repositories.AcademicYearRepository;
import com.ziad.repositories.InstitutionRepository;
import com.ziad.repositories.ModuleRepository;
import com.ziad.repositories.OnlineRegistrationRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.SemesterRepository;
import com.ziad.services.interfaces.AdministrativeEnrollmentInterface;
import com.ziad.services.interfaces.ElementInterface;
import com.ziad.services.interfaces.EnrollmentInterface;
import com.ziad.services.interfaces.InstitutionInterface;
import com.ziad.services.interfaces.ModuleInterface;
import com.ziad.services.interfaces.ProfessorManagementInterface;
import com.ziad.services.interfaces.ProgramInterface;
import com.ziad.utilities.Algorithms;

/**
 * Fills an empty database with a small, English sample data set so the
 * application can be explored right after {@code docker compose up}.
 *
 * Enabled with {@code com.ziad.demo-data=true} (env {@code DEMO_DATA=true}).
 * Runs only when no institution exists yet.
 */
@Component
public class DemoDataSeeder {

	private static final Logger LOG = LoggerFactory.getLogger(DemoDataSeeder.class);

	@Value("${com.ziad.demo-data:false}")
	private boolean enabled;

	@Autowired
	private PlatformTransactionManager transactionManager;
	@Autowired
	private InstitutionInterface institutionService;
	@Autowired
	private ProfessorManagementInterface professorService;
	@Autowired
	private ProgramInterface programService;
	@Autowired
	private ModuleInterface moduleService;
	@Autowired
	private ElementInterface elementService;
	@Autowired
	private EnrollmentInterface enrollmentService;
	@Autowired
	private AdministrativeEnrollmentInterface administrativeEnrollmentService;
	@Autowired
	private Algorithms algorithms;

	@Autowired
	private InstitutionRepository institutionRepository;
	@Autowired
	private ProfessorRepository professorRepository;
	@Autowired
	private ProgramRepository programRepository;
	@Autowired
	private SemesterRepository semesterRepository;
	@Autowired
	private ModuleRepository moduleRepository;
	@Autowired
	private OnlineRegistrationRepository onlineRegistrationRepository;
	@Autowired
	private AcademicYearRepository academicYearRepository;

	/** Runs once the application (and its own start-up data) is ready. */
	@EventListener(ApplicationReadyEvent.class)
	public void seed() {
		if (!enabled || !institutionRepository.findAll().isEmpty()) {
			return;
		}
		LOG.info("Seeding demo data...");
		TransactionTemplate tx = new TransactionTemplate(transactionManager);
		try {
			tx.executeWithoutResult(s -> seedStructure());
			tx.executeWithoutResult(s -> seedModules());
			tx.executeWithoutResult(s -> seedRegistrations());
			enrollRegistrations(tx);
			LOG.info("Demo data ready.");
		} catch (RuntimeException e) {
			LOG.warn("Demo data could not be fully created: {}", e.getMessage());
		}
	}

	private void seedStructure() {
		institutionService.createInstitution("Faculty of Sciences");
		institutionService.createInstitution("School of Engineering");

		professorService.createProfessor("Alice", "Martin", "alice.martin@deliberation.local");
		professorService.createProfessor("David", "Brown", "david.brown@deliberation.local");
		professorService.createProfessor("Sarah", "Johnson", "sarah.johnson@deliberation.local");
		professorService.createProfessor("Michael", "Lee", "michael.lee@deliberation.local");

		Institution faculty = institution("Faculty of Sciences");
		Institution engineering = institution("School of Engineering");
		programService.createProgram(faculty.getId_institution(), "Computer Science", professor("Martin").getId_professor(), 6);
		programService.createProgram(faculty.getId_institution(), "Applied Mathematics", professor("Brown").getId_professor(), 6);
		programService.createProgram(engineering.getId_institution(), "Software Engineering", null, 4);
	}

	private void seedModules() {
		Program cs = program("Computer Science");
		List<Semester> semesters = semesterRepository.getSemesterOrderProgram(cs).stream()
				.sorted(Comparator.comparingInt(Semester::getOrder)).collect(Collectors.toList());
		Semester s1 = semesters.get(0);
		Semester s2 = semesters.get(1);

		long martin = professor("Martin").getId_professor();
		long johnson = professor("Johnson").getId_professor();
		long lee = professor("Lee").getId_professor();

		// single-element modules
		moduleService.createModule(s1.getId_semester(), martin, "Introduction to Programming", 1);
		moduleService.createModule(s1.getId_semester(), lee, "Discrete Mathematics", 1);
		moduleService.createModule(s2.getId_semester(), johnson, "Data Structures", 1);
		// composed module with two elements
		moduleService.createModule(s1.getId_semester(), johnson, "Computer Systems", 0);
		CourseModule systems = moduleRepository.findAll().stream()
				.filter(m -> "Computer Systems".equals(m.getModule_label())).findFirst().orElseThrow();
		elementService.createElement(systems.getId_module(), johnson, "Computer Architecture", 1d, 10d);
		elementService.createElement(systems.getId_module(), lee, "Operating Systems", 1d, 10d);
	}

	private void seedRegistrations() {
		long faculty = institution("Faculty of Sciences").getId_institution();
		String[][] students = {
				{ "Emma", "Wilson", "F", "2004-03-14", "Casablanca" },
				{ "Liam", "Taylor", "M", "2003-11-02", "Rabat" },
				{ "Olivia", "Anderson", "F", "2004-07-21", "Fes" },
				{ "Noah", "Thomas", "M", "2003-05-30", "Meknes" },
				{ "Ava", "Moore", "F", "2004-01-09", "Tangier" },
				{ "James", "Jackson", "M", "2004-09-17", "Agadir" },
				{ "Sophia", "White", "F", "2004-12-03", "Marrakesh" },
				{ "Lucas", "Harris", "M", "2003-08-25", "Oujda" } };
		int i = 0;
		for (String[] s : students) {
			i++;
			String code = String.format("%03d", i);
			try {
				enrollmentService.createStudent(s[1], s[1], s[0], s[0], "M13" + code + "0000", "R13" + code + "000",
						"MA", "F".equals(s[2]) ? Gender.FEMALE : Gender.MALE, s[3], s[4], s[4], s[4], 2022,
						"Mathematical Sciences", "Good", s[4] + " High School", s[4], s[4] + " Academy",
						s[0].toLowerCase() + "." + s[1].toLowerCase() + "@student.local", faculty);
			} catch (Exception e) {
				LOG.debug("Registration email not sent: {}", e.getMessage());
			}
		}
	}

	private void enrollRegistrations(TransactionTemplate tx) {
		// confirm the first six registrations and enroll them in Computer Science;
		// the last two stay pending so the online registration queue is not empty
		List<OnlineRegistration> registrations = onlineRegistrationRepository.findAll().stream()
				.sorted(Comparator.comparing(OnlineRegistration::getId_online_registration))
				.collect(Collectors.toList());
		AcademicYear year = algorithms.grabCurrentAcademicYear();
		if (year == null) {
			year = academicYearRepository.findAll().get(0);
		}
		long yearId = year.getId_academic_year();
		long programId = program("Computer Science").getId_program();
		for (int i = 0; i < registrations.size() && i < 6; i++) {
			long id = registrations.get(i).getId_online_registration();
			tx.executeWithoutResult(s -> {
				try {
					enrollmentService.confirmOnlineRegistration(id);
					administrativeEnrollmentService.createAdministrativeEnrollment(yearId, id, programId, EMPTY, EMPTY,
							EMPTY, EMPTY, EMPTY);
				} catch (Exception e) {
					LOG.debug("Enrollment email not sent: {}", e.getMessage());
				}
			});
		}
	}

	private Institution institution(String name) {
		return institutionRepository.findAll().stream().filter(i -> name.equals(i.getInstitution_name()))
				.findFirst().orElseThrow();
	}

	private Professor professor(String lastName) {
		return professorRepository.findAll().stream().filter(p -> lastName.equals(p.getProfessor_name()))
				.findFirst().orElseThrow();
	}

	private Program program(String name) {
		return programRepository.findAll().stream().filter(p -> name.equals(p.getProgram_name())).findFirst()
				.orElseThrow();
	}

	/** An empty upload, used where the enrollment form expects scanned documents. */
	private static final MultipartFile EMPTY = new MultipartFile() {
		@Override
		public String getName() {
			return "file";
		}

		@Override
		public String getOriginalFilename() {
			return "";
		}

		@Override
		public String getContentType() {
			return "application/octet-stream";
		}

		@Override
		public boolean isEmpty() {
			return true;
		}

		@Override
		public long getSize() {
			return 0;
		}

		@Override
		public byte[] getBytes() {
			return new byte[0];
		}

		@Override
		public InputStream getInputStream() {
			return new ByteArrayInputStream(new byte[0]);
		}

		@Override
		public void transferTo(File dest) {
			// nothing to write
		}
	};
}

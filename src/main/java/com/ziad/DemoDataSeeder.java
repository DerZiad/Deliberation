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
import com.ziad.models.Element;
import com.ziad.models.ElementGrade;
import com.ziad.models.Grade;
import com.ziad.enums.GradeType;
import com.ziad.repositories.ElementRepository;
import com.ziad.repositories.ElementGradeRepository;
import com.ziad.services.Algorithm;
import java.util.Random;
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
	@Autowired
	private ElementRepository elementRepository;
	@Autowired
	private ElementGradeRepository elementGradeRepository;
	@Autowired
	private Algorithm algorithm;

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
			deliberateFirstSemester(tx);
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

	/**
	 * Enters realistic grades for the first semester of Computer Science and runs
	 * the same deliberations an administrator would: every element (regular, then
	 * retake), every module, then the semester. Students then see published grades.
	 */
	private void deliberateFirstSemester(TransactionTemplate tx) {
		Program cs = program("Computer Science");
		Semester s1 = semesterRepository.getSemesterOrderProgram(cs).stream()
				.min(Comparator.comparingInt(Semester::getOrder)).orElseThrow();
		AcademicYear year = algorithms.grabCurrentAcademicYear();
		if (year == null) {
			year = academicYearRepository.findAll().get(0);
		}
		final long yearId = year.getId_academic_year();
		Random random = new Random(2026);

		List<Long> elementIds = tx.execute(st -> semesterRepository.getOne(s1.getId_semester()).getModules().stream()
				.flatMap(m -> m.getElements().stream()).map(Element::getId_element).collect(Collectors.toList()));

		for (Long elementId : elementIds) {
			tx.executeWithoutResult(st -> {
				Element element = elementRepository.getOne(elementId);
				for (ElementGrade grade : elementGradeRepository.getElementGradeYear(element, academicYearRepository.getOne(yearId))) {
					// a stable level per student, so the same student does well (or not) across modules
					double level = 9.5 + (grade.getStudent().getId_student() * 7 % 11) * 0.65;
					grade.addGrade(new Grade(note(level, random), 0.25, GradeType.CONTROL, grade));
					grade.addGrade(new Grade(note(level, random), 0.25, GradeType.TP, grade));
					grade.addGrade(new Grade(note(level, random), 0.5, GradeType.EXAM_REGULAR, grade));
				}
			});
			tx.executeWithoutResult(st -> {
				try {
					algorithm.deliberateElementRegular(elementRepository.getOne(elementId), academicYearRepository.getOne(yearId));
				} catch (Exception e) {
					throw new IllegalStateException(e.getMessage(), e);
				}
			});
			tx.executeWithoutResult(st -> {
				Element element = elementRepository.getOne(elementId);
				for (ElementGrade grade : elementGradeRepository.getElementGradeYear(element, academicYearRepository.getOne(yearId))) {
					if (!grade.isValid()) {
						grade.addGrade(new Grade(note(grade.getElement_grade() + 1.5, random), 1d,
								GradeType.EXAM_RETAKE, grade));
					}
				}
			});
			tx.executeWithoutResult(st -> {
				try {
					algorithm.deliberateElementRetake(elementRepository.getOne(elementId), academicYearRepository.getOne(yearId), null);
				} catch (Exception e) {
					throw new IllegalStateException(e.getMessage(), e);
				}
			});
		}

		List<Long> moduleIds = tx.execute(st -> semesterRepository.getOne(s1.getId_semester()).getModules().stream()
				.map(CourseModule::getId_module).collect(Collectors.toList()));
		for (Long moduleId : moduleIds) {
			tx.executeWithoutResult(st -> {
				try {
					algorithm.deliberateModule(moduleRepository.getOne(moduleId), academicYearRepository.getOne(yearId));
				} catch (Exception e) {
					throw new IllegalStateException(e.getMessage(), e);
				}
			});
		}
		tx.executeWithoutResult(st -> {
			try {
				algorithm.deliberateSemester(semesterRepository.getOne(s1.getId_semester()), academicYearRepository.getOne(yearId));
			} catch (Exception e) {
				throw new IllegalStateException(e.getMessage(), e);
			}
		});
	}

	/** A grade out of 20 around the given level, with two decimals. */
	private static double note(double level, Random random) {
		double value = level + random.nextGaussian() * 1.6;
		return Math.round(Math.max(0, Math.min(20, value)) * 4) / 4.0;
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

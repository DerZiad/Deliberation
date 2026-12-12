package com.ziad.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.ziad.enums.EnrollmentType;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.AcademicYear;
import com.ziad.models.Element;
import com.ziad.models.Level;
import com.ziad.models.Student;
import com.ziad.models.Program;
import com.ziad.models.AdministrativeEnrollment;
import com.ziad.models.PedagogicalEnrollment;
import com.ziad.models.CourseModule;
import com.ziad.models.ElementGrade;
import com.ziad.models.Semester;
import com.ziad.models.compositeid.ComposedAdministrativeEnrollment;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;
import com.ziad.repositories.AcademicYearRepository;
import com.ziad.repositories.ElementRepository;
import com.ziad.repositories.LevelRepository;
import com.ziad.repositories.StudentRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.AdministrativeEnrollmentRepository;
import com.ziad.repositories.PedagogicalEnrollmentRepository;
import com.ziad.repositories.ModuleRepository;
import com.ziad.repositories.ElementGradeRepository;
import com.ziad.repositories.SemesterRepository;
import com.ziad.services.interfaces.PedagogicalEnrollmentInterface;
import com.ziad.utilities.Algorithms;
import com.ziad.utilities.JSONConverter;

@Service
@Primary
public class PedagogicalEnrollmentService implements PedagogicalEnrollmentInterface {
	@Autowired
	private AdministrativeEnrollmentRepository administrativeEnrollment;
	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private ProgramRepository programRepository;
	@Autowired
	private SemesterRepository semesterRepository;
	@Autowired
	private PedagogicalEnrollmentRepository pedagogicalEnrollmentRepository;
	@Autowired
	private ModuleRepository moduleRepository;
	@Autowired
	private LevelRepository levelRepository;
	@Autowired
	private ElementRepository elementRepository;
	@Autowired
	private ElementGradeRepository elementGradeRepository;
	@Autowired
	private AcademicYearRepository academicYearRepository;

	@Autowired
	private Algorithms algorithmRepository;

	@Autowired
	private JSONConverter converter;

	private final static String TYPE_ATTRIBUTE = "type-enrollment";

	@Override
	public ArrayList<Object> preparePedagogicalEnrollmentPage(Long id_enrollment_program,
			Long id_enrollment_student) throws EntityNotFoundException {
		Program program = programRepository.getOne(id_enrollment_program);

		Student student = studentRepository.getOne(id_enrollment_student);
		ComposedAdministrativeEnrollment id_enrollment = new ComposedAdministrativeEnrollment(student, program);
		AdministrativeEnrollment administrative_enrollment = administrativeEnrollment.getOne(id_enrollment);

		List<Level> levels = levelRepository.getLevelByProgram(program);

		List<Semester> semesters = new ArrayList<Semester>();
		List<CourseModule> modules = new ArrayList<CourseModule>();
		List<Element> elements = new ArrayList<Element>();

		for (Level level : levels) {
			semesters.addAll(level.getSemesters());
			for (Semester semester : level.getSemesters()) {
				modules.addAll(semester.getModules());
				for (CourseModule module : semester.getModules()) {
					elements.addAll(module.getElements());
				}
			}
		}

		String semesters_string = converter.convertSemester(semesters);
		String modules_string = converter.convertCourseModule(modules);
		String elements_string = converter.convertElements(elements);

		List<String> types = Arrays.asList("semester", "element", "module");
		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(administrative_enrollment);
		requirements.add(semesters_string);
		requirements.add(modules_string);
		requirements.add(elements_string);
		requirements.add(types);
		requirements.add(algorithmRepository.getNextFiveYear());
		return requirements;
	}

	@Override
	public void saveInformation(Long id_student, Long idAcademicYear,
			HttpServletRequest request) throws DataNotFoundExceptions, EntityNotFoundException {
		Student student = studentRepository.getOne(id_student);
		AcademicYear year = academicYearRepository.getOne(idAcademicYear);

		try {
			String type = request.getParameter(TYPE_ATTRIBUTE);
			String id_string = request.getParameter("lists");
			Long id = Long.parseLong(id_string);
			if (type.equals("semester")) {
				Semester semester = semesterRepository.getOne(id);
				for (CourseModule module : semester.getModules()) {
					for (Element element : module.getElements()) {
						ComposedPedagogicalEnrollment id_pedagogical_enrollment = new ComposedPedagogicalEnrollment(
								student, element, year);
						PedagogicalEnrollment pedagogical_enrollment = new PedagogicalEnrollment(
								id_pedagogical_enrollment, year, false, EnrollmentType.SEMESTER);
						pedagogicalEnrollmentRepository.save(pedagogical_enrollment);
						ElementGrade grade = new ElementGrade(id_pedagogical_enrollment, 0d, year);
						elementGradeRepository.save(grade);
					}
				}
			} else if (type.equals("module")) {
				CourseModule module = moduleRepository.getOne(id);
				for (Element element : module.getElements()) {
					ComposedPedagogicalEnrollment id_pedagogical_enrollment = new ComposedPedagogicalEnrollment(
							student, element, year);
					PedagogicalEnrollment pedagogical_enrollment = new PedagogicalEnrollment(
							id_pedagogical_enrollment, year, false, EnrollmentType.MODULE);
					pedagogicalEnrollmentRepository.save(pedagogical_enrollment);

					ElementGrade grade = new ElementGrade(id_pedagogical_enrollment, 0d, year);
					elementGradeRepository.save(grade);
				}
			} else if (type.equals("element")) {
				Element element = elementRepository.getOne(id);
				ComposedPedagogicalEnrollment id_pedagogical_enrollment = new ComposedPedagogicalEnrollment(student,
						element, year);
				PedagogicalEnrollment pedagogical_enrollment = new PedagogicalEnrollment(id_pedagogical_enrollment,
						year, false, EnrollmentType.ELEMENT);
				pedagogicalEnrollmentRepository.save(pedagogical_enrollment);
				ElementGrade grade = new ElementGrade(id_pedagogical_enrollment, 0d, year);
				elementGradeRepository.save(grade);
			} else {
				System.out.println("sds");
				throw new Exception();
			}
		} catch (Exception e) {
			throw new DataNotFoundExceptions("Les données sont introuvables");
		}

	}

	@Override
	public List<PedagogicalEnrollment> prepareEnrollmentListpage(Long id_student)
			throws DataNotFoundExceptions, EntityNotFoundException {
		Student student = studentRepository.getOne(id_student);
		List<PedagogicalEnrollment> lists_enrollments = pedagogicalEnrollmentRepository.getEnrollmentsPedagogicalByStudent(student);
		if (lists_enrollments.size() <= 0)
			throw new DataNotFoundExceptions("La list des enrollment est empty");
		return lists_enrollments;

	}
	
	@Override
	public ArrayList<Object> listEnrollmentsPedagogical() throws DataNotFoundExceptions {
		List<Program> programs = programRepository.findAll();
		ArrayList<Object> list = new ArrayList<Object>();
		list.add(academicYearRepository.findAll());
		list.add(programs);
		list.add(converter.convertSemester(semesterRepository.findAll()));
		list.add(converter.convertCourseModule(moduleRepository.findAll()));
		list.add(pedagogicalEnrollmentRepository.findAll());

		return list;
	}
}

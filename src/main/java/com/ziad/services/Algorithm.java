package com.ziad.services;
import java.util.LinkedHashMap;
import java.util.Map;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ziad.enums.DeliberationType;
import com.ziad.enums.EnrollmentType;
import com.ziad.exceptions.DeliberationElementNotAllowed;
import com.ziad.exceptions.DeliberationLevelNotAllowed;
import com.ziad.exceptions.DeliberationModuleNotAllowed;
import com.ziad.exceptions.DeliberationSemesterNotAllowed;
import com.ziad.exceptions.InvalidCredentials;
import com.ziad.models.AcademicYear;
import com.ziad.models.Deliberation;
import com.ziad.models.Element;
import com.ziad.models.Level;
import com.ziad.models.Student;
import com.ziad.models.PedagogicalEnrollment;
import com.ziad.models.CourseModule;
import com.ziad.models.ElementGrade;
import com.ziad.models.LevelGrade;
import com.ziad.models.ModuleGrade;
import com.ziad.models.SemesterGrade;
import com.ziad.models.Semester;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;
import com.ziad.models.compositeid.ComposedLevelGrade;
import com.ziad.models.compositeid.ComposedModuleGrade;
import com.ziad.models.compositeid.ComposedSemesterGrade;
import com.ziad.repositories.AcademicYearRepository;
import com.ziad.repositories.DeliberationRepository;
import com.ziad.repositories.ElementRepository;
import com.ziad.repositories.PedagogicalEnrollmentRepository;
import com.ziad.repositories.ElementGradeRepository;
import com.ziad.repositories.ModuleGradesRepository;
import com.ziad.repositories.SemesterGradesRepository;
import com.ziad.repositories.SemesterRepository;

@Service
public class Algorithm {
	@Autowired
	private PedagogicalEnrollmentRepository pedagogicalEnrollmentRepository;
	@Autowired
	private ModuleGradesRepository moduleGradesRepository;
	@Autowired
	private SemesterGradesRepository semesterGradesRepository;
	@Autowired
	private ElementGradeRepository elementGradeRepository;
	@Autowired
	private DeliberationRepository deliberationRepository;
	@Autowired
	private ElementRepository elementRepository;;


	public Deliberation deliberateElementRegular(Element element, AcademicYear year) throws InvalidCredentials {
		isDeliberationElementAllowed(element, year);
		Deliberation deliberation = new Deliberation();
		deliberation.setDelibered(false);
		deliberation.setAcademicYear(year);
		deliberation.setElement(element);
		List<ElementGrade> grades = elementGradeRepository.getElementGradeYear(element, year);
		for (ElementGrade elementGrade : grades) {
			elementGrade.deliberateElementRegular();
			elementGrade.setDeliberation(deliberation);
		}
		deliberation.setElementGrades(grades);
		deliberationRepository.save(deliberation);
		return deliberation;
	}

	public Deliberation deliberateElementRetake(Element element, AcademicYear year, Integer consideration)
			throws InvalidCredentials {
		Deliberation deliberation = isDeliberationElementByRetakeAllowed(element, year);
		List<ElementGrade> grades = elementGradeRepository.getElementGradeYear(element, year);
		for (ElementGrade elementGrade : grades) {
			if (!elementGrade.isValid())
				elementGrade.deliberateElementRetake(consideration);
		}

		deliberation.setElementGrades(grades);
		deliberation.setDelibered(true);
		deliberationRepository.save(deliberation);
		return deliberation;
	}

	public void isDeliberationElementAllowed(Element element, AcademicYear year) throws InvalidCredentials {
		InvalidCredentials invalidCredentials = new InvalidCredentials();

		List<Deliberation> deliberation = deliberationRepository.getDeliberationByElementAcademicYear(element,
				year);
		if (deliberation.size() != 0) {
			invalidCredentials.addError("Error ", "This deliberation has already been done");
		}

		List<ElementGrade> grades = elementGradeRepository.getElementGradeYear(element, year);
		for (ElementGrade elementGrade : grades) {
			if (elementGrade.getGrades().size() < 3) {
				Student student = elementGrade.getStudent();
				invalidCredentials.addError("Error ", "The grades of student " + student.getLast_name_fr() + " "
						+ student.getFirst_name_fr() + " must be fully entered");
			}
		}
		if (!invalidCredentials.allow()) {
			throw invalidCredentials;
		}

	}

	public Deliberation isDeliberationElementByRetakeAllowed(Element element, AcademicYear year)
			throws InvalidCredentials {
		InvalidCredentials invalidCredentials = new InvalidCredentials();

		List<Deliberation> deliberation = deliberationRepository.getDeliberationByElementAcademicYear(element,
				year);
		if (deliberation.size() == 0) {
			invalidCredentials.addError("Error ", "The regular deliberation has not been done yet");
			throw invalidCredentials;
		}

		if (deliberation.get(0).isDelibered()) {
			invalidCredentials.addError("Error ", "The retake deliberation has already been done");
			throw invalidCredentials;
		}

		List<ElementGrade> grades = elementGradeRepository.getElementGradeYear(element, year);
		for (ElementGrade elementGrade : grades) {
			if (!elementGrade.isValid() && elementGrade.getGrades().size() < 4) {
				Student student = elementGrade.getStudent();
				invalidCredentials.addError("Error ", "The grades of student " + student.getLast_name_fr() + " "
						+ student.getFirst_name_fr() + " must be fully entered");
			}
		}
		if (!invalidCredentials.allow()) {
			throw invalidCredentials;
		}

		return deliberation.get(0);

	}

	public Deliberation deliberateModule(CourseModule module, AcademicYear year) throws DeliberationModuleNotAllowed, DeliberationElementNotAllowed {
		isDeliberationModuleAllowed(module, year);

		Deliberation deliberation = new Deliberation();
		deliberation.setModule(module);
		deliberation.setAcademicYear(year);

		List<PedagogicalEnrollment> enrollmentsListPedagogical = pedagogicalEnrollmentRepository
				.getPedagogicalEnrollmentByModule(module, year);

		// one enrollment exists per element: grade each student once, over all elements
		Map<Long, Student> students = new LinkedHashMap<Long, Student>();
		for (PedagogicalEnrollment enrollment : enrollmentsListPedagogical) {
			students.putIfAbsent(enrollment.getStudent().getId_student(), enrollment.getStudent());
		}
		List<Element> elements = elementRepository.getElementsByModule(module);
		for (Student student : students.values()) {
			Double coefficient = 0d;
			Double gradeDouble = 0d;
			for (Element element : elements) {
				ElementGrade grade = elementGradeRepository
						.getOne(new ComposedPedagogicalEnrollment(student, element, year));
				gradeDouble = gradeDouble + grade.getElement_grade() * element.getCoefficient();
				coefficient = coefficient + element.getCoefficient();
			}
			gradeDouble = gradeDouble / coefficient;
			ModuleGrade gradeByModule = new ModuleGrade(new ComposedModuleGrade(module, student, year),
					gradeDouble, deliberation, year);
			gradeByModule.deliberateModule();
			deliberation.addModuleGrade(gradeByModule);
		}
		deliberation.setDelibered(true);
		deliberationRepository.save(deliberation);
		return deliberation;
	}

	public Deliberation deliberateSemester(Semester semester, AcademicYear year)
			throws DeliberationSemesterNotAllowed {

		isDeliberationSemesterAllowed(semester, year);
		
		Deliberation deliberation = new Deliberation();
		deliberation.setSemester(semester);
		deliberation.setAcademicYear(year);
		
		List<PedagogicalEnrollment> pedagogicalEnrollments = pedagogicalEnrollmentRepository
				.getPedagogicalEnrollmentBySemester(semester, year);
		pedagogicalEnrollments = filterEnrollment(pedagogicalEnrollments);

		for (PedagogicalEnrollment enrollment : pedagogicalEnrollments) {
			boolean pedagogicallyEnrolled = true;
			Double coefficient = 0d;
			Double semesterGrade = 0d;
			List<ModuleGrade> grades = new ArrayList<ModuleGrade>();
			for (CourseModule module : semester.getModules()) {
				ModuleGrade gradeByModule = moduleGradesRepository
						.getOne(new ComposedModuleGrade(module, enrollment.getStudent(), year));
				semesterGrade = semesterGrade + gradeByModule.getGrade() * module.getCoefficient();
				coefficient = coefficient + module.getCoefficient();
				grades.add(gradeByModule);
				pedagogicallyEnrolled = pedagogicallyEnrolled && gradeByModule.isValid();
			}
			semesterGrade = semesterGrade / coefficient;
			SemesterGrade semesterGradeO = new SemesterGrade(
					new ComposedSemesterGrade(semester, enrollment.getStudent(), year), semesterGrade, deliberation,
					year);
			semesterGradeO.deliberateSemester(grades);
			deliberation.addSemesterGrade(semesterGradeO);

			/*if (pedagogicallyEnrolled) {

				List<Semester> semesterList = semesterRepository.findAll();
				Collections.sort(semesterList);

				int index = semester.getOrder() + 2;
				AcademicYear yearNext = academicYearRepository
						.getAcademicYear(enrollment.getAcademic_year().getAcademic_year() + 1);
				if (index <= semesterList.size()) {
					Student student = enrollment.getStudent();
					Semester semesterAdelib = semesterList.get(index - 1);
					for (CourseModule module : semesterAdelib.getModules()) {
						for (Element element : module.getElements()) {
							ComposedPedagogicalEnrollment id_pedagogical_enrollment = new ComposedPedagogicalEnrollment(
									student, element, null);
							PedagogicalEnrollment pedagogical_enrollment = new PedagogicalEnrollment(
									id_pedagogical_enrollment, yearNext, false, EnrollmentType.SEMESTER);
							pedagogicalEnrollmentRepository.save(pedagogical_enrollment);
							ElementGrade grade = new ElementGrade(id_pedagogical_enrollment, 0d, yearNext);
							elementGradeRepository.save(grade);
						}
					}
				}

			}*/
		}
		deliberation.setDelibered(true);
		deliberationRepository.save(deliberation);

		return deliberation;

	}

	private void isDeliberationSemesterAllowed(Semester semester, AcademicYear year)
			throws DeliberationSemesterNotAllowed {
		for (CourseModule module : semester.getModules()) {
			List<Deliberation> delibs = deliberationRepository.getDeliberationByModuleAcademicYear(module, year);
			if (delibs.size() == 0) {
				throw new DeliberationSemesterNotAllowed(module, "The module has not been deliberated yet");
			} else {
				Deliberation del = delibs.get(0);
				if (!del.isDelibered())
					throw new DeliberationSemesterNotAllowed(module,
							"The module has not been deliberated in the retake session yet");
			}
		}
	}

	public Deliberation deliberateLevel(Level level, AcademicYear year) throws DeliberationLevelNotAllowed {
		isDeliberationLevelAllowed(level, year);
		Deliberation deliberation = new Deliberation();
		deliberation.setLevel(level);
		deliberation.setAcademicYear(year);
		List<PedagogicalEnrollment> enrollments = pedagogicalEnrollmentRepository
				.getPedagogicalEnrollmentByLevel(level, year);
		enrollments = filterEnrollment(enrollments);
		for (PedagogicalEnrollment enrollment : enrollments) {
			Double gradeByLevelD = 0d;
			for (Semester semester : level.getSemesters()) {
				SemesterGrade semesterGrade = semesterGradesRepository
						.getOne(new ComposedSemesterGrade(semester, enrollment.getStudent(), year));
				gradeByLevelD = gradeByLevelD + semesterGrade.getGrade();
			}
			gradeByLevelD = gradeByLevelD / 2;
			LevelGrade levelGrade = new LevelGrade(new ComposedLevelGrade(level, enrollment.getStudent(), year),
					gradeByLevelD, deliberation, year);
			levelGrade.deliberateLevel();
			deliberation.addLevelGrade(levelGrade);
			deliberationRepository.save(deliberation);
		}

		return deliberation;
	}
	
	
	
	private void isDeliberationLevelAllowed(Level level, AcademicYear year) throws DeliberationLevelNotAllowed {
		for (Semester semester : level.getSemesters()) {
			List<Deliberation> delibs = deliberationRepository.getDeliberationBySemesterAcademicYear(semester,
					year);
			if (delibs.size() == 0) {
				throw new DeliberationLevelNotAllowed(semester, "The semester has not been deliberated yet");
			}
		}
	}

	private void isDeliberationModuleAllowed(CourseModule module, AcademicYear year)
			throws DeliberationModuleNotAllowed,DeliberationElementNotAllowed {
		List<Deliberation> dmodule = deliberationRepository.getDeliberationByModuleAcademicYear(module, year);
		if (dmodule.size() > 0)
			throw new DeliberationModuleNotAllowed(null, "The module has already been deliberated");
		for (Element element : module.getElements()) {
			List<Deliberation> delibs = deliberationRepository.getDeliberationByElementAcademicYear(element, year);
			if (delibs.size() == 0) {
				throw new DeliberationElementNotAllowed(element, "The element has not been deliberated yet");
			} else {
				Deliberation del = delibs.get(0);
				if (!del.isDelibered())
					throw new DeliberationElementNotAllowed(element,
							"The element has not been deliberated in the retake session yet");
			}
		}
	}

	private List<PedagogicalEnrollment> filterEnrollment(List<PedagogicalEnrollment> pedagogicalEnrollments) {

		boolean check = true;
		List<PedagogicalEnrollment> pedagogicalEnrollmentsFilter = new ArrayList<PedagogicalEnrollment>();
		for (PedagogicalEnrollment pedagogicalEnrollment : pedagogicalEnrollments) {
			check = true;
			for (PedagogicalEnrollment pedagogicalEnrollment1 : pedagogicalEnrollmentsFilter) {
				if (pedagogicalEnrollment.getStudent().equals(pedagogicalEnrollment1.getStudent()))
					check = check && false;
			}
			if (check) {
				pedagogicalEnrollmentsFilter.add(pedagogicalEnrollment);
			}
		}
		return pedagogicalEnrollmentsFilter;
	}
	
	
}

package com.ziad.deliberation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.ziad.enums.State;
import com.ziad.exceptions.DeliberationModuleNotAllowed;
import com.ziad.exceptions.DeliberationSemesterNotAllowed;
import com.ziad.models.AcademicYear;
import com.ziad.models.CourseModule;
import com.ziad.models.Element;
import com.ziad.models.ElementGrade;
import com.ziad.models.ModuleGrade;
import com.ziad.models.Semester;
import com.ziad.models.SemesterGrade;
import com.ziad.models.Student;
import com.ziad.models.compositeid.ComposedModuleGrade;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;
import com.ziad.repositories.DeliberationRepository;
import com.ziad.repositories.ElementGradeRepository;
import com.ziad.repositories.ModuleGradesRepository;
import com.ziad.repositories.SemesterGradesRepository;
import com.ziad.services.Algorithm;
import com.ziad.support.IntegrationTest;

/**
 * The demo data runs the real deliberations for Semester 1 of Computer Science:
 * every element (regular and retake session), every module, then the semester.
 * These tests check what those deliberations stored.
 */
@Transactional
class DeliberationPipelineIT extends IntegrationTest {

	private static final double CENT = 0.01;

	@Autowired
	private ElementGradeRepository elementGrades;
	@Autowired
	private ModuleGradesRepository moduleGrades;
	@Autowired
	private SemesterGradesRepository semesterGrades;
	@Autowired
	private DeliberationRepository deliberations;
	@Autowired
	private Algorithm algorithm;

	private List<Student> enrolledStudents(Semester semester, AcademicYear year) {
		Element anyElement = semester.getModules().get(0).getElements().get(0);
		return elementGrades.getElementGradeYear(anyElement, year).stream().map(ElementGrade::getStudent)
				.collect(Collectors.toList());
	}

	@Test
	void everyEnrolledStudentHasOneGradePerModuleOfTheSemester() {
		Semester s1 = demo.semester(1);
		List<Student> students = enrolledStudents(s1, demo.year());
		assertThat(students).hasSize(6);

		for (CourseModule module : s1.getModules()) {
			List<ModuleGrade> grades = moduleGrades.findAll().stream()
					.filter(g -> g.getIdComposed().getModule().equals(module)).collect(Collectors.toList());
			assertThat(grades).as("grades of %s", module.getModule_label()).hasSize(students.size());
			assertThat(grades.stream().map(g -> g.getIdComposed().getStudent()).distinct()).hasSize(students.size());
		}
	}

	@Test
	void aModuleGradeIsTheCoefficientWeightedAverageOfItsElements() {
		Semester s1 = demo.semester(1);
		AcademicYear year = demo.year();
		for (CourseModule module : s1.getModules()) {
			for (Student student : enrolledStudents(s1, year)) {
				double sum = 0;
				double coefficients = 0;
				for (Element element : module.getElements()) {
					ElementGrade grade = elementGrades
							.findById(new ComposedPedagogicalEnrollment(student, element, year)).orElseThrow();
					sum += grade.getElement_grade() * element.getCoefficient();
					coefficients += element.getCoefficient();
				}
				ModuleGrade moduleGrade = moduleGrades.findById(new ComposedModuleGrade(module, student, year))
						.orElseThrow();
				assertThat(moduleGrade.getGrade()).as("%s, %s", module.getModule_label(), student.getLast_name_fr())
						.isCloseTo(sum / coefficients, within(CENT));
			}
		}
	}

	@Test
	void theComposedModuleUsesEachOfItsElementsOnce() {
		// Computer Systems = Computer Architecture + Operating Systems, coefficient 1 each
		CourseModule systems = demo.module("Computer Systems");
		Element architecture = demo.element("Computer Architecture");
		Element os = demo.element("Operating Systems");
		AcademicYear year = demo.year();
		Student emma = demo.student("Wilson");

		double expected = (elementGrades.findById(new ComposedPedagogicalEnrollment(emma, architecture, year))
				.orElseThrow().getElement_grade()
				+ elementGrades.findById(new ComposedPedagogicalEnrollment(emma, os, year)).orElseThrow()
						.getElement_grade())
				/ 2;
		ModuleGrade grade = moduleGrades.findById(new ComposedModuleGrade(systems, emma, year)).orElseThrow();
		assertThat(grade.getGrade()).isCloseTo(expected, within(CENT));
	}

	@Test
	void aModuleStateMatchesItsGrade() {
		for (ModuleGrade grade : moduleGrades.findAll()) {
			boolean passes = grade.getGrade() >= grade.getIdComposed().getModule().getValidation();
			assertThat(grade.isValid()).isEqualTo(passes);
			assertThat(grade.getState()).isEqualTo(passes ? State.VALID.name() : State.NONVALID.name());
		}
	}

	@Test
	void aSemesterGradeIsTheCoefficientWeightedAverageOfItsModules() {
		Semester s1 = demo.semester(1);
		AcademicYear year = demo.year();
		Map<Student, SemesterGrade> bySemester = semesterGrades.findAll().stream()
				.collect(Collectors.toMap(g -> g.getIdComposed().getStudent(), Function.identity()));
		assertThat(bySemester).hasSize(6);

		for (Student student : enrolledStudents(s1, year)) {
			double sum = 0;
			double coefficients = 0;
			for (CourseModule module : s1.getModules()) {
				sum += moduleGrades.findById(new ComposedModuleGrade(module, student, year)).orElseThrow().getGrade()
						* module.getCoefficient();
				coefficients += module.getCoefficient();
			}
			SemesterGrade grade = bySemester.get(student);
			assertThat(grade.getGrade()).isCloseTo(sum / coefficients, within(CENT));
			assertThat(grade.isValid()).as("valid flag of %s, state %s", student.getLast_name_fr(), grade.getState())
					.isEqualTo(!State.NONVALID.name().equals(grade.getState()));
		}
	}

	@Test
	void everySeededDeliberationIsClosed() {
		assertThat(deliberations.findAll()).isNotEmpty().allMatch(d -> d.isDelibered());
	}

	@Test
	void aModuleCannotBeDeliberatedTwice() {
		CourseModule programming = demo.module("Introduction to Programming");
		assertThatThrownBy(() -> algorithm.deliberateModule(programming, demo.year()))
				.isInstanceOf(DeliberationModuleNotAllowed.class);
	}

	@Test
	void aSemesterCannotBeDeliberatedBeforeItsModules() {
		// nothing of Semester 2 has been deliberated yet
		assertThatThrownBy(() -> algorithm.deliberateSemester(demo.semester(2), demo.year()))
				.isInstanceOf(DeliberationSemesterNotAllowed.class);
	}
}

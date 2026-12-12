package com.ziad.deliberation;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.ziad.enums.GradeType;
import com.ziad.enums.State;
import com.ziad.models.AcademicYear;
import com.ziad.models.CourseModule;
import com.ziad.models.Element;
import com.ziad.models.ElementGrade;
import com.ziad.models.Grade;
import com.ziad.models.ModuleGrade;
import com.ziad.models.Semester;
import com.ziad.models.SemesterGrade;
import com.ziad.models.Student;
import com.ziad.models.compositeid.ComposedModuleGrade;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;
import com.ziad.models.compositeid.ComposedSemesterGrade;

/**
 * The grading rules of a deliberation, checked on plain objects: how an element
 * grade is computed and validated, how the retake session changes it, and how
 * module and semester results are decided (validated, compensated or failed).
 */
class GradingRulesTest {

	private final AcademicYear year = new AcademicYear(2026);
	private final Student student = new Student();
	private Semester semester;
	private CourseModule module;
	private Element element;

	@BeforeEach
	void setUp() {
		semester = new Semester(10d, "Semester 1", null, null, 1);
		module = new CourseModule("Algorithms", 1d, 10d, 7d, false, semester, null);
		element = new Element("Algorithms", 1d, 10d, module);
	}

	private ElementGrade elementGrade(double control, double tp, double exam) {
		ElementGrade grade = new ElementGrade(new ComposedPedagogicalEnrollment(student, element, year), 0d, year);
		grade.addGrade(new Grade(control, 0.25, GradeType.CONTROL, grade));
		grade.addGrade(new Grade(tp, 0.25, GradeType.TP, grade));
		grade.addGrade(new Grade(exam, 0.5, GradeType.EXAM_REGULAR, grade));
		return grade;
	}

	@Nested
	@DisplayName("Element, regular session")
	class ElementRegular {

		@Test
		void gradeIsTheWeightedAverageOfControlTpAndExam() {
			ElementGrade grade = elementGrade(12, 16, 10);
			grade.deliberateElementRegular();
			// 0.25 * 12 + 0.25 * 16 + 0.5 * 10 = 12
			assertThat(grade.getElement_grade()).isEqualTo(12d);
			assertThat(grade.getRegularGrade()).isEqualTo(12d);
		}

		@Test
		void gradeAtTheValidationThresholdValidatesTheElement() {
			ElementGrade grade = elementGrade(10, 10, 10);
			grade.deliberateElementRegular();
			assertThat(grade.isValid()).isTrue();
			assertThat(grade.getState()).isEqualTo(State.VALID.name());
		}

		@Test
		void gradeBelowTheThresholdSendsTheStudentToTheRetakeSession() {
			ElementGrade grade = elementGrade(8, 9, 7);
			grade.deliberateElementRegular();
			assertThat(grade.isValid()).isFalse();
			assertThat(grade.getState()).isEqualTo(State.RETAKE.name());
		}

		@Test
		void anAbsentStudentFailsTheElement() {
			ElementGrade grade = elementGrade(15, 15, 0);
			grade.setAbsent(true);
			grade.deliberateElementRegular();
			assertThat(grade.isValid()).isFalse();
			assertThat(grade.getState()).isEqualTo(State.NONVALID.name());
		}
	}

	@Nested
	@DisplayName("Element, retake session")
	class ElementRetake {

		private ElementGrade afterRegular(double exam, double retake) {
			ElementGrade grade = elementGrade(exam, exam, exam);
			grade.deliberateElementRegular();
			grade.addGrade(new Grade(retake, 1d, GradeType.EXAM_RETAKE, grade));
			grade.deliberateElementRetake(null);
			return grade;
		}

		@Test
		void aGoodRetakeExamValidatesTheElement() {
			ElementGrade grade = afterRegular(8, 13);
			assertThat(grade.getRetakeGrade()).isEqualTo(13d);
			assertThat(grade.getElement_grade()).isEqualTo(13d);
			assertThat(grade.isValid()).isTrue();
		}

		@Test
		void theStudentKeepsTheBetterOfTheTwoSessions() {
			ElementGrade grade = afterRegular(9, 6);
			assertThat(grade.getElement_grade()).isEqualTo(9d);
			assertThat(grade.isValid()).isFalse();
		}
	}

	@Nested
	@DisplayName("Module")
	class Module {

		private ModuleGrade moduleGrade(double value) {
			return new ModuleGrade(new ComposedModuleGrade(module, student, year), value, null, year);
		}

		@Test
		void gradeIsRoundedToTwoDecimals() {
			assertThat(moduleGrade(12.34567).getGrade()).isEqualTo(12.35);
		}

		@Test
		void reachingTheValidationGradeValidatesTheModule() {
			ModuleGrade grade = moduleGrade(10);
			grade.deliberateModule();
			assertThat(grade.isValid()).isTrue();
			assertThat(grade.getState()).isEqualTo(State.VALID.name());
		}

		@Test
		void belowTheValidationGradeTheModuleIsNotValidated() {
			ModuleGrade grade = moduleGrade(9.99);
			grade.deliberateModule();
			assertThat(grade.isValid()).isFalse();
			assertThat(grade.getState()).isEqualTo(State.NONVALID.name());
		}

		@Test
		void betweenTheEliminatoryAndTheValidationGradeTheModuleCanBeCompensated() {
			ModuleGrade grade = moduleGrade(8);
			grade.calculateState();
			assertThat(grade.getState()).isEqualTo(State.COMPENSATED.name());
		}

		@Test
		void belowTheEliminatoryGradeTheModuleFails() {
			ModuleGrade grade = moduleGrade(6.5);
			grade.calculateState();
			assertThat(grade.getState()).isEqualTo(State.NONVALID.name());
		}
	}

	@Nested
	@DisplayName("Semester")
	class SemesterResult {

		private CourseModule secondModule;

		@BeforeEach
		void addSecondModule() {
			secondModule = new CourseModule("Databases", 1d, 10d, 7d, false, semester, null);
		}

		private ModuleGrade deliberated(CourseModule m, double value) {
			ModuleGrade grade = new ModuleGrade(new ComposedModuleGrade(m, student, year), value, null, year);
			grade.deliberateModule();
			return grade;
		}

		private SemesterGrade semesterGrade(ModuleGrade... grades) {
			double average = Arrays.stream(grades).mapToDouble(ModuleGrade::getGrade).average().orElse(0);
			SemesterGrade grade = new SemesterGrade(new ComposedSemesterGrade(semester, student, year), average, null,
					year);
			grade.deliberateSemester(Arrays.asList(grades));
			return grade;
		}

		@Test
		void allModulesValidatedValidatesTheSemester() {
			SemesterGrade grade = semesterGrade(deliberated(module, 12), deliberated(secondModule, 14));
			assertThat(grade.getState()).isEqualTo(State.VALID.name());
			assertThat(grade.isValid()).as("a validated semester must be flagged valid").isTrue();
		}

		@Test
		void aFailedModuleAboveTheEliminatoryGradeIsCompensatedByTheOthers() {
			SemesterGrade grade = semesterGrade(deliberated(module, 8.5), deliberated(secondModule, 15));
			assertThat(grade.getState()).isEqualTo(State.COMPENSATED.name());
			assertThat(grade.isValid()).isTrue();
		}

		@Test
		void aModuleBelowTheEliminatoryGradeFailsTheSemester() {
			SemesterGrade grade = semesterGrade(deliberated(module, 6), deliberated(secondModule, 18));
			assertThat(grade.getState()).isEqualTo(State.NONVALID.name());
			assertThat(grade.isValid()).isFalse();
		}
	}
}

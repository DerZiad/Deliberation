package com.ziad.deliberation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.transaction.annotation.Transactional;

import com.ziad.enums.State;
import com.ziad.exceptions.InvalidCredentials;
import com.ziad.models.Deliberation;
import com.ziad.models.Element;
import com.ziad.models.ElementGrade;
import com.ziad.models.Student;
import com.ziad.repositories.ElementGradeRepository;
import com.ziad.services.interfaces.DeliberationInterface;
import com.ziad.support.IntegrationTest;

/**
 * Deliberating an element from an uploaded grade sheet, as the administrator does
 * on the "Deliberation by element" page. Uses Data Structures (Semester 2), which
 * the demo data leaves untouched. Each test is rolled back.
 */
@Transactional
class ElementDeliberationIT extends IntegrationTest {

	private static final double CONTROL = 0.25, TP = 0.25, EXAM = 0.5;

	@Autowired
	private DeliberationInterface deliberationService;
	@Autowired
	private ElementGradeRepository elementGrades;

	private Element dataStructures;
	private List<ElementGrade> enrolled;

	@BeforeEach
	void setUp() {
		dataStructures = demo.module("Data Structures").getElements().get(0);
		enrolled = elementGrades.getElementGradeYear(dataStructures, demo.year());
		assertThat(enrolled).as("students enrolled in Data Structures").hasSize(6);
	}

	/** One row per student: Massar code, first name, last name, control, TP, exam (null = absent). */
	private MockMultipartFile sheet(Map<Student, Double[]> rows) throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();
		try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			Sheet sheet = workbook.createSheet("Grades");
			Row header = sheet.createRow(0);
			String[] titles = { "Massar code", "First name", "Last name", "Control", "TP", "Exam" };
			for (int i = 0; i < titles.length; i++) {
				header.createCell(i).setCellValue(titles[i]);
			}
			int index = 1;
			for (Map.Entry<Student, Double[]> entry : rows.entrySet()) {
				Row row = sheet.createRow(index++);
				Student student = entry.getKey();
				row.createCell(0).setCellValue(student.getMassar_edu());
				row.createCell(1).setCellValue(student.getFirst_name_fr());
				row.createCell(2).setCellValue(student.getLast_name_fr());
				Double[] grades = entry.getValue();
				for (int i = 0; i < grades.length; i++) {
					if (grades[i] != null) {
						row.createCell(3 + i).setCellValue(grades[i]);
					}
				}
			}
			workbook.write(out);
			return new MockMultipartFile("file", "grades.xlsx",
					"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", out.toByteArray());
		}
	}

	/** Gives the i-th enrolled student control = tp = exam = grades[i]. */
	private Map<Student, Double[]> uniform(double... grades) {
		Map<Student, Double[]> rows = new LinkedHashMap<Student, Double[]>();
		for (int i = 0; i < enrolled.size(); i++) {
			double g = grades[i];
			rows.put(enrolled.get(i).getStudent(), new Double[] { g, g, g });
		}
		return rows;
	}

	private Deliberation deliberate(Map<Student, Double[]> rows) throws Exception {
		return deliberationService.deliberateElementRegular(demo.year().getId_academic_year(),
				dataStructures.getId_element(), sheet(rows), CONTROL, TP, EXAM);
	}

	private ElementGrade gradeOf(Student student) {
		return elementGrades.getElementGradeYear(dataStructures, demo.year()).stream()
				.filter(g -> g.getStudent().equals(student)).findFirst().orElseThrow();
	}

	@Test
	void theRegularSessionComputesAndValidatesEveryGrade() throws Exception {
		Map<Student, Double[]> rows = uniform(14, 10, 9.5, 12, 16, 7);
		Student first = enrolled.get(0).getStudent();
		rows.put(first, new Double[] { 12d, 16d, 10d }); // 0.25*12 + 0.25*16 + 0.5*10 = 12

		Deliberation deliberation = deliberate(rows);

		assertThat(deliberation.isDelibered()).as("still open for the retake session").isFalse();
		assertThat(gradeOf(first).getElement_grade()).isCloseTo(12d, within(0.001));
		assertThat(gradeOf(first).getState()).isEqualTo(State.VALID.name());
		assertThat(gradeOf(enrolled.get(1).getStudent()).isValid()).as("exactly 10 validates").isTrue();
		assertThat(gradeOf(enrolled.get(2).getStudent()).getState()).isEqualTo(State.RETAKE.name());
		assertThat(gradeOf(enrolled.get(5).getStudent()).getState()).isEqualTo(State.RETAKE.name());
	}

	@Test
	void anEmptyExamCellMarksTheStudentAbsent() throws Exception {
		Map<Student, Double[]> rows = uniform(14, 14, 14, 14, 14, 14);
		Student absent = enrolled.get(3).getStudent();
		rows.put(absent, new Double[] { 18d, 18d, null });

		deliberate(rows);

		assertThat(gradeOf(absent).isAbsent()).isTrue();
		assertThat(gradeOf(absent).getState()).isEqualTo(State.NONVALID.name());
	}

	@Test
	void theSameElementCannotBeDeliberatedTwice() throws Exception {
		deliberate(uniform(12, 12, 12, 12, 12, 12));
		assertThatThrownBy(() -> deliberate(uniform(12, 12, 12, 12, 12, 12)))
				.isInstanceOf(InvalidCredentials.class);
	}

	@Test
	void everyEnrolledStudentNeedsAGrade() {
		Map<Student, Double[]> rows = uniform(12, 12, 12, 12, 12, 12);
		rows.remove(enrolled.get(0).getStudent());
		assertThatThrownBy(() -> deliberate(rows)).isInstanceOf(InvalidCredentials.class);
	}

	@Test
	void aRowForAnUnknownStudentIsRejected() throws Exception {
		Map<Student, Double[]> rows = uniform(12, 12, 12, 12, 12, 12);
		Student stranger = new Student();
		stranger.setMassar_edu("X000000000");
		stranger.setFirst_name_fr("Nobody");
		stranger.setLast_name_fr("Known");
		rows.put(stranger, new Double[] { 12d, 12d, 12d });
		assertThatThrownBy(() -> deliberate(rows)).isInstanceOf(InvalidCredentials.class);
	}
}

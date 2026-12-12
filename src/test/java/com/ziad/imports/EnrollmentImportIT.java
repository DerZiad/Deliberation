package com.ziad.imports;

import static com.ziad.support.DemoData.ADMIN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.transaction.annotation.Transactional;

import com.ziad.models.Student;
import com.ziad.repositories.AdministrativeEnrollmentRepository;
import com.ziad.repositories.ElementGradeRepository;
import com.ziad.repositories.StudentRepository;
import com.ziad.services.interfaces.AdministrativeEnrollmentInterface;
import com.ziad.support.IntegrationTest;

/**
 * Enrolling a class from an Excel file (Enrollment > Import from Excel), with the
 * sample file served by the application. The demo data leaves two online
 * registrations pending, Sophia White and Lucas Harris, which the sample enrolls.
 */
@Transactional
class EnrollmentImportIT extends IntegrationTest {

	private static final String SAMPLE = "/static/samples/administrative-enrollment-sample.xlsx";

	@Autowired
	private AdministrativeEnrollmentInterface enrollmentService;
	@Autowired
	private StudentRepository students;
	@Autowired
	private AdministrativeEnrollmentRepository administrativeEnrollments;
	@Autowired
	private ElementGradeRepository elementGrades;

	private MockMultipartFile sample() throws IOException {
		try (InputStream in = getClass().getResourceAsStream(SAMPLE)) {
			assertThat(in).as("sample file on the classpath").isNotNull();
			return new MockMultipartFile("excel", "sample.xlsx", null, in.readAllBytes());
		}
	}

	private Optional<Student> student(String lastName) {
		return students.findAll().stream().filter(s -> lastName.equals(s.getLast_name_fr())).findFirst();
	}

	@Test
	void theSampleFileEnrollsThePendingRegistrations() throws Exception {
		int enrollmentsBefore = administrativeEnrollments.findAll().size();

		mvc.perform(multipart("/admin/enrollment/uploadEnrollment").file(sample()).with(user(ADMIN).roles("ADMIN")))
				.andExpect(status().isOk())
				.andExpect(model().attribute("errors", Matchers.empty()));

		Student sophia = student("White").orElseThrow();
		assertThat(sophia.getMassar_edu()).isEqualTo("M130070000");
		assertThat(sophia.getUser().getUsername()).isEqualTo("sophia.white@student.local");
		assertThat(sophia.getUser().getRoles()).contains("STUDENT");
		assertThat(student("Harris")).isPresent();
		assertThat(administrativeEnrollments.findAll()).hasSize(enrollmentsBefore + 2);
	}

	@Test
	void importedStudentsAreEnrolledInEveryElementOfTheFirstYear() throws Exception {
		enrollmentService.uploadAdministrativeEnrollment(sample());

		Student sophia = student("White").orElseThrow();
		long firstYearElements = demo.semesters().stream().limit(2).flatMap(s -> s.getModules().stream())
				.mapToLong(m -> m.getElements().size()).sum();
		long sophiasGrades = elementGrades.findAll().stream().filter(g -> g.getStudent().equals(sophia)).count();
		assertThat(sophiasGrades).isEqualTo(firstYearElements).isPositive();
	}

	@Test
	void importingTheSameFileTwiceDoesNotDuplicateStudents() throws Exception {
		enrollmentService.uploadAdministrativeEnrollment(sample());
		int studentsAfterFirstImport = students.findAll().size();

		List<String> errors = enrollmentService.uploadAdministrativeEnrollment(sample());

		assertThat(students.findAll()).hasSize(studentsAfterFirstImport);
		assertThat(errors).hasSize(2).allMatch(e -> e.contains("already enrolled"));
	}

	@Test
	void unknownRowsAreReportedAndTheOthersStillImported() throws Exception {
		MockMultipartFile file = workbook(new Object[][] {
				{ "2026/2027", "M130070000", "Sophia", "White", "Computer Science", 1d },
				{ "2026/2027", "M999999999", "Nobody", "Known", "Computer Science", 0d },
				{ "2026/2027", "M130080000", "Lucas", "Harris", "Astrology", 0d } });

		List<String> errors = enrollmentService.uploadAdministrativeEnrollment(file);

		assertThat(errors).hasSize(2);
		assertThat(errors.get(0)).startsWith("Row 3").contains("no online registration");
		assertThat(errors.get(1)).startsWith("Row 4").contains("Astrology");
		assertThat(student("White")).isPresent();
		assertThat(student("Harris")).isEmpty();
	}

	private static MockMultipartFile workbook(Object[][] rows) throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();
		try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			Sheet sheet = workbook.createSheet();
			String[] header = { "Academic year", "Massar code", "First name", "Last name", "Program", "Scholarship" };
			Row first = sheet.createRow(0);
			for (int i = 0; i < header.length; i++) {
				first.createCell(i).setCellValue(header[i]);
			}
			for (int r = 0; r < rows.length; r++) {
				Row row = sheet.createRow(r + 1);
				for (int c = 0; c < rows[r].length; c++) {
					Object value = rows[r][c];
					if (value instanceof Double) {
						row.createCell(c).setCellValue((Double) value);
					} else {
						row.createCell(c).setCellValue((String) value);
					}
				}
			}
			workbook.write(out);
			return new MockMultipartFile("excel", "import.xlsx", null, out.toByteArray());
		}
	}
}

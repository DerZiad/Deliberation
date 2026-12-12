package com.ziad.student;

import static com.ziad.support.DemoData.EMMA;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.RequestPostProcessor;
import org.springframework.transaction.annotation.Transactional;

import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.parser.PdfTextExtractor;
import com.ziad.models.ModuleGrade;
import com.ziad.models.Semester;
import com.ziad.models.SemesterGrade;
import com.ziad.models.Student;
import com.ziad.models.compositeid.ComposedSemesterGrade;
import com.ziad.repositories.SemesterGradesRepository;
import com.ziad.support.IntegrationTest;

/** What Emma Wilson, a demo student, sees in her space and in her PDF documents. */
@Transactional
class StudentSpaceIT extends IntegrationTest {

	@Autowired
	private SemesterGradesRepository semesterGrades;

	private Semester s1;
	private Student emma;

	@BeforeEach
	void setUp() {
		s1 = demo.semester(1);
		emma = demo.student("Wilson");
	}

	private static RequestPostProcessor asEmma() {
		return user(EMMA).roles("STUDENT");
	}

	@Test
	@SuppressWarnings("unchecked")
	void sheSeesHerDeliberatedSemesterGrade() throws Exception {
		MvcResult result = mvc.perform(post("/student/view").param("id_semester", s1.getId_semester().toString())
				.with(asEmma())).andExpect(status().isOk()).andReturn();

		SemesterGrade expected = semesterGrades.findById(new ComposedSemesterGrade(s1, emma, demo.year()))
				.orElseThrow();
		SemesterGrade shown = (SemesterGrade) result.getModelAndView().getModel().get("gradeSemester");
		assertThat(shown.getGrade()).isEqualTo(expected.getGrade());
		assertThat(shown.getState()).isEqualTo(expected.getState());

		List<ModuleGrade> modules = (List<ModuleGrade>) result.getModelAndView().getModel().get("grades");
		assertThat(modules).extracting(g -> g.getIdComposed().getModule().getModule_label())
				.containsExactlyInAnyOrder("Introduction to Programming", "Discrete Mathematics", "Computer Systems");
		assertThat(modules).allMatch(g -> g.getIdComposed().getStudent().equals(emma));
	}

	@Test
	void aSemesterWithoutDeliberationShowsNoGradesYet() throws Exception {
		MvcResult result = mvc.perform(post("/student/view")
				.param("id_semester", demo.semester(2).getId_semester().toString()).with(asEmma()))
				.andExpect(status().isOk()).andReturn();
		assertThat(result.getModelAndView().getModel().get("gradeSemester")).isNull();
	}

	@Test
	void herTranscriptIsAPdfWithHerNameAndModules() throws Exception {
		String text = pdfText(mvc.perform(get("/student/view/download")
				.param("id_semester", s1.getId_semester().toString()).with(asEmma()))
				.andExpect(status().isOk()).andReturn());

		SemesterGrade semester = semesterGrades.findById(new ComposedSemesterGrade(s1, emma, demo.year()))
				.orElseThrow();
		assertThat(text).contains("Grade transcript", "Emma Wilson", emma.getMassar_edu(), "Computer Science",
				"Introduction to Programming", "Discrete Mathematics", "Computer Systems",
				String.format(java.util.Locale.ROOT, "%.2f / 20", semester.getGrade()));
		assertThat(text).as("results are written in words, not codes").doesNotContain("NONVALID", " VALID");
	}

	@Test
	void herEnrollmentCertificateIsAPdfInHerName() throws Exception {
		String text = pdfText(mvc.perform(get("/student/enrollmentCertificate/download")
				.param("id_semester", s1.getId_semester().toString()).with(asEmma()))
				.andExpect(status().isOk()).andReturn());

		assertThat(text).contains("Wilson", "Emma", "certify");
	}

	private static String pdfText(MvcResult result) throws Exception {
		assertThat(result.getResponse().getContentType()).startsWith("application/pdf");
		byte[] bytes = result.getResponse().getContentAsByteArray();
		assertThat(new String(bytes, 0, 5)).isEqualTo("%PDF-");
		PdfReader reader = new PdfReader(bytes);
		StringBuilder text = new StringBuilder();
		PdfTextExtractor extractor = new PdfTextExtractor(reader);
		for (int page = 1; page <= reader.getNumberOfPages(); page++) {
			text.append(extractor.getTextFromPage(page)).append('\n');
		}
		return text.toString();
	}
}

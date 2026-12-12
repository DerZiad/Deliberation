package com.ziad.web;

import static com.ziad.support.DemoData.ADMIN;
import static com.ziad.support.DemoData.ALICE;
import static com.ziad.support.DemoData.EMMA;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import com.ziad.support.IntegrationTest;

/** Every page of each space answers, with the data its view needs. */
class PagesIT extends IntegrationTest {

	private static RequestPostProcessor admin() {
		return user(ADMIN).roles("ADMIN");
	}

	private static RequestPostProcessor alice() {
		return user(ALICE).roles("PROF", "PROGRAM_HEAD", "MODULE_HEAD");
	}

	private static RequestPostProcessor emma() {
		return SecurityMockMvcRequestPostProcessors.user(EMMA).roles("STUDENT");
	}

	@ParameterizedTest
	@ValueSource(strings = { "/admin", "/admin/history", "/admin/institution/list", "/admin/institution/create",
			"/admin/program/list", "/admin/program/create", "/admin/module/list", "/admin/module/create",
			"/admin/professor/list", "/admin/professor/create", "/admin/student/list",
			"/admin/onlineRegistration/list", "/admin/enrollment/ListAdministrativeEnrollment",
			"/admin/enrollment/uploadEnrollment", "/admin/pedagogicalEnrollment/listEnrollments",
			"/delib/deliberationelement", "/delib/deliberationmodule", "/delib/deliberationSemester",
			"/delib/deliberationLevel", "/delib/listDelib", "/gradeManagement", "/gradeManagement/add", "/account" })
	void administrationPagesOpen(String url) throws Exception {
		mvc.perform(get(url).with(admin())).andExpect(status().isOk());
	}

	@ParameterizedTest
	@ValueSource(strings = { "/professor", "/professor/listElements", "/professor/moduleHead/listModules",
			"/professor/programHead/listModules", "/delib/deliberationmodule", "/delib/listDelib", "/account" })
	void professorPagesOpen(String url) throws Exception {
		mvc.perform(get(url).with(alice())).andExpect(status().isOk());
	}

	@ParameterizedTest
	@ValueSource(strings = { "/student/view", "/student/enrollmentCertificate", "/account" })
	void studentPagesOpen(String url) throws Exception {
		mvc.perform(get(url).with(emma())).andExpect(status().isOk());
	}

	@Test
	void theDashboardCountsTheDemoData() throws Exception {
		mvc.perform(get("/admin").with(admin()))
				.andExpect(model().attribute("students", org.hamcrest.Matchers.hasSize(6)))
				.andExpect(model().attribute("professors", org.hamcrest.Matchers.hasSize(4)))
				.andExpect(model().attribute("programs", org.hamcrest.Matchers.hasSize(3)))
				.andExpect(model().attribute("semestersGrades", org.hamcrest.Matchers.hasSize(6)));
	}

	@Test
	void theDeliberationHistoryListsTheSeededDeliberations() throws Exception {
		mvc.perform(get("/delib/listDelib").with(admin()))
				.andExpect(model().attribute("deliberations", org.hamcrest.Matchers.not(org.hamcrest.Matchers.empty())));
	}

	@Test
	void aMissingRecordShowsTheNotFoundPage() throws Exception {
		mvc.perform(get("/admin/program/profile/999999/levels").with(admin()))
				.andExpect(status().isNotFound())
				.andExpect(view().name("error"));
	}
}

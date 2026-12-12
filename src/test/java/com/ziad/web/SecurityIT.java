package com.ziad.web;

import static com.ziad.support.DemoData.ADMIN;
import static com.ziad.support.DemoData.ADMIN_PASSWORD;
import static com.ziad.support.DemoData.ALICE;
import static com.ziad.support.DemoData.EMMA;
import static com.ziad.support.DemoData.MICHAEL;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import com.ziad.support.IntegrationTest;

/** Sign-in and who may open which space. */
class SecurityIT extends IntegrationTest {

	@ParameterizedTest(name = "{0} lands on {2}")
	@CsvSource({ ADMIN + "," + ADMIN_PASSWORD + ",/admin", ALICE + ",martin,/professor",
			MICHAEL + ",lee,/professor", EMMA + ",wilson,/student" })
	@DisplayName("Each role is sent to its own space after signing in")
	void signInRedirectsToTheRoleSpace(String username, String password, String space) throws Exception {
		mvc.perform(formLogin("/login").user(username).password(password))
				.andExpect(authenticated().withUsername(username))
				.andExpect(redirectedUrl(space));
	}

	@Test
	void aWrongPasswordIsRejected() throws Exception {
		mvc.perform(formLogin("/login").user(ADMIN).password("not-the-password"))
				.andExpect(unauthenticated())
				.andExpect(redirectedUrl("/login?error=true"));
	}

	@ParameterizedTest
	@ValueSource(strings = { "/admin", "/admin/student/list", "/professor", "/student/view", "/delib/listDelib",
			"/gradeManagement", "/account" })
	void signedOutVisitorsAreSentToTheSignInPage(String url) throws Exception {
		mvc.perform(get(url)).andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrlPattern("**/login"));
	}

	@ParameterizedTest
	@ValueSource(strings = { "/", "/login", "/signup" })
	void publicPagesAreOpenToEveryone(String url) throws Exception {
		mvc.perform(get(url)).andExpect(status().isOk());
	}

	@ParameterizedTest
	@ValueSource(strings = { "/admin", "/admin/student/list", "/professor", "/delib/deliberationelement",
			"/gradeManagement" })
	void aStudentCannotOpenStaffPages(String url) throws Exception {
		mvc.perform(get(url).with(user(EMMA).roles("STUDENT"))).andExpect(status().isForbidden());
	}

	@ParameterizedTest
	@ValueSource(strings = { "/admin", "/admin/professor/list", "/student/view" })
	void aProfessorCannotOpenTheAdministrationOrStudentSpaces(String url) throws Exception {
		mvc.perform(get(url).with(user(MICHAEL).roles("PROF", "MODULE_HEAD"))).andExpect(status().isForbidden());
	}

	@Test
	void onlyProgramHeadsAndAdministratorsDeliberateSemesters() throws Exception {
		mvc.perform(get("/delib/deliberationSemester").with(user(MICHAEL).roles("PROF", "MODULE_HEAD")))
				.andExpect(status().isForbidden());
		mvc.perform(get("/delib/deliberationSemester").with(user(ALICE).roles("PROF", "PROGRAM_HEAD")))
				.andExpect(status().isOk());
		mvc.perform(get("/delib/deliberationSemester").with(user(ADMIN).roles("ADMIN")))
				.andExpect(status().isOk());
	}

	@Test
	void anAdministratorCannotOpenTheStudentSpace() throws Exception {
		mvc.perform(get("/student/view").with(user(ADMIN).roles("ADMIN"))).andExpect(status().isForbidden());
	}
}

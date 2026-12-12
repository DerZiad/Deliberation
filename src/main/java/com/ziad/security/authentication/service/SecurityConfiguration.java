package com.ziad.security.authentication.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import com.ziad.enums.AppRole;
import com.ziad.security.authentication.models.UserPrincipalDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration extends WebSecurityConfigurerAdapter {
	private UserPrincipalDetailsService userPrincipalDetailsService;

	public SecurityConfiguration(UserPrincipalDetailsService userPrincipalDetailsService) {
		this.userPrincipalDetailsService = userPrincipalDetailsService;
	}

	@Override
	protected void configure(AuthenticationManagerBuilder auth) {
		auth.authenticationProvider(authenticationProvider());
	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {
		final String admin = AppRole.ROLE_ADMIN.getRole();
		final String professor = AppRole.ROLE_PROFESSOR.getRole();
		final String programHead = AppRole.ROLE_PROGRAM_HEAD.getRole();
		final String moduleHead = AppRole.ROLE_MODULE_HEAD.getRole();
		final String student = AppRole.ROLE_STUDENT.getRole();

		http.csrf().disable().exceptionHandling().authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint("/login"))
				.and().authenticationProvider(authenticationProvider()).authorizeRequests()
				// public pages
				.antMatchers("/", "/login", "/signup", "/user/forgotpwd", "/student/confirmation/**").permitAll()
				// one space per role
				.antMatchers(AppRole.ROLE_ADMIN.getSpace() + "/**").hasRole(admin)
				.antMatchers(AppRole.ROLE_STUDENT.getSpace() + "/**").hasRole(student)
				.antMatchers(AppRole.ROLE_PROFESSOR.getSpace() + "/**").hasAnyRole(professor, programHead, moduleHead)
				// deliberation and grade management
				.antMatchers("/delib/deliberationSemester/**", "/delib/deliberationLevel/**")
				.hasAnyRole(admin, programHead)
				.antMatchers("/delib/**").hasAnyRole(admin, moduleHead, programHead)
				.antMatchers("/gradeManagement/**").hasAnyRole(admin, programHead)
				// account settings and logout need a signed-in user
				.antMatchers("/account/**", "/logout").authenticated()
				.anyRequest().permitAll()
				.and().formLogin().loginProcessingUrl("/login").loginPage("/login").permitAll()
				.successHandler(mySimpleUrlAuthenticationHandler()).failureUrl("/login?error=true")
				.usernameParameter("username").passwordParameter("password")
				.and().logout().logoutRequestMatcher(new AntPathRequestMatcher("/logout")).logoutSuccessUrl("/")
				.and().rememberMe().tokenValiditySeconds(30000).key("deliberation-remember-me")
				.userDetailsService(userPrincipalDetailsService).rememberMeParameter("checkRememberMe");
	}

	@Bean
	DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
		daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
		daoAuthenticationProvider.setUserDetailsService(this.userPrincipalDetailsService);

		return daoAuthenticationProvider;
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	MySimpleUrlAuthenticationHandler mySimpleUrlAuthenticationHandler() {
		return new MySimpleUrlAuthenticationHandler();
	}
}

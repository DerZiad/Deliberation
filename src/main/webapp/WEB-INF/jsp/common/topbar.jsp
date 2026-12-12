<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<header class="topbar">
	<button class="menu-toggle" type="button" data-toggle-nav aria-controls="sidebar" aria-expanded="false" aria-label="Open navigation">
		<i class="fa fa-bars"></i>
	</button>
	<div class="topbar__title">
		<sec:authorize access="hasRole('ADMIN')">Administration</sec:authorize>
		<sec:authorize access="hasAnyRole('PROF','PROGRAM_HEAD','MODULE_HEAD') and !hasRole('ADMIN')">Professor space</sec:authorize>
		<sec:authorize access="hasRole('STUDENT')">Student space</sec:authorize>
		<span aria-hidden="true">&nbsp;/&nbsp;</span><strong data-section-title>Overview</strong>
	</div>
	<div class="topbar__spacer"></div>
	<sec:authorize access="isAuthenticated()">
		<sec:authentication property="name" var="currentUser" />
		<details class="user-menu">
			<summary>
				<span class="avatar" aria-hidden="true">${fn:substring(currentUser, 0, 1)}</span>
				<span class="user-menu__text">
					<span class="user-menu__name">${currentUser}</span><br>
					<span class="user-menu__role">
						<sec:authorize access="hasRole('ADMIN')">Administrator</sec:authorize>
						<sec:authorize access="hasRole('PROGRAM_HEAD') and !hasRole('ADMIN')">Program head</sec:authorize>
						<sec:authorize access="hasRole('MODULE_HEAD') and !hasRole('PROGRAM_HEAD') and !hasRole('ADMIN')">Module head</sec:authorize>
						<sec:authorize access="hasRole('PROF') and !hasAnyRole('PROGRAM_HEAD','MODULE_HEAD','ADMIN')">Professor</sec:authorize>
						<sec:authorize access="hasRole('STUDENT')">Student</sec:authorize>
					</span>
				</span>
				<i class="fa fa-angle-down" aria-hidden="true"></i>
			</summary>
			<div class="user-menu__panel">
				<a href="/account"><i class="fa fa-user-circle-o"></i> Account settings</a>
				<hr>
				<a href="/logout"><i class="fa fa-sign-out"></i> Sign out</a>
			</div>
		</details>
	</sec:authorize>
</header>

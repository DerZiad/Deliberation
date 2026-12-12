<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>
<aside class="sidebar" id="sidebar" aria-label="Main navigation">
	<a class="sidebar__brand" href="/">
		<img class="brand-logo" src="/images/umi-logo-light.png" alt="Moulay Ismail University" width="480" height="295">
		<span class="brand-text">Deliberation<small>Bachelor programs</small></span>
	</a>
	<nav class="sidebar__nav">

		<%-- ============ Administrator ============ --%>
		<sec:authorize access="hasRole('ADMIN')">
			<div class="nav-section">Overview</div>
			<a class="nav-link-item" href="/admin"><i class="fa fa-th-large"></i> Dashboard</a>
			<a class="nav-link-item" href="/admin/history"><i class="fa fa-history"></i> Activity log</a>

			<div class="nav-section">Academic structure</div>
			<details class="nav-group">
				<summary><i class="fa fa-university"></i> <span>Institutions</span> <i class="fa fa-chevron-right chev"></i></summary>
				<div class="nav-group__items">
					<a class="nav-link-item" href="/admin/institution/list">All institutions</a>
					<a class="nav-link-item" href="/admin/institution/create">New institution</a>
				</div>
			</details>
			<details class="nav-group">
				<summary><i class="fa fa-sitemap"></i> <span>Programs</span> <i class="fa fa-chevron-right chev"></i></summary>
				<div class="nav-group__items">
					<a class="nav-link-item" href="/admin/program/list">All programs</a>
					<a class="nav-link-item" href="/admin/program/create">New program</a>
				</div>
			</details>
			<details class="nav-group">
				<summary><i class="fa fa-cubes"></i> <span>Modules</span> <i class="fa fa-chevron-right chev"></i></summary>
				<div class="nav-group__items">
					<a class="nav-link-item" href="/admin/module/list">All modules</a>
					<a class="nav-link-item" href="/admin/module/create">New module</a>
				</div>
			</details>

			<div class="nav-section">People</div>
			<details class="nav-group">
				<summary><i class="fa fa-id-badge"></i> <span>Professors</span> <i class="fa fa-chevron-right chev"></i></summary>
				<div class="nav-group__items">
					<a class="nav-link-item" href="/admin/professor/list">All professors</a>
					<a class="nav-link-item" href="/admin/professor/create">New professor</a>
				</div>
			</details>
			<a class="nav-link-item" href="/admin/student/list"><i class="fa fa-graduation-cap"></i> Students</a>
			<details class="nav-group">
				<summary><i class="fa fa-file-text-o"></i> <span>Enrollment</span> <i class="fa fa-chevron-right chev"></i></summary>
				<div class="nav-group__items">
					<a class="nav-link-item" href="/admin/onlineRegistration/list">Online registrations</a>
					<a class="nav-link-item" href="/admin/enrollment/ListAdministrativeEnrollment">Administrative enrollments</a>
					<a class="nav-link-item" href="/admin/enrollment/uploadEnrollment">Import from Excel</a>
				</div>
			</details>
		</sec:authorize>

		<%-- ============ Professor ============ --%>
		<sec:authorize access="hasAnyRole('PROF','PROGRAM_HEAD','MODULE_HEAD') and !hasRole('ADMIN')">
			<div class="nav-section">Overview</div>
			<a class="nav-link-item" href="/professor"><i class="fa fa-th-large"></i> Dashboard</a>
			<a class="nav-link-item" href="/professor/listElements"><i class="fa fa-book"></i> My elements</a>
			<sec:authorize access="hasRole('MODULE_HEAD')">
				<a class="nav-link-item" href="/professor/moduleHead/listModules"><i class="fa fa-cubes"></i> Modules I lead</a>
			</sec:authorize>
			<sec:authorize access="hasRole('PROGRAM_HEAD')">
				<a class="nav-link-item" href="/professor/programHead/listModules"><i class="fa fa-sitemap"></i> Program I lead</a>
			</sec:authorize>
		</sec:authorize>

		<%-- ============ Deliberation (admin, program and module heads) ============ --%>
		<sec:authorize access="hasAnyRole('ADMIN','PROGRAM_HEAD','MODULE_HEAD')">
			<div class="nav-section">Deliberation</div>
			<details class="nav-group">
				<summary><i class="fa fa-balance-scale"></i> <span>Deliberations</span> <i class="fa fa-chevron-right chev"></i></summary>
				<div class="nav-group__items">
					<sec:authorize access="hasRole('ADMIN')">
						<a class="nav-link-item" href="/delib/deliberationelement">By element</a>
					</sec:authorize>
					<a class="nav-link-item" href="/delib/deliberationmodule">By module</a>
					<sec:authorize access="hasAnyRole('ADMIN','PROGRAM_HEAD')">
						<a class="nav-link-item" href="/delib/deliberationSemester">By semester</a>
						<a class="nav-link-item" href="/delib/deliberationLevel">By level</a>
					</sec:authorize>
					<a class="nav-link-item" href="/delib/listDelib">History</a>
				</div>
			</details>
			<sec:authorize access="hasAnyRole('ADMIN','PROGRAM_HEAD')">
				<details class="nav-group">
					<summary><i class="fa fa-pencil-square-o"></i> <span>Grades</span> <i class="fa fa-chevron-right chev"></i></summary>
					<div class="nav-group__items">
						<a class="nav-link-item" href="/gradeManagement">Edit grades</a>
						<a class="nav-link-item" href="/gradeManagement/addnote">Grade sheets by module</a>
						<a class="nav-link-item" href="/gradeManagement/add">Enter element grades</a>
					</div>
				</details>
			</sec:authorize>
		</sec:authorize>

		<%-- ============ Student ============ --%>
		<sec:authorize access="hasRole('STUDENT')">
			<div class="nav-section">My studies</div>
			<a class="nav-link-item" href="/student/view"><i class="fa fa-line-chart"></i> My grades</a>
			<a class="nav-link-item" href="/student/enrollmentCertificate"><i class="fa fa-certificate"></i> Enrollment certificate</a>
		</sec:authorize>

		<div class="nav-section">Account</div>
		<a class="nav-link-item" href="/account"><i class="fa fa-user-circle-o"></i> Account settings</a>
		<a class="nav-link-item" href="/logout"><i class="fa fa-sign-out"></i> Sign out</a>
	</nav>
	<div class="sidebar__footer">Moulay Ismail University &middot; Meknes</div>
</aside>
<div class="overlay" aria-hidden="true"></div>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance" prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<layout:extends name="layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Administration</div>
				<h1>Dashboard</h1>
				<p>An overview of the faculty: who is enrolled, who teaches, and how the latest semester deliberations turned out.</p>
			</div>
		</header>

		<section class="stats" aria-label="Key figures">
			<a class="stat stat--accent" href="/admin/student/list">
				<span class="stat__label"><i class="fa fa-graduation-cap" aria-hidden="true"></i> Students</span>
				<span class="stat__value">${fn:length(students)}</span>
				<span class="stat__hint">Registered in the system</span>
			</a>
			<a class="stat" href="/admin/professor/list">
				<span class="stat__label"><i class="fa fa-user" aria-hidden="true"></i> Professors</span>
				<span class="stat__value">${fn:length(professors)}</span>
				<span class="stat__hint">Teaching staff</span>
			</a>
			<a class="stat" href="/admin/program/list">
				<span class="stat__label"><i class="fa fa-sitemap" aria-hidden="true"></i> Programs</span>
				<span class="stat__value">${fn:length(programs)}</span>
				<span class="stat__hint">Degree programs on offer</span>
			</a>
			<a class="stat" href="/delib/listDelib">
				<span class="stat__label"><i class="fa fa-balance-scale" aria-hidden="true"></i> Semester results</span>
				<span class="stat__value">${fn:length(semestersGrades)}</span>
				<span class="stat__hint">Deliberated semester grades</span>
			</a>
		</section>

		<div class="grid-2">
			<section class="card">
				<div class="card-header">
					<span class="card-header-title">Top semester grades</span>
				</div>
				<div class="card-body">
					<c:choose>
						<c:when test="${empty semestersGrades}">
							<div class="empty-state">
								<i class="fa fa-bar-chart" aria-hidden="true"></i>
								<h3>No deliberation yet</h3>
								<p>Semester grades appear here once a semester has been deliberated.</p>
								<a class="btn btn-primary btn-sm" href="/delib/deliberationSemester">Start a deliberation</a>
							</div>
						</c:when>
						<c:otherwise>
							<div class="data-list">
								<c:forEach var="grade" items="${semestersGrades}" end="7" varStatus="loop">
									<div class="data-row">
										<span class="rank">${loop.index + 1}</span>
										<div class="data-row__main">
											<div class="data-row__title">${grade.idComposed.student.first_name_fr} ${grade.idComposed.student.last_name_fr}</div>
											<div class="data-row__sub">${grade.idComposed.semester.semester_label} &middot; ${grade.state == 'VALID' ? 'Validated' : (grade.state == 'COMPENSATED' ? 'Compensated' : (grade.state == 'NONVALID' ? 'Not validated' : grade.state))}</div>
										</div>
										<span class="data-row__value"><fmt:formatNumber value="${grade.grade}" minFractionDigits="2" maxFractionDigits="2"/></span>
									</div>
								</c:forEach>
							</div>
						</c:otherwise>
					</c:choose>
				</div>
			</section>

			<section class="card">
				<div class="card-header">
					<span class="card-header-title">Quick actions</span>
				</div>
				<div class="card-body">
					<nav class="quick-links" aria-label="Quick actions">
						<a class="quick-link" href="/admin/onlineRegistration/list"><i class="fa fa-inbox" aria-hidden="true"></i><span>Review online registrations</span><small>Enrollment</small></a>
						<a class="quick-link" href="/admin/enrollment/uploadEnrollment"><i class="fa fa-upload" aria-hidden="true"></i><span>Import enrollments from Excel</span><small>Enrollment</small></a>
						<a class="quick-link" href="/admin/professor/create"><i class="fa fa-id-badge" aria-hidden="true"></i><span>Add a professor</span><small>Staff</small></a>
						<a class="quick-link" href="/admin/program/create"><i class="fa fa-plus-square" aria-hidden="true"></i><span>Create a program</span><small>Programs</small></a>
						<a class="quick-link" href="/gradeManagement"><i class="fa fa-pencil" aria-hidden="true"></i><span>Edit grades</span><small>Grades</small></a>
						<a class="quick-link" href="/delib/deliberationSemester"><i class="fa fa-balance-scale" aria-hidden="true"></i><span>Deliberate a semester</span><small>Deliberation</small></a>
					</nav>
				</div>
			</section>
		</div>
	</layout:put>
</layout:extends>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance" prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<layout:extends name="layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Student space</div>
				<h1>My grades</h1>
				<p>Pick a semester to see your module grades for the current academic year and download the transcript.</p>
			</div>
		</header>

		<section class="card">
			<div class="card-body">
				<c:choose>
					<c:when test="${empty semesters}">
						<div class="empty-state">
							<i class="fa fa-book" aria-hidden="true"></i>
							<h3>No semesters yet</h3>
							<p>You will see your semesters here once your pedagogical enrollment is complete.</p>
						</div>
					</c:when>
					<c:otherwise>
						<form action="/student/view" method="POST" class="form-inline-row">
							<div class="form-group">
								<label for="semester">Semester</label>
								<select id="semester" name="id_semester" class="form-control">
									<c:forEach var="semester" items="${semesters}">
										<option value="${semester.id_semester}" ${semester.id_semester eq selectedSemester ? 'selected' : ''}>${semester.semester_label}</option>
									</c:forEach>
								</select>
							</div>
							<div class="form-group">
								<button type="submit" class="btn btn-primary">Show grades</button>
								<c:if test="${not empty url}">
									<a href="${url}" class="btn btn-secondary"><i class="fa fa-download" aria-hidden="true"></i> Download transcript</a>
								</c:if>
							</div>
						</form>
					</c:otherwise>
				</c:choose>
			</div>
		</section>

		<c:if test="${not empty url}">
			<c:if test="${not empty gradeSemester}">
				<section class="stats" aria-label="Semester result">
					<div class="stat stat--accent">
						<span class="stat__label">Semester grade</span>
						<span class="stat__value"><fmt:formatNumber value="${gradeSemester.grade}" minFractionDigits="2" maxFractionDigits="2"/></span>
						<span class="stat__hint">out of 20</span>
					</div>
					<div class="stat">
						<span class="stat__label">Result</span>
						<span class="stat__value"><jsp:include page="/WEB-INF/jsp/common/state-badge.jsp"><jsp:param name="state" value="${gradeSemester.state}"/></jsp:include></span>
						<span class="stat__hint">After deliberation</span>
					</div>
				</section>
			</c:if>
			<section class="card">
				<div class="card-header"><span class="card-header-title">Module grades</span></div>
				<div class="card-body">
					<c:choose>
						<c:when test="${empty grades}">
							<div class="empty-state">
								<i class="fa fa-hourglass-half" aria-hidden="true"></i>
								<h3>No grades published</h3>
								<p>Grades for this semester appear once the module deliberations are done.</p>
							</div>
						</c:when>
						<c:otherwise>
							<div class="table-wrap">
								<table class="table table-hover">
									<thead>
										<tr><th>Module</th><th class="num">Grade</th><th>Result</th></tr>
									</thead>
									<tbody>
										<c:forEach var="grade" items="${grades}">
											<tr>
												<td>${grade.idComposed.module.module_label}</td>
												<td class="num"><fmt:formatNumber value="${grade.grade}" minFractionDigits="2" maxFractionDigits="2"/></td>
												<td><jsp:include page="/WEB-INF/jsp/common/state-badge.jsp"><jsp:param name="state" value="${grade.state}"/></jsp:include></td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:otherwise>
					</c:choose>
				</div>
			</section>
		</c:if>
	</layout:put>
</layout:extends>

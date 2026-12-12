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
				<h1>Enrollment certificate</h1>
				<p>Download an official PDF certificate proving your enrollment for a semester.</p>
			</div>
		</header>
		<section class="card">
			<div class="card-body">
				<c:choose>
					<c:when test="${empty semesters}">
						<div class="empty-state">
							<i class="fa fa-file-pdf-o" aria-hidden="true"></i>
							<h3>No enrollment found</h3>
							<p>A certificate becomes available once you are enrolled in a semester.</p>
						</div>
					</c:when>
					<c:otherwise>
						<form action="/student/enrollmentCertificate/download" method="GET" class="form-inline-row">
							<div class="form-group">
								<label for="semester">Semester</label>
								<select id="semester" name="id_semester" class="form-control">
									<c:forEach var="semester" items="${semesters}">
										<option value="${semester.id_semester}">${semester.semester_label}</option>
									</c:forEach>
								</select>
							</div>
							<div class="form-group">
								<button type="submit" class="btn btn-primary"><i class="fa fa-download" aria-hidden="true"></i> Download certificate</button>
							</div>
						</form>
					</c:otherwise>
				</c:choose>
			</div>
		</section>
	</layout:put>
</layout:extends>

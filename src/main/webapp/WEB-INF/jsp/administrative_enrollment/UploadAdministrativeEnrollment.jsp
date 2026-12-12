<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Enrollment</div>
				<h1>Import enrollments from Excel</h1>
				<p>Enroll many students at once from a spreadsheet.</p>
			</div>
		</header>
		<c:if test="${imported}">
			<c:choose>
				<c:when test="${empty errors}">
					<div class="alert alert-success">The file was imported. Every row is now an enrolled student.</div>
				</c:when>
				<c:otherwise>
					<div class="alert alert-danger">
						<strong>Some rows were not imported.</strong> The other rows were enrolled.
						<ul class="mb-0 mt-2">
							<c:forEach var="error" items="${errors}"><li>${error}</li></c:forEach>
						</ul>
					</div>
				</c:otherwise>
			</c:choose>
		</c:if>

		<div class="main-card mb-3 card">
			<div class="card-body">
			<form action="/admin/enrollment/uploadEnrollment" method="post" enctype="multipart/form-data">					

					

					
					<div class="form-row">
						
						<div class="col-md-8">
							<div class="position-relative form-group">
								<label for="file" class="">Excel file</label><input name="excel" id="file" type="file" accept=".xlsx" class="form-control-file">
								<p class="form-hint">Columns: academic year (yyyy/yyyy), Massar code, first name, last name, program, scholarship (1 or 0). Each row must match an online registration. <a href="/samples/administrative-enrollment-sample.xlsx" download>Download a sample file</a>.</p>
							</div>
						</div>
					</div>
						
					<button class="mt-2 btn btn-primary col-md-12" type="submit">Save</button>
				</form>
			</div>
		</div>

	</layout:put>
</layout:extends>
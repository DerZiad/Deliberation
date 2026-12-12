<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<layout:extends name="layout.jsp">
	<layout:put block="content" type="REPLACE">
		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">Students</h5>
				<form action="/student/enrollmentCertificate/download"
					method="GET">
					<div class="col-md-6">
						<div class="position-relative form-group">
							<input type="checkbox" class="form-class" name="checkProgram"
								checked /> <label for="Program" class="">Semesters</label> <select
								id="listProgram" name="id_semester" class="form-control">
								<c:forEach var="semester" items="${semesters}">
									<option value="${semester.id_semester }">${semester.semester_label }</option>
								</c:forEach>

							</select>
						</div>
					</div>
					<div class="col-md-9">
						<div class="position-relative form-group">
							<button class="btn btn-success">Valider</button>
						</div>

					</div>
				</form>
			</div>
		</div>
	</layout:put>
</layout:extends>
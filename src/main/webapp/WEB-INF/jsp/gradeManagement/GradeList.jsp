<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">List des grades</h5>
				<div class="col-md-6">


					<form action="/gradeManagement" method="POST">
						<input type="hidden" id="listYear" name="action" id="myInput"
							value="discuss" class="form-control"> <input
							value="${id_academic_year }" type="hidden" id="listYear"
							name="id_academic_year" id="myInput" class="form-control">

						<input type="hidden" value="${id_program }" id="listProgram"
							name="id_program" class="form-control"> <input
							type="hidden" id="listLevel" name="id_level" id="myInput"
							class="form-control" value="${id_level }"> <input
							type="hidden" id="listSemester" name="id_semester" id="myInput"
							class="form-control" value="${id_semester }" /> <input
							type="hidden" id="listmodule" value="${id_module }"
							name="id_module" id="myInput" class="form-control" /> <input
							type="hidden" id="listelement" name="id_element" id="myInput"
							class="form-control" value="${id_element }" />

						<div class="col-md-9">
							<div class="position-relative form-group">
								<button class="btn btn-success">Discuss</button>
							</div>

						</div>
					</form>
				</div>
				<table class="mb-0 table table-hover" id="myTable">
					<thead>
						<tr>
							<th class="th-sm">Name Student</th>
							<th class="th-sm">Element</th>
							<th class="th-sm">Type</th>
							<th class="th-sm">Grade</th>
							<th class="th-sm">State</th>
							<th class="th-sm">Action</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="grade" items="${grades}">
							<tr id="grades">
								<td><a style="color: black">
										${grade.getStudent().first_name_fr}
										${grade.getStudent().last_name_fr}</a></td>
								<td><a style="color: black">
										${grade.getElement().getName()}</a></td>
								<td><a style="color: black">
										${grade.getElement().getType()}</a></td>
								<td><a style="color: black"> ${grade.getGrade()}</a></td>
								<td><a style="color: black"> ${grade.getState()}</a></td>

								<c:url var="url"
									value="/gradeManagement/edit/${grade.getStudent().id_student }/${grade.getElement().getId()}">
									<c:param name="type">${grade.getElement().getType()}</c:param>
								</c:url>
								<td><a class="btn btn-primary" href="${url }"> Edit</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>

	</layout:put>
</layout:extends>
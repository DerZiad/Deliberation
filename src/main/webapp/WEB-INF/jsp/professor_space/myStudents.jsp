<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<layout:extends name="layout-prof.jsp">
	<layout:put block="content" type="REPLACE">

		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">My students</h5>
				<form class="form-group"
					action="/professor/listElements/${element.id_element}"
					method="POST">
					<div class="col-md-6">
						<div class="position-relative form-group">
							<label for="name" class="">Academic year</label> 
							<select id="academic_year" name="year" class="form-control">
									<option value="${year.id_academic_year}" selected>${year}</option>
								</select>
								
								
						</div>
						<div class="position-relative form-group">
							<label for="type" class="">Type</label>
							<div>
								<input type="radio" id="box" name="type" value="${regular}"
									checked> <label for="box">Regular</label>
							</div>
							<div>
								<input type="radio" id="box" name="type" value="${retake}"
									checked> <label for="box">Retake</label>
							</div>
						</div>
						<div class="position-relative form-group">
							<button class="btn btn-success">Download excel</button>
						</div>
					</div>


				</form>
				<table class="mb-0 table table-striped" id="myTable">
					<thead>
						<tr>
							<th class="th-sm">CNE</th>
							<th class="th-sm">Name</th>
							<th class="th-sm">First name</th>
						</tr>
					</thead>
					<tbody id="students">
						<c:forEach var="enrollment" items="${enrollments}">
							<tr>
								<td><a style="color: black" href="#">${enrollment.student.massar_edu}</a></td>
								<td><a style="color: black" href="#">${enrollment.student.last_name_fr}</a></td>
								<td><a style="color: black" href="#">${enrollment.student.first_name_fr}</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>
	</layout:put>
</layout:extends>
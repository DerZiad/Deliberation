<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">

		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">Création d'une filière</h5>
				<form class="" action="/admin/program/create" method="POST">
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Name</label><input
									name="name" id="name" placeholder=""
									type="text" class="form-control">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Établissement</label>
								<select name="institution" id="exampleSelect" class="form-control">
									<c:forEach var="institution" items="${institutions}">
										<option value="${institution.id_institution }">${institution.institution_name }</option>
									</c:forEach>
								</select>
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Head program</label>
								<select name="professor" id="exampleSelect" class="form-control">
									<c:forEach var="professor" items="${professors}">
										<option value="${professor.id_professor }">${professor.professor_name } ${professor.professor_firstname }</option>
									</c:forEach>
								</select>
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="semester_number" class="">Number de semesters</label>
								<input name="semester_number" id="semester_number" placeholder=""
									type="number" min="1" class="form-control">
							</div>
						</div>
					</div>

					<button class="mt-2 btn btn-primary col-md-12" type="submit">Valider</button>
				</form>
			</div>
		</div>

	</layout:put>
</layout:extends>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">


		<div class="row">
			<div class="col-md-3">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<a href="/admin/program/profile/${program.id_program }/levels"><button
								class="mb-2 mr-2 btn btn-warning btn-block">Les étapes
								de la programs</button></a>
					</div>
				</div>
			</div>
			<div class="col-md-9">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Modification</h5>
						<form action="/admin/program/profile/${program.id_program}"
							method="POST">
							<div class="position-relative form-group">
								<label for="name" class="">Name: </label><input name="name"
									id="name" placeholder="Name de la filière" type="text"
									class="form-control" value="${program.program_name }">
							</div>
							<div class="position-relative form-group">
								<label for="name" class="">Établissement: </label> <select
									name="institution_id" id="exampleSelect" class="form-control">
									<c:forEach var="institution" items="${institutions}">
										<option value="${institution.id_institution}"
											<c:if test="${institution.id_institution eq institution_program }"> selected</c:if>>
											${institution.institution_name }</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-md-6">
								<div class="position-relative form-group">
									<label for="name" class="">Head program</label> <select
										name="professor" id="exampleSelect" class="form-control">
										<c:forEach var="professor" items="${professors}">
											<option value="${professor.id_professor }">${professor.professor_name }
												${professor.professor_firstname }</option>
										</c:forEach>
									</select>
								</div>
							</div>
							<div class="position-relative form-group">
								<label for="semester_number" class="">Number de
									semesters: </label><input name="semester_number" id="semester_number"
									placeholder="Number de semesters" type="number"
									class="form-control" value="${semester_number }">
							</div>
							<button class="mt-1 btn btn-primary" type="submit">Modify</button>
							<button class="mt-1 btn btn-danger"
								formaction="/admin/program/delete/${program.id_program}"
								formmethod="POST">Delete</button>

						</form>
					</div>
				</div>
			</div>
		</div>


	</layout:put>
</layout:extends>
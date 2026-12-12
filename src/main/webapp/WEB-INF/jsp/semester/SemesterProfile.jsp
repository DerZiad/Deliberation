<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Programs</div>
				<h1>${semester.semester_label}</h1>
				<p>Rename the semester and set its validation grade.</p>
			</div>
		</header>


		<div class="row">
			<div class="col-md-3">
				<div class="main-card mb-3 card">
					<div class="card-body">L'level next :
						${level.level_label}</div>
				</div>
			</div>
			<div class="col-md-9">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Edit details</h5>
						<form class=""
							action="/admin/program/profile/${semester.level.program.id_program}/levels/semesters/modify/${semester.id_semester}"
							method="POST">
							<div class="form-row">
								<div class="col-md-6">
									<div class="position-relative form-group">
										<label for="name" class="">Semester label</label><input
											name="semester_label" id="name" placeholder="" type="text"
											value="${semester.semester_label}" class="form-control">
									</div>
								</div>
								<div class="col-md-6">
									<div class="position-relative form-group">
										<label for="name" class="">Validation</label><input
											name="validation" id="name" placeholder="Validation"
											value="${semester.validation }" type="text"
											class="form-control">
									</div>
								</div>
								<div class="col-md-6">
									<div class="position-relative form-group">
										<label for="name" class="">Levels</label><select name="level"
											id="name" class="form-control">
											<c:forEach var="level" items="${semester.level.program.levels}">
												<option value="${level.id_level }"
													<c:if test="${semester.level.id_level eq level.id_level}">selected</c:if>>${level.level_label }</option>
											</c:forEach>
										</select>
									</div>
								</div>
							</div>

							<button class="mt-2 btn btn-primary col-md-12" type="submit">Save</button>
							<button class="mt-2 btn btn-danger col-md-12"
								formaction="/admin/program/profile/${semester.level.program.id_program}/levels/semesters/delete/${semester.id_semester}"
								formmethod="GET">Delete</button>
						</form>
					</div>
				</div>
			</div>
		</div>


	</layout:put>
</layout:extends>
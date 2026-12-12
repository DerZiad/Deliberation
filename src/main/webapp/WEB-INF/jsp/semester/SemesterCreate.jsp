<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Programs</div>
				<h1>New semester</h1>
				<p>Add a semester to this level.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class=""
					action="/admin/program/profile/${program.id_program}/levels/semesters/create"
					method="POST">
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Semester label</label><input
									name="semester_label" id="name" placeholder="" type="text"
									class="form-control">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Validation</label><input
									name="validation" id="name" placeholder="Validation" type="text"
									class="form-control">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
									<label for="name" class="">Levels</label><select name="level"
											id="name" class="form-control">
											<c:forEach var="level" items="${program.levels}">
												<option value="${level.id_level }">${level.level_label }</option>
											</c:forEach>
								</select>
							</div>
						</div>
					</div>
					
					<button class="mt-2 btn btn-primary col-md-12" type="submit">Save</button>
				</form>
			</div>
		</div>

	</layout:put>
</layout:extends>
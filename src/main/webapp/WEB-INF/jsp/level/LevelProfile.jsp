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
				<h1>${level.level_label}</h1>
				<p>Rename the level and set its validation grade.</p>
			</div>
		</header>


		<div class="row">
			<div class="col-md-3">
				<div class="main-card mb-3 card">
					<div class="card-body">L'level next : ${level.level_label}</div>
				</div>
			</div>
			<div class="col-md-9">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Edit details</h5>
						<form action="/admin/program/profile/${level.program.id_program}/levels/modify/${level.id_level}"
							method="POST">
							<div class="position-relative form-group">
								<label for="name" class="">Name: </label><input name="level_label"
									id="name" placeholder="Name" type="text"
									class="form-control" value="${level.level_label }">
							</div>
							<div class="position-relative form-group">
								<label for="name" class="">Validation: </label><input name="validation"
									id="name" placeholder="Validation grade" type="text"
									class="form-control" value="${level.validation }">
							</div>
							
							<button class="mt-1 btn btn-primary" type="submit">Save changes</button>
						</form>
					</div>
				</div>
			</div>
		</div>


	</layout:put>
</layout:extends>
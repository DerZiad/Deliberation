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
				<h1>New level</h1>
				<p>A level groups the semesters of one year of the program.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class=""
					action="/admin/program/profile/${program.id_program}/levels/create"
					method="POST">
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Level label</label><input
									name="level_label" id="name" placeholder="" type="text"
									class="form-control">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Validation</label><input
									name="validation" id="name" placeholder="" type="text"
									class="form-control">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Graduating level</label><input
									name="graduation" id="name" placeholder="" type="checkbox" value="1"
									class="form-check">
							</div>
						</div>
					</div>

					<button class="mt-2 btn btn-primary col-md-12" type="submit">Save</button>
				</form>
			</div>
		</div>

	</layout:put>
</layout:extends>
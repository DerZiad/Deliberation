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
				<div class="eyebrow">Modules</div>
				<h1>Elements of ${module.module_label}</h1>
				<p>Add an element to this module and set its coefficient, or edit the existing ones.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class="from-group" action="/admin/module/profile/${module.id_module}/element/create" method="POST">

					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Element name</label><input
									name="name" id="name" placeholder="Element name" type="text"
									class="form-control">
							</div>
						</div>
					</div>
					<div class="form-row">
						<div class="col-md-12">
							<div class="position-relative form-group">
								<label for="professor_id" class="">Professor</label> <select
									name="professor_id" id="exampleSelect" class="form-control">
									<c:forEach var="professor" items="${professors}">
										<option value="${professor.id_professor}">
											${professor.professor_name } ${professor.professor_firstname}</option>
									</c:forEach>
								</select>
							</div>
						</div>
					</div>
					<div class="form-row">
						<div class="col-md-4">
							<div class="position-relative form-group">
								<label for="coefficient_id" class="">Coefficient</label> <input
									id="coefficient_id" class="form-control" name="coefficient" />
							</div>
						</div>
					</div>
					<div class="form-row">
						<div class="col-md-4">
							<div class="position-relative form-group">
								<label for="validation_id" class="">Validation</label> <input
									id="validation_id" class="form-control" name="validation" />
							</div>
						</div>
					</div>
					<button class="mt-2 btn btn-primary col-md-6" type="submit">Save</button>
				</form>
			</div>
			<div class="main-card mb-3">
				<div class="card-body">
					<h5 class="card-title">Modules</h5>
					<div class="table-wrap"><table class="mb-0 table table-striped">
						<thead>
							<tr>
								<th>Name</th>
								<th>Coefficient</th>
								<th>Validation</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="element" items="${elements}">
								<tr>
									<td><a
										href="/admin/module/profile/${element.module.id_module}/element/modify/${element.id_element}">
											${element.element_label}</a></td>
									<td>${element.coefficient}</td>
									<td>${element.validation}</td>
								</tr>
							</c:forEach>
						</tbody>
					</table></div>
				</div>
			</div>
		</div>

	</layout:put>
</layout:extends>
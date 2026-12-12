<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout-prof.jsp">
	<layout:put block="content" type="REPLACE">
		<div class="row">
			<div class="col-md-3">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">module: ${element.module.module_label }</h5>
					</div>
				</div>
			</div>
			<div class="col-md-9">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Edit details</h5>
						<form
							action="/professor/moduleHead/element/${element.id_element}"
							method="POST">
							<div class="position-relative form-group">
								<p>${element.element_label }</p>
							</div>
							<div class="position-relative form-group">
								<label for="coefficient" class="">Coefficient: </label><input
									name="coefficient" id="coefficient" placeholder="Coefficient"
									type="text" class="form-control" value="${element.coefficient }">
							</div>
							<div class="position-relative form-group">
								<label for="validation" class="">Validation: </label><input
									name="validation" id="validation" placeholder="Validation"
									type="text" class="form-control" value="${element.validation }">
							</div>
							<button class="mt-1 btn btn-primary">Save changes</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</layout:put>
</layout:extends>
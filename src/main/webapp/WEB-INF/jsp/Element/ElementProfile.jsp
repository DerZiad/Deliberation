<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Modules</div>
				<h1>${element.element_label}</h1>
				<p>Element of ${module.module_label}. Rename it, change its coefficient or its professor.</p>
			</div>
		</header>


		<div class="row">
			<div class="col-lg-4">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Related pages</h5>
						<a href="/admin/module/profile/${module.id_module }/element/create" class="quick-link"><i class="fa fa-angle-right" aria-hidden="true"></i><span>Module elements</span></a>

					</div>
				</div>
			</div>
			<div class="col-lg-8">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Edit details</h5>
						<form action="/admin/module/profile/${module.id_module}/element/modify"
							method="POST">
							<input type="hidden" name="idelement" value="${element.id_element }"/>
							<div class="position-relative form-group">
								<label for="name" class="">Name: </label><input name="name"
									id="name" placeholder="Name" type="text"
									class="form-control" value="${element.element_label }">
							</div>
							<div class="position-relative form-group">
								<label for="professor_id" class="">Module head</label> <select name="professor_id" id="exampleSelect"
									class="form-control">
									<c:forEach var="professor" items="${professors }">
										<option value="${professor.id_professor}"
											<c:if test="${module.module_head.id_professor eq professor.id_professor }"> selected</c:if>>
											${professor.professor_name } ${professor.professor_firstname}</option>
									</c:forEach>
								</select>
							</div>
							<div class="position-relative form-group">
								<label for="coefficient" class="">Coefficient: </label><input
									name="coefficient" id="coefficient" placeholder="Coefficient"
									type="text" class="form-control"
									value="${element.coefficient }">
							</div>
							<div class="position-relative form-group">
								<label for="validation" class="">Validation: </label><input
									name="validation" id="validation" placeholder="Validation"
									type="text" class="form-control"
									value="${element.validation }">
							</div>
							<button class="mt-1 btn btn-primary">Save changes</button>
													<button class="mt-1 btn btn-danger"
							formaction="/admin/module/profile/${element.module.id_module}/element/${element.id_element}/delete"
							formmethod="GET">Delete</button>

						</form>

					</div>
				</div>
			</div>
		</div>
	</layout:put>
</layout:extends>
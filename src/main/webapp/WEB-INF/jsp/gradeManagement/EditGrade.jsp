<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Grades</div>
				<h1>Edit grade</h1>
				<p>Correct a single element grade.</p>
			</div>
		</header>


		<div class="row">
			<div class="col-md-9">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<c:url var="url" value="/gradeManagement/edit/${grade.getStudent().id_student }/${grade.getElement().getId()}">
							<c:param name="type">${grade.getElement().getType()}</c:param>
						</c:url>
						<form
							action="${url}"
							method="POST">
							<div class="col-md-6">
								<div class="position-relative form-group">
									<label for="name" class="">Grade </label> <input name="grade"
										value="${grade.getGrade() }" id="exampleSelect"
										class="form-control">
								</div>
							</div>
							<div class="col-md-3"></div>
							<div class="col-md-3"></div>
							<div class="col-md-6">
								<button class="mt-1 btn btn-primary" type="submit">Save changes</button>
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>


	</layout:put>
</layout:extends>
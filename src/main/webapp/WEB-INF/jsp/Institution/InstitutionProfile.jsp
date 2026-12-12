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
						<h5 class="card-title">établissement: ${institution.institution_name }</h5>
						<a href="/admin/institution/profile/${institution.id_institution }/program/list"><button class="mb-2 mr-2 btn btn-primary btn-block">Les filières de l'établissement</button></a>
						<a href="/admin/institution/profile/${institution.id_institution }/professor/list"><button class="mb-2 mr-2 btn btn-success btn-block">Les professors de l'établissement</button></a>
						<a href="/admin/student/list"><button class="mb-2 mr-2 btn btn-warning btn-block">Les étudiants de l'établissement</button></a>

					</div>
				</div>
			</div>
			<div class="col-md-9">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Modification</h5>
						<form action="/admin/institution/modify/${institution.id_institution}"
							method="POST">
							<div class="position-relative form-group">
								<label for="name" class="">Name: </label><input name="name"
									id="name" placeholder="Name de l'établissement" type="text"
									class="form-control" value="${institution.institution_name}">
							</div>
							<button class="mt-1 btn btn-primary"
								formaction="/admin/institution/modify/${institution.id_institution}" formmethod="POST">Modify</button>
							<button class="mt-1 btn btn-danger"
								formaction="/admin/institution/delete/${institution.id_institution}" formmethod="POST">Delete</button>

						</form>
					</div>
				</div>
			</div>
		</div>
		
	</layout:put>
</layout:extends>
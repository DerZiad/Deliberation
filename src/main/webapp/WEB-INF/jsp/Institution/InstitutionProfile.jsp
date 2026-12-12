<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Institutions</div>
				<h1>${institution.institution_name}</h1>
				<p>Programs, professors and students attached to this institution.</p>
			</div>
		</header>


		<div class="row">
			<div class="col-lg-4">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Related pages</h5>
						<a href="/admin/institution/profile/${institution.id_institution }/program/list" class="quick-link"><i class="fa fa-angle-right" aria-hidden="true"></i><span>Programs of this institution</span></a>
						<a href="/admin/institution/profile/${institution.id_institution }/professor/list" class="quick-link"><i class="fa fa-angle-right" aria-hidden="true"></i><span>Professors of this institution</span></a>
						<a href="/admin/student/list" class="quick-link"><i class="fa fa-angle-right" aria-hidden="true"></i><span>Students</span></a>

					</div>
				</div>
			</div>
			<div class="col-lg-8">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Edit details</h5>
						<form action="/admin/institution/modify/${institution.id_institution}"
							method="POST">
							<div class="position-relative form-group">
								<label for="name" class="">Name: </label><input name="name"
									id="name" placeholder="Name" type="text"
									class="form-control" value="${institution.institution_name}">
							</div>
							<button class="mt-1 btn btn-primary"
								formaction="/admin/institution/modify/${institution.id_institution}" formmethod="POST">Save changes</button>
							<button class="mt-1 btn btn-danger"
								formaction="/admin/institution/delete/${institution.id_institution}" formmethod="POST">Delete</button>

						</form>
					</div>
				</div>
			</div>
		</div>
		
	</layout:put>
</layout:extends>
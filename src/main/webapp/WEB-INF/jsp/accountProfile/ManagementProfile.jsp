<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="${baseLayout}">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Account</div>
				<h1>Account settings</h1>
				<p>Change your password or your username.</p>
			</div>
		</header>


		<div class="row">
			<div class="col-md-9">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<form action="/account" method="POST" class="alert alert-primary">
							<input type="hidden" name="action" value="changepassword" />
							<div class="position-relative form-group">
								<label for="name" class="">Password</label><input
									name="password" type="password" class="form-control">
							</div>
							<div class="position-relative form-group">
								<label for="name" class="">Confirm password</label><input
									name="cfpassword" type="password" class="form-control">
							</div>
							<c:if test="${message ne null }">
								<div class="alert alert-succes" role="alert">
									<c:out value="${message}" />
								</div>
							</c:if>
							<c:if test="${error ne null }">
								<div class="alert alert-danger" role="alert">
									<c:out value="${error}" />
								</div>
							</c:if>
							<button class="mt-1 btn btn-primary" type="submit">Save changes</button>
						</form>
						<c:if test="${not user.isAdministrator() }">
							<form action="/account" method="POST" class="alert alert-primary">
								<input type="hidden" name="action" value="changeemail" />
								<div class="position-relative form-group">
									<label for="name" class="">Email: </label><input name="email"
										type="text" class="form-control" value="${user.username }">
								</div>
								<c:if test="${message ne null }">
									<div class="alert alert-succes" role="alert">
										<c:out value="${message}" />
									</div>
								</c:if>
								<c:if test="${error ne null }">
									<div class="alert alert-danger" role="alert">
										<c:out value="${error}" />
									</div>
								</c:if>
								<button class="mt-1 btn btn-primary" type="submit">Save changes</button>
							</form>
						</c:if>
					</div>
				</div>
			</div>
		</div>
	</layout:put>
</layout:extends>
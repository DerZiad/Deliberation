<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="en">
<head>
<jsp:include page="/WEB-INF/jsp/common/head.jsp"></jsp:include>
</head>
<body>
	<div class="auth">
		<section class="auth__panel">
			<a class="sidebar__brand" href="/" style="border:0;padding:0;height:auto">
				<img class="brand-logo" src="/images/umi-logo.png" alt="Moulay Ismail University" width="480" height="295">
				<span class="brand-text">Deliberation<small>Bachelor programs</small></span>
			</a>
			<form class="auth__form" action="/user/forgotpwd" method="POST">
				<h1>Reset your password</h1>
				<p>Enter the email address linked to your account.</p>
				<c:if test="${info ne null}">
					<div class="alert alert-success" role="status"><i class="fa fa-check-circle"></i> ${info}</div>
				</c:if>
				<div class="form-group">
					<label for="email">Email</label>
					<input id="email" type="email" name="email" class="form-control" autocomplete="email" required>
				</div>
				<button type="submit" class="btn btn-primary btn-block">Send reset request</button>
				<p class="auth__foot" style="margin-top:22px"><a href="/login"><i class="fa fa-arrow-left"></i> Back to sign in</a></p>
			</form>
			<div class="auth__foot">Moulay Ismail University &middot; Bachelor programs</div>
		</section>
		<aside class="auth__aside" aria-hidden="true">
			<img class="auth__emblem" src="/images/umi-logo-light.png" alt="" width="480" height="295">
			<blockquote>Lost access? Your faculty office can reset it in a minute.</blockquote>
			<p>Professors and administrators can also reset a password from the professor profile page.</p>
		</aside>
	</div>
</body>
</html>

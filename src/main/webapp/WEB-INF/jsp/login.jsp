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
			<form class="auth__form" action="/login" method="POST" novalidate>
				<h1>Welcome back</h1>
				<p>Sign in with the account your faculty gave you.</p>

				<c:if test="${err ne null}">
					<div class="alert alert-danger" role="alert"><i class="fa fa-exclamation-circle"></i> ${err}</div>
				</c:if>

				<div class="form-group">
					<label for="username">Username or email</label>
					<input id="username" type="text" name="username" class="form-control" autocomplete="username" autofocus required>
				</div>
				<div class="form-group">
					<label for="password">Password</label>
					<div class="password-field">
						<input id="password" type="password" name="password" class="form-control" autocomplete="current-password" required>
						<button type="button" data-toggle-password="password" aria-label="Show password"><i class="fa fa-eye"></i></button>
					</div>
				</div>
				<div class="auth__meta">
					<label><input type="checkbox" name="checkRememberMe"> Keep me signed in</label>
					<a href="/user/forgotpwd">Forgot password?</a>
				</div>
				<button type="submit" class="btn btn-primary btn-block">Sign in</button>
				<p class="auth__foot" style="margin-top:22px">New student? <a href="/signup">Register online</a></p>
			</form>
			<div class="auth__foot">Moulay Ismail University &middot; Bachelor programs</div>
		</section>
		<aside class="auth__aside" aria-hidden="true">
			<img class="auth__emblem" src="/images/umi-logo-light.png" alt="" width="480" height="295">
			<div class="auth__grid">
				<span>14.2</span><span>12.8</span><span>16.5</span>
				<span>11.0</span><span>15.7</span><span>13.4</span>
			</div>
			<blockquote>Grades in, deliberations out, transcripts ready the same afternoon.</blockquote>
			<p>One place for administrators, professors and students to follow every program, module and grade.</p>
		</aside>
	</div>
	<script src="/js/app.js"></script>
</body>
</html>

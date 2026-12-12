<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!doctype html>
<html lang="en">
<head>
<jsp:include page="/WEB-INF/jsp/common/head.jsp"></jsp:include>
</head>
<body>
	<main class="error-page">
		<div>
			<div class="code">403 &middot; Access denied</div>
			<h1>This page is not part of your space</h1>
			<p>Your account does not have permission to open it. Sign in with another account or go back to your dashboard.</p>
			<a class="btn btn-primary" href="/">Back to my dashboard</a>
			<a class="btn btn-link" href="/logout">Sign out</a>
		</div>
	</main>
</body>
</html>

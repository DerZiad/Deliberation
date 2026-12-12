<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="en">
<head>
<jsp:include page="/WEB-INF/jsp/common/head.jsp"></jsp:include>
</head>
<body>
	<main class="error-page">
		<div>
			<div class="code">${status} &middot; ${error}</div>
			<c:choose>
				<c:when test="${status == 404}">
					<h1>Nothing to show here</h1>
					<p>${empty exception ? 'The link may be out of date, or the item was deleted.' : exception}</p>
				</c:when>
				<c:when test="${status == 403}">
					<h1>This page is not part of your space</h1>
					<p>Your account does not have permission to open it.</p>
				</c:when>
				<c:when test="${status == 400}">
					<h1>Something is missing</h1>
					<p>${exception}</p>
				</c:when>
				<c:otherwise>
					<h1>Something went wrong on our side</h1>
					<p>The request could not be completed. Try again, and contact the administrator if it keeps happening.</p>
				</c:otherwise>
			</c:choose>
			<a class="btn btn-primary" href="/">Back to my dashboard</a>
			<a class="btn btn-link" href="javascript:history.back()">Go back</a>
		</div>
	</main>
</body>
</html>

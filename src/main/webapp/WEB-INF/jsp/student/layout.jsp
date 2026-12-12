<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance" prefix="layout"%>
<!doctype html>
<html lang="en">
<head>
<jsp:include page="/WEB-INF/jsp/common/head.jsp"></jsp:include>
</head>
<body>
	<a class="skip-link" href="#content">Skip to content</a>
	<header class="public-top">
		<a class="sidebar__brand" href="/">
			<img class="brand-logo" src="/images/umi-logo.png" alt="Moulay Ismail University" width="480" height="295">
			<span class="brand-text">Deliberation<small>Bachelor programs</small></span>
		</a>
		<a class="btn btn-secondary btn-sm" href="/login">Sign in</a>
	</header>
	<main class="public-content" id="content">
		<layout:block name="content"></layout:block>
	</main>
	<jsp:include page="/WEB-INF/jsp/common/scripts.jsp"></jsp:include>
</body>
</html>

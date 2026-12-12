<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance" prefix="layout"%>
<!doctype html>
<html lang="en">
<head>
<jsp:include page="/WEB-INF/jsp/common/head.jsp"></jsp:include>
</head>
<body>
	<a class="skip-link" href="#content">Skip to content</a>
	<div class="shell">
		<jsp:include page="/WEB-INF/jsp/common/sidebar.jsp"></jsp:include>
		<div class="main">
			<jsp:include page="/WEB-INF/jsp/common/topbar.jsp"></jsp:include>
			<main class="content" id="content">
				<layout:block name="content"></layout:block>
			</main>
			<jsp:include page="/WEB-INF/jsp/common/footer.jsp"></jsp:include>
		</div>
	</div>
	<jsp:include page="/WEB-INF/jsp/common/scripts.jsp"></jsp:include>
</body>
</html>

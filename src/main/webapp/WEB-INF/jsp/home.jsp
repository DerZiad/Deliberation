<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!doctype html>
<html lang="en">
<head>
<jsp:include page="/WEB-INF/jsp/common/head.jsp"></jsp:include>
</head>
<body>
	<div class="landing">
		<header class="landing__nav">
			<a class="sidebar__brand" href="/" style="border:0;padding:0;height:auto">
				<img class="brand-logo" src="/images/umi-logo.png" alt="Moulay Ismail University" width="480" height="295">
				<span class="brand-text">Deliberation<small>Bachelor programs</small></span>
			</a>
			<nav aria-label="Main">
				<a class="btn btn-link" href="/signup">Register online</a>
				<a class="btn btn-primary" href="/login">Sign in</a>
			</nav>
		</header>
		<main class="landing__hero">
			<section>
				<div class="eyebrow">Bachelor programs</div>
				<h1>Every grade, module and deliberation <em>in one place.</em></h1>
				<p class="lead">Administrators manage programs and enrollments, professors upload grades,
					and students see their results and download certificates as soon as a deliberation closes.</p>
				<div class="landing__cta">
					<a class="btn btn-primary btn-lg" href="/login">Sign in to your space</a>
					<a class="btn btn-secondary btn-lg" href="/signup">New student registration</a>
				</div>
				<div class="landing__features">
					<div><i class="fa fa-check"></i><span>Element, module, semester and level deliberations</span></div>
					<div><i class="fa fa-check"></i><span>Regular and retake sessions</span></div>
					<div><i class="fa fa-check"></i><span>Grade sheets in Excel, reports in PDF</span></div>
					<div><i class="fa fa-check"></i><span>Online and administrative enrollment</span></div>
				</div>
			</section>
			<section class="preview" aria-label="Example deliberation">
				<div class="preview__head">
					<strong>Semester 1 &middot; Computer Science</strong>
					<span class="badge badge-success">Deliberated</span>
				</div>
				<table>
					<thead><tr><th>Student</th><th>Average</th><th>Result</th></tr></thead>
					<tbody>
						<tr><td>Emma Wilson</td><td class="mono">15.42</td><td><span class="badge badge-success">Validated</span></td></tr>
						<tr><td>Noah Thomas</td><td class="mono">11.07</td><td><span class="badge badge-success">Compensated</span></td></tr>
						<tr><td>Olivia Anderson</td><td class="mono">13.86</td><td><span class="badge badge-success">Validated</span></td></tr>
						<tr><td>Liam Taylor</td><td class="mono">8.93</td><td><span class="badge badge-warning">Retake</span></td></tr>
					</tbody>
				</table>
			</section>
		</main>
		<footer class="landing__footer">
			<span>Moulay Ismail University &middot; Meknes</span>
			<a href="/login">Staff and student sign in</a>
		</footer>
	</div>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance" prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>
<layout:extends name="layout-prof.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Professor space</div>
				<h1>Welcome back</h1>
				<p>Signed in as <strong><sec:authentication property="name"/></strong>. Enter grades for the elements you teach, follow your students and run deliberations for the modules and programs you lead.</p>
			</div>
		</header>

		<div class="grid-2">
			<section class="card">
				<div class="card-header">
					<span class="card-header-title">Teaching</span>
				</div>
				<div class="card-body">
					<nav class="quick-links" aria-label="Teaching">
						<a class="quick-link" href="/professor/listElements"><i class="fa fa-book" aria-hidden="true"></i><span>My elements</span><small>Students and grades</small></a>
						<sec:authorize access="hasAnyRole('MODULE_HEAD')">
							<a class="quick-link" href="/professor/moduleHead/listModules"><i class="fa fa-cubes" aria-hidden="true"></i><span>Modules I lead</span><small>Module head</small></a>
							<a class="quick-link" href="/delib/deliberationmodule"><i class="fa fa-balance-scale" aria-hidden="true"></i><span>Deliberate a module</span><small>Deliberation</small></a>
						</sec:authorize>
						<sec:authorize access="hasAnyRole('PROGRAM_HEAD')">
							<a class="quick-link" href="/professor/programHead/listModules"><i class="fa fa-sitemap" aria-hidden="true"></i><span>Program I lead</span><small>Program head</small></a>
							<a class="quick-link" href="/delib/deliberationSemester"><i class="fa fa-check-square-o" aria-hidden="true"></i><span>Deliberate a semester</span><small>Deliberation</small></a>
							<a class="quick-link" href="/gradeManagement"><i class="fa fa-pencil" aria-hidden="true"></i><span>Edit grades</span><small>Grades</small></a>
						</sec:authorize>
					</nav>
				</div>
			</section>

			<section class="card">
				<div class="card-header">
					<span class="card-header-title">Account</span>
				</div>
				<div class="card-body">
					<nav class="quick-links" aria-label="Account">
						<a class="quick-link" href="/account"><i class="fa fa-cog" aria-hidden="true"></i><span>Account settings</span><small>Password, username</small></a>
						<a class="quick-link" href="/delib/listDelib"><i class="fa fa-history" aria-hidden="true"></i><span>Past deliberations</span><small>History</small></a>
					</nav>
				</div>
			</section>
		</div>
	</layout:put>
</layout:extends>

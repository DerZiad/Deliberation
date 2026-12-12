<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Modules</div>
				<h1>Modules</h1>
				<p>Every module, with its program and semester.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<div class="table-wrap"><table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Name</th>
							<th>Program</th>
							<th>Semester</th>
							<th>Institution</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="module" items="${modules}">
							<tr>
								<td><a href="/admin/module/profile/${module.id_module}">${module.module_label}</a></td>
								<td><a href="/admin/module/profile/${module.id_module}">${module.semester.level.program.program_name}</a></td>
								<td><a href="/admin/module/profile/${module.id_module}">${module.semester.semester_label}</a></td>
								<td><a href="/admin/module/profile/${module.id_module}">${module.semester.level.program.institution.institution_name}</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table></div>
			</div>
		</div>

	</layout:put>
</layout:extends>
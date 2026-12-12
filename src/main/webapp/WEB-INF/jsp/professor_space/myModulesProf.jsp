<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="layout-prof.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Teaching</div>
				<h1>My elements</h1>
				<p>Elements you teach. Open one to see its students and enter grades.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<div class="table-wrap"><table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Name</th>
							<th>Module</th>
							<th>Program</th>
							<th>Semester</th>
							<th>Institution</th>
							<th>Students</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="element" items="${elements}">
							<tr>
								<td>${element.element_label}</td>
								<td>${element.element_label}</td>
								<td>${element.module.semester.level.program.program_name}</td>
								<td>${element.module.semester.semester_label}</td>
								<td> ${element.module.semester.level.program.institution.institution_name}</td>
								<td><a href="/professor/listElements/${element.id_element}">Students</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table></div>
			</div>
		</div>

	</layout:put>
</layout:extends>
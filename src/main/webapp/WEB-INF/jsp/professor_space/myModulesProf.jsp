<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="layout-prof.jsp">
	<layout:put block="content" type="REPLACE">

		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">My elements</h5>
				<table class="mb-0 table table-striped">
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
								<td style="color: black">${element.element_label}</td>
								<td style="color: black">${element.element_label}</td>
								<td style="color: black">${element.module.semester.level.program.program_name}</td>
								<td style="color: black">${element.module.semester.semester_label}</td>
								<td style="color: black"> ${element.module.semester.level.program.institution.institution_name}</td>
								<td><a style="color: black" href="/professor/listElements/${element.id_element}">Students</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>

	</layout:put>
</layout:extends>
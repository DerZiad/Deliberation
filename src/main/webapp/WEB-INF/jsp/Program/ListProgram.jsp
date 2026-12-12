<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">

		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">List des filières</h5>
				<table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Name</th>
							<th>Établissement</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="program" items="${programs}">
							<tr>
								<td><a style="color: black" href="/admin/program/profile/${program.id_program}">${program.program_name}</a></td>
								<td><a style="color: black" href="/admin/program/profile/${program.id_program}">${program.institution.institution_name}</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>

	</layout:put>
</layout:extends>
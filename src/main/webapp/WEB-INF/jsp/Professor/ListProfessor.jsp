<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">

		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">List des professors</h5>
				<table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Name</th>
							<th>Prénom</th>
							<th>Email</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="professor" items="${professors}">
							<tr>
								<td><a style="color: black" href="/admin/professor/profile/${professor.id_professor}">${professor.professor_name}</a></td>
								<td><a style="color: black" href="/admin/professor/profile/${professor.id_professor}">${professor.professor_firstname}</a></td>
								<td><a style="color: black" href="/admin/professor/profile/${professor.id_professor}">${professor.email_professor}</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>

	</layout:put>
</layout:extends>
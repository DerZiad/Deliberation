<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Institutions</div>
				<h1>Professors of ${institution.institution_name}</h1>
				<p>Professors who teach an element in one of this institution's programs.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<div class="table-wrap"><table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Name</th>
							<th>First name</th>
							<th>Email</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="professor" items="${professors}">
							<tr>
								<td><a href="/admin/professor/profile/${professor.id_professor}">${professor.professor_name}</a></td>
								<td><a href="/admin/professor/profile/${professor.id_professor}">${professor.professor_firstname}</a></td>
								<td><a href="/admin/professor/profile/${professor.id_professor}">${professor.email_professor}</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table></div>
			</div>
		</div>

	</layout:put>
</layout:extends>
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
				<h1>Institutions</h1>
				<p>Faculties and schools that offer programs.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<div class="table-wrap"><table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Name</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="institution" items="${institutions}">
							<tr>
								<td><a href="/admin/institution/profile/${institution.id_institution}">${institution.institution_name}</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table></div>
			</div>
		</div>

	</layout:put>
</layout:extends>
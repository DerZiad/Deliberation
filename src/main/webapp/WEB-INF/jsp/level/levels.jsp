<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Programs</div>
				<h1>Levels of ${program.program_name}</h1>
				<p>Each level holds two semesters. Open a semester to edit it.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<input type="hidden" name="id_program"
					value="${program.id_program }" />
				<div class="card-toolbar"><h5 class="card-title">Levels</h5><a class="btn btn-primary" href="/admin/program/profile/${program.id_program}/levels/create"><i class="fa fa-plus" aria-hidden="true"></i> Add a level</a></div>

				<div class="table-wrap"><table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Level</th>
							<th>Semester</th>
							<th>Semester actions</th>
							<th>Graduating</th>
							<th></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="level" items="${levels}">
							<tr>
								<td><a
									href="/admin/program/profile/${program.id_program}/levels/modify/${level.id_level }">${level.level_label}</a></td>
								<td><c:forEach var="semester" items="${level.semesters}">
										<a
											href="/admin/program/profile/${program.id_program}/levels/semesters/modify/${semester.id_semester}">${semester.semester_label}</a>
									</c:forEach></td>
								<td><a href="/admin/program/profile/${program.id_program}/levels/semesters/create" title="Add a semester"><i class="fa fa-plus-circle"></i></a></td>
								<c:if test="${level.graduating eq true}">
									<td><a class="btn btn-sm btn-outline-primary"
										href="/admin/program/profile/${program.id_program}/levels/graduate/${level.id_level }?graduating=0">Unmark graduating</a></td>
								</c:if>


								<c:if test="${level.graduating eq false}">
									<td><a class="btn btn-sm btn-outline-primary"
										href="/admin/program/profile/${program.id_program}/levels/graduate/${level.id_level }?graduating=1">Mark as graduating</a></td>
								</c:if>
								<td><a title="Delete level"
									href="/admin/program/profile/${program.id_program}/levels/delete/${level.id_level}"><i
										class="fa fa-trash"></i> </a></td>


							</tr>
						</c:forEach>
					</tbody>
				</table></div>
			</div>
		</div>

	</layout:put>
</layout:extends>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">

		<div class="main-card mb-3 card">
			<div class="card-body">
				<input type="hidden" name="id_program"
					value="${program.id_program }" />
				<div class="row">
					<div class="col-md-6">
						<h5 class="card-title">List des levels</h5>
					</div>
					<div class="col-md-4"></div>
					<div class="col-md-2">
						<a
							href="/admin/program/profile/${program.id_program}/levels/create"><i
							class="fas fa-plus-circle"></i> </a>
					</div>
				</div>

				<table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Level</th>
							<th>Semester</th>
							<th>Action sur semester</th>
							<th>Graduating</th>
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
								<td><a class="btn btn-primary"
									href="/admin/program/profile/${program.id_program}/levels/semesters/create"><i
										class="fas fa-plus-circle"></i> </a></td>
								<c:if test="${level.graduating eq true}">
									<td><a class="btn btn-primary"
										href="/admin/program/profile/${program.id_program}/levels/graduate/${level.id_level }?graduating=0">delete
											graduation</a></td>
								</c:if>


								<c:if test="${level.graduating eq false}">
									<td><a class="btn btn-primary"
										href="/admin/program/profile/${program.id_program}/levels/graduate/${level.id_level }?graduating=1">add
											graduation</a></td>
								</c:if>
								<td><a class="btn btn-primary"
									href="/admin/program/profile/${program.id_program}/levels/delete/${level.id_level}"><i
										class="fas fa-trash"></i> </a></td>


							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>

	</layout:put>
</layout:extends>
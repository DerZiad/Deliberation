<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="${mero}">
	<layout:put block="content" type="REPLACE">

		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">List de déliberations</h5>
			</div>
			<div class="card-body">
				<table class="mb-0 table table-striped" id="myTable">
					<thead>
						<tr>
							<th class="th-sm">Deliberation</th>
							<th class="th-sm">Année academic</th>
							<th class="th-sm">Program</th>
							<th class="th-sm">Type déliberation</th>
							<th class="th-sm">Element</th>
							<th class="th-sm">Action</th>
						</tr>
					</thead>
					<tbody id="grades">
						<c:forEach var="deliberation" items="${deliberations}">
							<tr>
								<c:if test="${deliberation.element ne null}">
									<td style="color: black">${deliberation.delibered ? "Retake":"Regular"}</td>
								</c:if>
								<c:if test="${deliberation.element eq null}">
									<td>Deliberation</td>
								</c:if>
								<td style="color: black">${deliberation.academicYear.academic_year}</td>
								<c:if test="${deliberation.element ne null }">
									<td style="color: black">${deliberation.element.module.
									semester.level.program.program_name}</td>
									<td style="color: black">Element</td>
									<td style="color: black">${deliberation.element.element_label }</td>

								</c:if>
								<c:if test="${deliberation.module ne null }">
									<td style="color: black">${deliberation.module.
									semester.level.program.program_name}</td>
									<td style="color: black">Module</td>
									<td style="color: black">${deliberation.module.module_label }</td>

								</c:if>
								<c:if test="${deliberation.level ne null }">
									<td style="color: black">${deliberation.level
									.program.program_name}</td>
									<td style="color: black">Level</td>
									<td style="color: black">${deliberation.level.level_label}</td>
								</c:if>
								<c:if test="${deliberation.semester ne null }">
									<td>${deliberation.semester.level.program.program_name}</td>
									<td style="color: black">Semester</td>
									<td style="color: black">${deliberation.semester.semester_label }</td>
								</c:if>
								<td><a
									href="/delib/listDelib?id=${deliberation.idDeliberation }"
									class="btn btn-danger">View</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>

	</layout:put>
</layout:extends>
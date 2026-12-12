<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="${baseLayout}">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Deliberation</div>
				<h1>Deliberation history</h1>
				<p>Every deliberation that has been run, with its academic year and session.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
			</div>
			<div class="card-body">
				<c:choose>
				<c:when test="${empty deliberations}">
				<div class="empty-state">
					<i class="fa fa-balance-scale" aria-hidden="true"></i>
					<h3>No deliberation yet</h3>
					<p>Deliberations appear here once one has been run for an element, a module, a semester or a level.</p>
				</div>
				</c:when>
				<c:otherwise>
				<div class="table-wrap"><table class="mb-0 table table-striped" id="myTable">
					<thead>
						<tr>
							<th class="th-sm">Deliberation</th>
							<th class="th-sm">Academic year</th>
							<th class="th-sm">Program</th>
							<th class="th-sm">Deliberation type</th>
							<th class="th-sm">Element</th>
							<th class="th-sm">Action</th>
						</tr>
					</thead>
					<tbody id="grades">
						<c:forEach var="deliberation" items="${deliberations}">
							<tr>
								<c:if test="${deliberation.element ne null}">
									<td>${deliberation.delibered ? "Retake":"Regular"}</td>
								</c:if>
								<c:if test="${deliberation.element eq null}">
									<td>Deliberation</td>
								</c:if>
								<td>${deliberation.academicYear.academic_year}</td>
								<c:if test="${deliberation.element ne null }">
									<td>${deliberation.element.module.
									semester.level.program.program_name}</td>
									<td>Element</td>
									<td>${deliberation.element.element_label }</td>

								</c:if>
								<c:if test="${deliberation.module ne null }">
									<td>${deliberation.module.
									semester.level.program.program_name}</td>
									<td>Module</td>
									<td>${deliberation.module.module_label }</td>

								</c:if>
								<c:if test="${deliberation.level ne null }">
									<td>${deliberation.level
									.program.program_name}</td>
									<td>Level</td>
									<td>${deliberation.level.level_label}</td>
								</c:if>
								<c:if test="${deliberation.semester ne null }">
									<td>${deliberation.semester.level.program.program_name}</td>
									<td>Semester</td>
									<td>${deliberation.semester.semester_label }</td>
								</c:if>
								<td><a
									href="/delib/listDelib?id=${deliberation.idDeliberation }"
									class="btn btn-danger">View</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table></div>
				</c:otherwise>
				</c:choose>
			</div>
		</div>

	</layout:put>
</layout:extends>
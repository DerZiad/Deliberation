<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Enrollment</div>
				<h1>Pedagogical enrollments</h1>
				<p>Elements this student is enrolled in, by academic year.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<div class="table-wrap"><table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Element</th>
							<th>Year</th>
							<th>Module</th>
							<th>Semester</th>
							<th>Level</th>
							<th>Program</th>
							<th>Institution</th>
							<th>Enrollment type</th>
							<th>Action</th>

						</tr>
					</thead>
					<tbody>
						<c:forEach var="enrollment" items="${enrollments}">
							<tr>
								<td>${enrollment.element.element_label}</td>
								<td>${enrollment.academic_year }</td>
								<td>${enrollment.id_pedagogical_enrollment.element.module.module_label}</td>
								<td>${enrollment.id_pedagogical_enrollment.element.module.semester.semester_label }</td>
								<td>${enrollment.id_pedagogical_enrollment.element.module.semester.level.level_label }</td>
								<td>${enrollment.id_pedagogical_enrollment.element.module.semester.level.program.program_name }</td>
								<td>${enrollment.id_pedagogical_enrollment.element.module.semester.level.program.institution.institution_name }</td>
								<td>${enrollment.enrollment_type }</td>
							</tr>
						</c:forEach>
					</tbody>
				</table></div>

			</div>
		</div>
		<script>

		
		</script>
	</layout:put>
</layout:extends>
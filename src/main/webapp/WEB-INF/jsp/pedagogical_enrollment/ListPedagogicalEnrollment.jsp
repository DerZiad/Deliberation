<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">

		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">List des enrollments d'étudiants</h5>
				<table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Element</th>
							<th>Année</th>
							<th>Module</th>
							<th>Semester</th>
							<th>Level</th>
							<th>Program</th>
							<th>Institution</th>
							<th>Type Enrollment</th>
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
				</table>

			</div>
		</div>
		<script>

		
		</script>
	</layout:put>
</layout:extends>
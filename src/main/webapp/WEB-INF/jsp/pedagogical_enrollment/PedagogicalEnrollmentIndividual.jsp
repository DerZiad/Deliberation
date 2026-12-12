<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Enrollment</div>
				<h1>New pedagogical enrollment</h1>
				<p>Enroll the student in an element for an academic year.</p>
			</div>
		</header>
		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class=""
					action="/admin/pedagogicalEnrollment/create/${administrative_enrollment.program.id_program}/${administrative_enrollment.student.id_student}"
					method="POST">
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Academic year</label> <select name="year"
									id="exampleSelect" class="form-control">
									<c:forEach var="year" items="${years}">
										<option value="${year.id_academic_year }">${year }</option>
									</c:forEach>
								</select>
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Enrollment type</label><select
									name="type-enrollment" id="exampleSelect" class="form-control">
									<!--  Noch nicht -->
									<c:forEach var="type" items="${types}">
										<option value="${type}">${type}</option>
									</c:forEach>
								</select>
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Elements</label> <select name="lists"
									id="exampleSelect" class="form-control">

								</select>
							</div>
						</div>
					</div>

					<button class="mt-2 btn btn-primary col-md-12" type="submit">Save</button>
				</form>
			</div>
		</div>
		<script>
			var modules = JSON.parse('${modules}');
			var elements = JSON.parse('${elements}');
			var semesters = JSON.parse('${semesters}');
			jQuery(document).ready(function(){
				$('select[name=type-enrollment]').change(function(){
					let listvalue = $('select[name=type-enrollment]').val();
					$('select[name=lists]').html("");
					if(listvalue == 'semester'){
						var lists_options = "";
						for (var i = 0; i < semesters.length; i++) {
							let id = semesters[i].id_semester;
							let name = semesters[i].semester_label;
							lists_options = lists_options + "<option value=" + id + "> " + name +  "</option> \n";
						}
						$('select[name=lists]').html(lists_options);
					}else if(listvalue == 'module'){
						var lists_options = "";
						for (var i = 0; i < modules.length; i++) {
							let id = modules[i].id_module;
							let name = modules[i].module_label;
							lists_options = lists_options + "<option value=" + id + "> " + name +  "</option> \n";
						}
						$('select[name=lists]').html(lists_options);
					}else{
						var lists_options = "";
						for (var i = 0; i < modules.length; i++) {
							let id = elements[i].id_element;
							let name = elements[i].element_label;
							lists_options = lists_options + "<option value=" + id + "> " + name +  "</option> \n";
						}
						$('select[name=lists]').html(lists_options);
					}
				});
			});
		</script>
	</layout:put>
</layout:extends>
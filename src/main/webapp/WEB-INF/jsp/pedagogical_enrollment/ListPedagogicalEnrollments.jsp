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
				<p>Filter enrollments by academic year, program, semester and type.</p>
			</div>
		</header>
		<div class="main-card mb-3 card">
			<div class="card-body">
				<form action="/admin/enrollment/ListAdministrativeEnrollment"
					method="POST">
					<div class="col-md-6">
						<div class="position-relative form-group">
							<input type="checkbox" class="form-class" name="checkProgram"
								checked /> <label for="Program" class="">Program</label> <select
								id="listProgram" name="id_program" class="form-control">
								<c:forEach var="program" items="${programs}">
									<option value="${program.id_program }">${program.program_name }</option>
								</c:forEach>

							</select>
						</div>
					</div>
					<div class="col-md-6">
						<div class="position-relative form-group">
							<input type="checkbox" class="form-class" name="checkYear"
								checked /> <label for="Program" class="">Academic year</label> <select id="listYear" name="id_academic_year"
								id="myInput" class="form-control">
								<c:forEach var="year" items="${academic_years}">
									<option value="${year.id_academic_year }">${year.academic_year }</option>
								</c:forEach>

							</select>
						</div>
					</div>
					<div class="col-md-6">
						<div class="position-relative form-group">
							<input type="checkbox" class="form-class" name="checkSemester"
								checked /> <label for="semester" class="">Semester</label> <select
								id="listSemester" name="id_semester" id="myInput"
								class="form-control">

							</select>
						</div>

					</div>
					<div class="col-md-6">
						<div class="position-relative form-group">
							<input type="checkbox" class="form-class" name="checkmodule"
								checked /> <label for="module" class="">Module</label> <select
								id="listmodule" name="id_module" id="myInput"
								class="form-control">

							</select>
						</div>

					</div>
					<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="typedeliberation" class="">Enrollment type</label>
								<div class="row">
									<div class="col-md-4">
										<input type="radio" id="semester" name="enrollmentType"
											value="semester" checked>
									</div>
									<div class="col-md-4">
										<label for="box">Enrollment by semester</label>
									</div>

								</div>
								<div class="row">
									<div class="col-md-4">
										<input type="radio" id="module" name="enrollmentType"
											value="module">
									</div>
									<div class="col-md-4">
										<label for="box">Enrollment by module</label>
									</div>
								</div>
								<div class="row">
									<div class="col-md-4">
										<input type="radio" id="element" name="enrollmentType"
											value="element" checked>
									</div>
									<div class="col-md-4">
										<label for="box">Enrollment by element</label>
									</div>

								</div>
							</div>
						</div>
					<div class="col-md-9">
						<div class="position-relative form-group">
							<button class="btn btn-success">Show</button>
						</div>

					</div>
				</form>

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
var modules = JSON.parse('${modulesjson}');
var semesters = JSON.parse('${semestersJson}');
		
jQuery(document).ready(function(){
			$('select[name=id_program]').change(function(){
				filiterSemester();
			});
		
			$('select[name=id_semester]').change(function(){
				filterModule();
			});
			

			$("input[name=checkProgram]").click(function(){
				enable_cb($("input[name=checkProgram]"),'select[id=listProgram]',"id_program ");		
				if ($('input[name=checkProgram]').is(':checked')) {
					$('select[id=listProgram]').attr("name","id_program");
					$('select[id=listProgram]').removeAttr("disabled");
					filiterSemester();
				} else {
					$(select).attr("disabled", true);
					$(select).attr("name","auto");
					filiterSemester();
				}
			});
		
			$("input[name=checkYear]").click(function(){
				enable_cb($('input[name=checkYear]'),"select[id=listYear]","id_academic_year");
			});
		
			$("input[name=checkSemester]").click(function(){
				enable_cb($('input[name=checkSemester]'),"select[id=listSemester]","id_semester",filterModule());
			});
		
			$("input[name=checkmodule]").click(function(){
				enable_cb($('input[name=checkmodule]'),"select[id=listmodule]","id_module");
			});
			filiterSemester();
});

function enable_cb(checkboxobject,select,oldname,functionto) {
	if (checkboxobject.is(':checked')) {
		$(select).attr("name",oldname);
		$(select).removeAttr("disabled");
		functionto();
	} else {
		$(select).attr("disabled", true);
		$(select).attr("name","auto");
		functionto();
	}
}

function filterModule(){
			
			var semester = $('select[name=id_semester]').val();
			var program = $('select[name=id_program]').val();
			
			var chmodule = "";
			var check  = false;
			for(let i = 0;i<modules.length;i++){
				check  = false;
				
				if($("input[name=checkProgram]").is(':checked')){
					if(modules[i].id_program == program){
						check = true;
					}
				}
				
				if($("input[name=checkSemester]").is(':checked')){
					check = false;
					if(modules[i].id_semester == semester){
						check = true;
					}
				}
				

				
				if(check){
					chmodule = chmodule + '<option value="' + modules[i].id_module + '">' + modules[i].module_label + '</option>';
				}
			}
			$('select[name=id_module]').html(chmodule);
}
		
function filiterSemester(){
			var program = $('select[name=id_program]').val();
			
			var chSemester = "";
			for(let i = 0;i<semesters.length;i++){
				if($("input[name=checkProgram]").is(':checked')){
					if(semesters[i].id_program == program){
						chSemester = chSemester + '<option value="' + semesters[i].id_semester +'">' + semesters[i].semester_label + '</option>';
					}
				}
			}
			$('select[name=id_semester]').html(chSemester);
			filterModule();
}
		</script>
	</layout:put>
</layout:extends>
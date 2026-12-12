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
				<h5 class="card-title">List des enrollments administrative
					des students</h5>
				<form action="/admin/enrollment/ListAdministrativeEnrollment"
					method="POST">
					<div class="col-md-6">
						<div class="position-relative form-group">
							<input type="checkbox" class="form-class" name="checkYear"
								checked /> <label for="Program" class="">Année
								universitaire</label> <select id="listYear" name="id_academic_year"
								id="myInput" class="form-control">
								<c:forEach var="year" items="${academic_years}">
									<option value="${year.id_academic_year }">${year.academic_year }</option>
								</c:forEach>

							</select>
						</div>
					</div>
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
					<div class="col-md-9">
						<div class="position-relative form-group">
							<button class="btn btn-success">Valider</button>
						</div>

					</div>
				</form>

				<table class="mb-0 table table-hover" id="myTable">
					<thead>
						<tr>
							<th class="th-sm">Massar</th>
							<th class="th-sm">Name Student</th>
							<th class="th-sm">Date de preinscription</th>
							<th class="th-sm">Date Validation d'enrollment</th>
							<th class="th-sm">Année Académique</th>
							<th class="th-sm">Program</th>
							<th class="th-sm">Institution</th>
							<th class="th-sm">Enrollment administrative</th>
							<th class="th-sm">Enrollment pédagogique</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="enrollment" items="${EnrollmentAssociative}">
							<tr>
								<td><a style="color: black">
										${enrollment.composite_association_id.student.massar_edu}</a></td>
								<td><a style="color: black">
										${enrollment.composite_association_id.student.first_name_fr}
										${enrollment.composite_association_id.student.last_name_fr}</a>
								</td>

								<td><a style="color: black">
										${enrollment.date_pre_enrollment.toString().substring(0,10)}</a>
								</td>
								<td><a style="color: black">
										${enrollment.date_valid_enrollment.toString().substring(0,10)}</a>
								</td>
								<td><a style="color: black">

										${enrollment.academic_year}</a></td>
								<td><a style="color: black">

										${enrollment.composite_association_id.program.program_name}</a></td>
								<td><a style="color: black">

										${enrollment.composite_association_id.program.institution.institution_name}</a></td>
								<td><i class="fa fa-fw" aria-hidden="true"
									title="Copy to use pencil-square-o"><a
										href="PageModifyAdministrativeEnrollment/${enrollment.composite_association_id.program.id_program}/${enrollment.composite_association_id.student.id_student }"
										style="font-size: 20px;"></a></i> <i class="fa fa-fw"
									aria-hidden="true" title="Copy to use trash"> <!--  <a
										href="DeleteAdministrativeEnrollment/${enrollment.composite_association_id.program.id_program}/${enrollment.composite_association_id.student.id_student }"
										style="color: red; font-size: 20px;"></a>-->
								</i></td>

								<td><a
									href="/admin/pedagogicalEnrollment/create/${ enrollment.program.id_program}/${enrollment.student.id_student}"
									style="font-size: 20px;"><i class="fas fa-plus-square"
										aria-hidden="true" title="edit"></i></a> <a
									href="/admin/pedagogicalEnrollment/listEnrollments/${enrollment.student.id_student}"
									style="color: red; font-size: 20px;"><i class="fas fa-list"
										aria-hidden="true" title="list"></i></a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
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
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
				<div class="eyebrow">Grades</div>
				<h1>Edit grades</h1>
				<p>Find students by academic year, program, semester and element, then correct their grades.</p>
			</div>
		</header>
		<div class="main-card mb-3 card">
			<div class="card-body">
				<form action="/gradeManagement" method="POST">
					<div class="col-md-6">
						<div class="position-relative form-group">
							<label for="Program" class="">Academic year</label> <select
								id="listYear" name="id_academic_year" id="myInput"
								class="form-control">
								<c:forEach var="year" items="${academicYears}">
									<option value="${year.id_academic_year }">${year.academic_year }</option>
								</c:forEach>

							</select>
						</div>
					</div>
					<div class="col-md-6">
						<label class="check-label"><input type="checkbox" name="chProgram" checked/> Filter by program</label>
						<div class="position-relative form-group">

							<label for="Program" class="">Program</label> <select
								id="listProgram" name="id_program" class="form-control">
								<c:forEach var="program" items="${programs}">
									<option value="${program.id_program }">${program.program_name }</option>
								</c:forEach>

							</select>
						</div>
					</div>

					<div class="col-md-6">
						<label class="check-label"><input type="checkbox" name="chLevel" checked/> Filter by level</label>
						<div class="position-relative form-group">
							<label for="semester" class="">Level</label> <select
								id="listLevel" name="id_level" id="myInput"
								class="form-control">

							</select>
						</div>

					</div>

					<div class="col-md-6">
						<label class="check-label"><input type="checkbox" name="chSemester" checked/> Filter by semester</label>
						<div class="position-relative form-group">
							<label for="semester" class="">Semester</label> <select
								id="listSemester" name="id_semester" id="myInput"
								class="form-control">

							</select>
						</div>

					</div>
					<div class="col-md-6">
						<label class="check-label"><input type="checkbox" name="chmodule" checked/> Filter by module</label>
						<div class="position-relative form-group">
							<label for="module" class="">Module</label> <select
								id="listmodule" name="id_module" id="myInput"
								class="form-control">

							</select>
						</div>

					</div>
					<div class="col-md-6">
						<label class="check-label"><input type="checkbox" name="chelement" checked/> Filter by element</label>
						<div class="position-relative form-group">
							<label for="semester" class="">Element</label> <select
								id="listelement" name="id_element" id="myInput"
								class="form-control">

							</select>
						</div>

					</div>
					<div class="col-md-9">
						<div class="position-relative form-group">
							<button class="btn btn-success">Show</button>
						</div>

					</div>
				</form>

			</div>
		</div>
		<script>
var elements = JSON.parse('${elementsjson}');
var modules = JSON.parse('${modulesjson}');
var semesters = JSON.parse('${semestersJson}');
var levels = JSON.parse('${levelsJson}');

jQuery(document).ready(function(){

			$('input[name=chLevel]').click(function(){
				enable_cb($('input[name=chLevel]'),enableLevel,disableLevel);
			});
		
			$('input[name=chSemester]').click(function(){
				enable_cb($('input[name=chSemester]'),enableSemester,disableSemester);
			});
			$('input[name=chmodule]').click(function(){
				enable_cb($('input[name=chmodule]'),enableModule,disableModule);
			});

			$('input[name=chelement]').click(function(){
				enable_cb($('input[name=chelement]'),enableElement,disableElement);
			});


			$('select[name=id_program]').change(function(){
				filterLevel();
			});
		
			$('select[name=id_semester]').change(function(){
				filterModule();
			});
			$('select[name=id_level]').change(function(){
				filterSemester();
			});

			$('select[name=id_module]').change(function(){
				filterElement();
			});
			filterLevel();

});

function filterLevel(){
	var program = $('select[name=id_program]').val();
	var chLevel = "";
	for(let i=0;i<levels.length;i++){
		if(levels[i].id_program == program){
			chLevel = chLevel + '<option value="' + levels[i].id_level + '">' + levels[i].level_label + '</option>';
		}
	}
	$('select[name=id_level]').html(chLevel);
	filterSemester();
}

function filterModule(){
			
		var semester = $('select[name=id_semester]').val();
		var chmodule = "";
		for(let i = 0;i<modules.length;i++){
				if(modules[i].id_semester == semester){
					chmodule = chmodule + '<option value="' + modules[i].id_module + '">' + modules[i].module_label + '</option>';
				}
		}
		$('select[name=id_module]').html(chmodule);
		filterElement();
}
		
function filterSemester(){
			var level = $('select[name=id_level]').val();
			
			var chSemester = "";
			for(let i = 0;i<semesters.length;i++){
					if(semesters[i].id_level == level){
						chSemester = chSemester + '<option value="' + semesters[i].id_semester +'">' + semesters[i].semester_label + '</option>';
					}
			}
			$('select[name=id_semester]').html(chSemester);
			filterModule();
}

function filterElement(){
			
			var courseModule = $('select[name=id_module]').val();
			var chelement = "";
			for(let i = 0;i<elements.length;i++){
				if(elements[i].id_module == courseModule){
					chelement = chelement + '<option value="' + elements[i].id_element + '">' + elements[i].element_label + '</option>';
				}
			}
			$('select[name=id_element]').html(chelement);
}

function enable_cb(checkboxobject,enableFunction,disableFunction) {
	if (checkboxobject.is(':checked')) {
		enableFunction();
	} else {
		disableFunction();
	}
}


function enableElement(select){
	$('select[id=listelement]').attr("name","id_element");
	$('select[id=listelement]').removeAttr("disabled");
	enableModule();
}
function enableModule(){
	$('select[id=listmodule]').attr("name","id_module");
	$('select[id=listmodule]').removeAttr("disabled");
	enableSemester();
}
function enableSemester(){
	$('select[id=listSemester]').attr("name","id_semester");
	$('select[id=listSemester]').removeAttr("disabled");
	enableLevel();
}
function enableLevel(){
	$('select[id=listLevel]').attr("name","id_level");
	$('select[id=listLevel]').removeAttr("disabled");
}


function disableLevel(){
	$('select[id=listLevel]').attr("disabled", true);
	$('select[id=listLevel]').attr("name","auto");
	disableSemester();
}

function disableSemester(){
	$('select[id=listSemester]').attr("disabled", true);
	$('select[id=listSemester]').attr("name","auto");
	disableModule();
}

function disableModule(){
	$('select[id=listmodule]').attr("disabled", true);
	$('select[id=listmodule]').attr("name","auto");
	disableElement();
}

function disableElement(){
	$('select[id=listelement]').attr("disabled", true);
	$('select[id=listelement]').attr("name","auto");
}


		</script>
	</layout:put>
</layout:extends>
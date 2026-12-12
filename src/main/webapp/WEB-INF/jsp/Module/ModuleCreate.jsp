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
				<div class="eyebrow">Modules</div>
				<h1>New module</h1>
				<p>A module belongs to a semester. It is either a single element or made of several elements.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class="" action="/admin/module/create" method="POST">
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Module name</label><input
									name="name" id="name" placeholder="Module name" type="text"
									class="form-control">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="institution_id" class="">Institution</label> <select
									name="institution_id" id="exampleSelect" class="form-control">
								</select>
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="program_id" class="">Program</label> <select
									name="program_id" id="exampleSelect" class="form-control">
								</select>
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="level_id" class="">Level</label> <select
									name="level_id" id="exampleSelect" class="form-control">
								</select>
							</div>
						</div>
					</div>

					<div class="form-row">
						<div class="position-relative form-group">
							<label for="semester_id" class="">Semester</label> <select
								name="semester_id" id="exampleSelect" class="form-control">
							</select>
						</div>
					</div>

					<div class="form-row">
						<div class="col-md-12">
							<div class="position-relative form-group">
								<label for="professor_id" class="">Module head</label> <select name="professor_id" id="exampleSelect"
									class="form-control">
									<c:forEach var="professor" items="${professors }">
										<option value="${professor.id_professor}">
											${professor.professor_name } ${professor.professor_firstname}</option>
									</c:forEach>
								</select>
							</div>
						</div>
						<div class="col-md-12">
							<div class="position-relative form-group">
								<div class="form-check">
									<input type="checkbox" class="form-check-input"
										id="composotionmodule" name="checktheelement" value="1">
									<label class="form-check-label" for="composotionmodule">Module
										is made of a single element</label>
								</div>
							</div>
						</div>
					</div>
					<button class="mt-2 btn btn-primary col-md-6" type="submit">Save</button>
				</form>
			</div>
		</div>
		<script>
var semesters = JSON.parse('${semestersJson}');
var levels = JSON.parse('${levelsJson}');
var programs = JSON.parse('${programsJson}');
var institution = JSON.parse('${institutionJson}');
jQuery(document).ready(function(){
	$('select[name=institution_id]').change(function(){
		filterProgram();
	});
	$('select[name=program_id]').change(function(){
		filterLevel();
	});
	$('select[name=level_id]').change(function(){
		filterSemester();
	});
	
	filterInstitution();
});

function filterSemester(){
	var id_level = $('select[name=level_id]').val();
	var chSemester = "";
	for(let i=0;i<semesters.length;i++){
		if(semesters[i].id_level == id_level){
			chSemester = chSemester + '<option value="' + semesters[i].id_semester + '">' + semesters[i].semester_label + '</option>';
		}
	}

	$('select[name=semester_id').html(chSemester);
}

function filterLevel(){
	var id_program = $('select[name=program_id]').val();
	var chLevel = "";
	for (var i =0; i < levels.length;i++){
		if(levels[i].id_program == id_program){
			chLevel = chLevel + '<option value="' + levels[i].id_level + '">' + levels[i].level_label + '</option>';
		}
	}
	$('select[name=level_id').html(chLevel);
	filterSemester();
}

function filterProgram(){
	var id_institution = $('select[name=institution_id]').val();
	var chProgram = "";
	for (var i =0; i < programs.length;i++){
		if(programs[i].id_institution == id_institution){
			chProgram = chProgram + '<option value="' + programs[i].id_program + '">' + programs[i].program_label + '</option>';
		}
	}
	$('select[name=program_id').html(chProgram);
	filterLevel();
}

function filterInstitution(){
	var chInstitution = "";
	for (var i =0; i < institution.length;i++){
		chInstitution = chInstitution + '<option value="' + institution[i].id_institution + '">' + institution[i].institution_name + '</option>';
	}
	$('select[name=institution_id').html(chInstitution);
	filterProgram();
}

		
	</script>

	</layout:put>
</layout:extends>
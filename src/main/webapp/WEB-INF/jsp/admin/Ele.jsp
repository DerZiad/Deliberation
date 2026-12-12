<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<layout:extends name="${baseLayout }">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Deliberation</div>
				<h1>Deliberation by module</h1>
				<p>Combine the element grades of a module, regular session first, then retake.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class="" action="/delib/deliberationmodule" method="POST">
					<input type="hidden" name="type" value="byModule" />
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class="">Academic years</label> <select
									name="year" id="exampleSelect" class="form-control">
										<option value="${year.id_academic_year }">${year }</option>
								</select>
							</div>
						</div>
						<c:if
							test="${user.isProgramHead() or user.isAdministrator()}">
							<div class="col-md-6">
								<div class="position-relative form-group">

									<label for="program" class="">Program</label> <select
										name="program" id="exampleSelect" class="form-control">
										<c:forEach var="program" items="${programs}">
											<option value="${program.id_program }">${program.program_name}</option>
										</c:forEach>
									</select>
								</div>
							</div>

							<div class="col-md-6">
								<div class="position-relative form-group">
									<label for="element-class" class="element-class">Semester</label>
									<select name=semester id="exampleSelect" class="form-control">
										<c:forEach items="${semesters }" var="semester">
											<option value="${semester.id_semester }">${semester.semester_label }</option>
										</c:forEach>
									</select>
								</div>
							</div>
						</c:if>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="element-class" class="element-class">Module</label>
								<select name="element" id="exampleSelect" class="form-control">
								</select>
							</div>
						</div>
						<button class="mt-2 btn btn-primary col-md-12" type="submit">Run deliberation</button>
					</div>
				</form>
				<c:if test="${error ne null }">
					<br>
					<br>
					<div class="card alert alert-danger" role="alert">
						<div class="card-body">
							<h5 class="card-title">${error.title }</h5>
							<p class="card-text">${error.getMessage() }</p>
						</div>
					</div>
				</c:if>
			</div>
		</div>
		<script>
var modules = JSON.parse('${modulesjson}');
var semesters = JSON.parse('${semestersJson}');

jQuery(document).ready(function(){
	$('select[name=program]').change(function(){
		filterSemester();
	});

	$('select[name=semester]').change(function(){
		filterModule();
	});
	
	$('input[id=regular]').click(function(){
				$('div[id=retakeGrade]').hide();
	});
			
	$('input[id=retake]').click(function(){
			$('div[id=retakeGrade]').show();
	});
	
	filterSemester();
});
function filterModule(){
	
	var semester = $('select[name=semester]').val();
	
	
	<c:if test="${user.isModuleHead()}">
		var chmodule = "";
		for(let i = 0;i<modules.length;i++){
				chmodule = chmodule + '<option value="' + modules[i].id_module + '">' + modules[i].module_label + '</option>';
		}
	</c:if>
	
	<c:if test="${not user.isModuleHead()}">
			var chmodule = "";
			for(let i = 0;i<modules.length;i++){
				if(modules[i].id_semester == semester){
					chmodule = chmodule + '<option value="' + modules[i].id_module + '">' + modules[i].module_label + '</option>';
				}
			}
	</c:if>


	$('select[name=element]').html(chmodule);
}

function filterSemester(){
	var program = $('select[name=program]').val();

	var chSemester = "";
	for(let i = 0;i<semesters.length;i++){
			if(semesters[i].id_program == program){
			chSemester = chSemester + '<option value="' + semesters[i].id_semester +'">' + semesters[i].semester_label + '</option>';
		}
	}
	$('select[name=semester]').html(chSemester);
	filterModule();
}


		</script>
	</layout:put>
</layout:extends>
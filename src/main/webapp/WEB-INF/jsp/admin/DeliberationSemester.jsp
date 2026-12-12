<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<layout:extends name="${baseLayout}">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Deliberation</div>
				<h1>Deliberation by semester</h1>
				<p>Combine the module grades of a semester for one academic year.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class="" action="/delib/deliberationSemester" method="POST">
					<input type="hidden" name="type" value="bySemester" />
					<c:if test=""></c:if>
					<div class="form-row">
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
								<label for="name" class="">Academic year</label> <select
									name="year" id="exampleSelect" class="form-control">
									<option value="${year.id_academic_year }">${year.academic_year }</option>
								</select>
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="element-class" class="element-class">Semester</label>
								<select name=element id="exampleSelect" class="form-control">
									<c:forEach items="${semesters }" var="semester">
										<option value="${semester.id_semester }">${semester.semester_label }</option>
									</c:forEach>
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
var semesters = JSON.parse('${semestersJson}');

jQuery(document).ready(function(){
	$('select[name=program]').change(function(){
		filter();
	});	
	filter();
});
function filter(){
	var program = $('select[name=program]').val();
		var chSemester = "";
		for(let i = 0;i<semesters.length;i++){
			if(semesters[i].id_program == program){
				chSemester = chSemester + '<option value="' + semesters[i].id_semester +'">' + semesters[i].semester_label + '</option>';
			}
		}
		$('select[name=element]').html(chSemester);
}
	</script>
	</layout:put>
</layout:extends>
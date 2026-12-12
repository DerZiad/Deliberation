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
				<h1>Deliberation by level</h1>
				<p>Combine the semester results of a level for one academic year.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class="" action="/delib/deliberationLevel" method="POST">
					<input type="hidden" name="type" value="byLevel" />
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
								<label for="name" class="">Academic years</label> <select
									name="year" id="exampleSelect" class="form-control">
									<option value="${year.id_academic_year}">${year}</option>
								</select>
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="element-class" class="element-class">Levels</label>
								<select name=element id="exampleSelect" class="form-control">
									<c:forEach items="${levels}" var="level">
										<option value="${level.id_level}">${level.level_label}</option>
									</c:forEach>
								</select>
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="name" class=""></label>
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
var levels = JSON.parse('${levelsJson}');

jQuery(document).ready(function(){
	$('select[name=program]').change(function(){
		var program = $('select[name=program]').val();
		var chLevel = "";
		for(let i = 0;i<levels.length;i++){
			if(semesters[i].id_program == program){
				chLevel = chLevel + '<option value="' + levels[i].id_level +'">' + levels[i].level_label + '</option>';
			}
		}
		$('select[name=level]').html(chLevel);
	});	
});
	</script>
	</layout:put>
</layout:extends>
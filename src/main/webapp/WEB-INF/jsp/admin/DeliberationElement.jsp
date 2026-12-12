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
				<h1>Deliberation by element</h1>
				<p>Compute the grade of each student for one element and session.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class="" action="/delib/deliberationelement" method="POST"
					enctype="multipart/form-data">
					<input type="hidden" name="type" value="byModule" />
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<input type="hidden" name="typedeliberation" value="REGULAR" />
								<label for="name" class="">Academic year</label> <select
									name="year" id="exampleSelect" class="form-control" required>
									<option value="${year.id_academic_year }">${year}</option>
								</select>
							</div>
						</div>
						<c:if
							test="${user.isProgramHead() or user.isAdministrator()}">
							<div class="col-md-6">
								<div class="position-relative form-group">

									<label for="program" class="">Program</label> <select
										name="program" id="exampleSelect" class="form-control"
										required>
										<c:forEach var="program" items="${programs}">
											<option value="${program.id_program }">${program.program_name}</option>
										</c:forEach>
									</select>
								</div>
							</div>

							<div class="col-md-6">
								<div class="position-relative form-group">
									<label for="element-class" class="element-class">Semester</label>
									<select name=semester id="exampleSelect" class="form-control"
										required>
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
								<select name="module" id="exampleSelect" class="form-control"
									required>
								</select>
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="element-class" class="element-class">Element</label>
								<select name="element" id="exampleSelect" class="form-control"
									required>
								</select>
							</div>
						</div>

						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="element-class" class="element-class">Upload
									grades</label> <input type="file" name="file" id="exampleSelect"
									class="form-control">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="element-class" class="element-class">Coefficient
									Controle </label> <input type="number" name="coefficientControl"
									id="exampleSelect" class="form-control">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="element-class" class="element-class">Coefficient
									Tp </label> <input type="number" name="coefficientTp"
									id="exampleSelect" class="form-control">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="element-class" class="element-class">Coefficient
									Exam </label> <input type="number" name="coefficientExam"
									id="exampleSelect" class="form-control">
							</div>
						</div>
						<button formmethod="GET" formaction="/delib/downloadRegular"
							class="mt-2 btn btn-primary col-md-12" type="submit">Download</button>
						<button class="mt-2 btn btn-primary col-md-12" type="submit">Run deliberation</button>
					</div>
				</form>
				<c:if test="${error ne null }">
					<br>
					<br>
					<div class="card alert alert-danger" role="alert">
						<div class="card-body">
							<h5 class="card-title">${error.getMessage() }</h5>
							<c:forEach var="iter" items="${error.errors}">
								<p class="card-text">${iter.key} ${iter.value }</p>
							</c:forEach>

						</div>
					</div>
				</c:if>
			</div>
		</div>
		<div class="main-card mb-3">
			<div class="card-body">
				<h5 class="card-title">Students</h5>
				<div class="table-wrap"><table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Massar</th>
							<th>Name</th>
							<th>First name</th>
						</tr>
					</thead>
					<tbody id="ds">

					</tbody>
				</table></div>
			</div>
		</div>
		<script>
var modules = JSON.parse('${modulesjson}');
var elements = JSON.parse('${elementsjson}');
var semesters = JSON.parse('${semestersJson}');

jQuery(document).ready(function(){
	$('select[name=program]').change(function(){
		filterSemester();
		changeStudents();
	});

	$('select[name=semester]').change(function(){
		filterModule();
		changeStudents();
	});
	
	$('select[name=module]').change(function(){
		filterElement();
		changeStudents();
	});
	
	filterSemester();
	changeStudents();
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
	$('select[name=module]').html(chmodule);
	filterElement();

}

function filterElement(){
	var  chelement = "";
	var selectedModule = $('select[name=module]').val();
	for(let i = 0;i<elements.length;i++){
		if(elements[i].id_module == selectedModule){
					chelement = chelement + '<option value="' + elements[i].id_element + '">' + elements[i].element_label + '</option>';
		}
	}
	$('select[name=element]').html(chelement);
	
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

function changeStudents(){
		let idelement = $('select[name=element]').val();
		let idYear = $('select[name=year]').val();

		var ch ="";
		$.ajax({
			url: '/delib/listStudents',
			type: 'get',
			data: {
				year: idYear,
				element: idelement
				},
				success: function(response) {
					var data = JSON.parse(response);
					for(let i = 0;i<data.length;i++){
						ch = ch + "<tr>";
						ch = ch + "<td>" + data[i].massar + "</td>";
						ch = ch + "<td>" + data[i].student_name + "</td>";
						ch = ch + "<td>" + data[i].student_firstname + "</td>";
						ch = ch + "</tr>";
					}
					$('tbody[id=ds]').html(ch);
				}
		});
			
}



		</script>
	</layout:put>
</layout:extends>
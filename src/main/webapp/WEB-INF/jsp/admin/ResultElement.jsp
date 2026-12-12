<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">

		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">Filter</h5>
				<form class="form-group"
					action="/delib/generatePvElement/${deliberation.idDeliberation }"
					method="GET">
					<input type="hidden" name="idDeliberation"
						value="${deliberation.idDeliberation}" />
					<div class="col-md-6">
						<div class="row">
							<div class="col-md-3">
								<div class="position-relative form-group">
									<label for="name" class="">Retake</label>
								</div>
							</div>
							<div class="col-md-2">
								<div class="position-relative form-group">
									<input name="retake" id="exampleSelect" class="form-check-input"
										type="checkbox" value="1" />
								</div>
							</div>
						</div>
					</div>
					<div class="col-md-6">
						<div class="position-relative form-group">
							<button class="btn btn-success">Download PDF summary</button>
						</div>
					</div>


				</form>
			</div>
			<div class="card-body">
				<table class="mb-0 table table-striped" id="myTable">
					<thead>
						<tr>
							<th class="th-sm">Massar</th>
							<th class="th-sm">Name</th>
							<th class="th-sm">First name</th>
							<th class="th-sm">Grade</th>
							<th class="th-sm">Status</th>
						</tr>
					</thead>
					<tbody id="grades">
						<c:forEach var="grade" items="${deliberation.getElementGrades()}">
							<tr>
								<td style="color: black">${grade.idComposed.student.massar_edu}</td>
								<td style="color: black">${grade.idComposed.student.last_name_fr}</td>
								<td style="color: black">${grade.idComposed.student.first_name_fr}</td>
								<c:if test="${grade.isAbsent() }">
									<td style="color: black">Absent</td>
								</c:if>
								<c:if test="${ not grade.isAbsent() }">
									<td style="color: black">${grade.element_grade}</td>
								</c:if>
								<td style="color: black">${grade.state}</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>
		<c:if test="${not deliberation.isDelibered() }">
			<div class="main-card mb-3 card">
				<div class="card-body">
					<h5 class="card-title">Element deliberation (retake)</h5>
					<form class=""
						action="/delib/deliberationelementprofile/${deliberation.idDeliberation }"
						method="POST" enctype="multipart/form-data">

						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="element-class" class="element-class">Excel
									Retake </label> <input type="file" name="file" id="exampleSelect"
									class="form-control">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="element-class" class="element-class">Coefficient
									Exam </label> <input type="number" name="coefficientExam"
									id="exampleSelect" class="form-control">
							</div>
						</div>

						<div class="col-md-12">
							<div class="position-relative form-group">
								<div class="form-check">
									<input type="checkbox" class="form-check-input"
										id="consideration" name="consideration" value="1"> <label
										class="form-check-label" for="consideration">Include continuous assessment and lab grades in the calculation</label>
								</div>
							</div>
						</div>
						<button formmethod="GET"
							formaction="/delib/downloadRetake/${deliberation.idDeliberation }"
							class="mt-2 btn btn-primary col-md-12" type="submit">Download
							List Retake</button>
						<button class="mt-2 btn btn-primary col-md-12" type="submit">Run deliberation</button>
					</form>
				</div>
				${error}

			</div>
		</c:if>
		<script>
	var grades = JSON.parse('${gradesJson}');

jQuery(document).ready(function(){
					$("input[name=retake]").click(function(){
							enable_cb($('input[name=retake]'),"tbody[id=grades]");
					});
					fill();
});
			
			
function enable_cb(checkboxobject,select) {
		var ch = "";
		if (checkboxobject.is(':checked')) {
			for(let i = 0;i<grades.length;i++){
				if(grades[i].state == "RETAKE"){
										ch = ch + "<tr>\n";
										ch = ch + '<td style="color: black">' + grades[i].massar_edu + '</td>\n';
										ch = ch + '<td style="color: black">' + grades[i].last_name_fr + '</td>\n';
										ch = ch + '<td style="color: black">' + grades[i].first_name_fr + '</td>\n';
										if(grades[i].isAbsent == true){
											ch = ch + '<td style="color: black">' + "Absent" + '</td>\n';
										}else{
											ch = ch + '<td style="color: black">' + grades[i].grade + '</td>\n';
										}
										ch = ch + '<td style="color: black">' + grades[i].state + '</td>\n';
										ch = ch + '</tr>\n'		
				}
			}
		} else {
			for(let i = 0;i<grades.length;i++){
										ch = ch + "<tr>\n";
										ch = ch + '<td style="color: black">' + grades[i].massar_edu + '</td>\n';
										ch = ch + '<td style="color: black">' + grades[i].last_name_fr + '</td>\n';
										ch = ch + '<td style="color: black">' + grades[i].first_name_fr + '</td>\n';
										if(grades[i].isAbsent == true){
											ch = ch + '<td style="color: black">' + "Absent" + '</td>\n';
										}else{
											ch = ch + '<td style="color: black">' + grades[i].grade + '</td>\n';
										}
										ch = ch + '<td style="color: black">' + grades[i].state + '</td>\n';
										ch = ch + '</tr>\n'		
			}
		}
		$(select).html(ch);
}
function fill(){
	var ch = "";
	for(let i = 0;i<grades.length;i++){
										ch = ch + "<tr>\n";
										ch = ch + '<td style="color: black">' + grades[i].massar_edu + '</td>\n';
										ch = ch + '<td style="color: black">' + grades[i].last_name_fr + '</td>\n';
										ch = ch + '<td style="color: black">' + grades[i].first_name_fr + '</td>\n';
										if(grades[i].isAbsent == true){
											ch = ch + '<td style="color: black">' + "Absent" + '</td>\n';
										}else{
											ch = ch + '<td style="color: black">' + grades[i].grade + '</td>\n';
										}
										ch = ch + '<td style="color: black">' + grades[i].state + '</td>\n';
										ch = ch + '</tr>\n'		
	}
	$("tbody[id=grades]").html(ch);
}
		</script>
	</layout:put>
</layout:extends>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="${baseLayout}">
	<layout:put block="content" type="REPLACE">

		<div class="main-card mb-3 card">
			<div class="card-body">
				<h5 class="card-title">Filter</h5>
				<c:if test="${deliberation.module ne null }">
					<c:url var="link" value="/delib/generatePvModule">
						<c:param name="idDeliberation">${deliberation.idDeliberation}</c:param>
					</c:url>
				</c:if>
				<c:if test="${deliberation.semester ne null}">
					<c:url var="link" value="/delib/generateUltimatePv">
						<c:param name="idDeliberation">${deliberation.idDeliberation}</c:param>
					</c:url>
				</c:if>
				<c:if test="${deliberation.level ne null }">
					<c:url var="link" value="/delib/generatePvLevel">
						<c:param name="idDeliberation">${deliberation.idDeliberation}</c:param>
					</c:url>
				</c:if>

				<div class="col-md-6">
					<div class="position-relative form-group">
						<a class="btn btn-success" href="${link}">Download Pdf</a>
					</div>
				</div>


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
						<c:if test="${deliberation.moduleGrades ne null}">
							<c:forEach var="grade" items="${deliberation.moduleGrades}">
								<tr>
									<td style="color: black">${grade.idComposed.student.massar_edu}</td>
									<td style="color: black">${grade.idComposed.student.last_name_fr}</td>
									<td style="color: black">${grade.idComposed.student.first_name_fr}</td>
									<td style="color: black">${grade.grade}</td>
									<td style="color: black">${grade.state}</td>
								</tr>
							</c:forEach>
						</c:if>
						<c:if test="${deliberation.semesterGrades ne null}">
							<c:forEach var="grade" items="${deliberation.semesterGrades}">
								<tr>
									<td style="color: black">${grade.idComposed.student.massar_edu}</td>
									<td style="color: black">${grade.idComposed.student.last_name_fr}</td>
									<td style="color: black">${grade.idComposed.student.first_name_fr}</td>
									<td style="color: black">${grade.grade}</td>
									<td style="color: black">${grade.state}</td>
								</tr>
							</c:forEach>
						</c:if>
						<c:if test="${deliberation.levelGrades ne null}">
							<c:forEach var="grade" items="${deliberation.levelGrades}">
								<tr>
									<td style="color: black">${grade.idComposed.student.massar_edu}</td>
									<td style="color: black">${grade.idComposed.student.last_name_fr}</td>
									<td style="color: black">${grade.idComposed.student.first_name_fr}</td>
									<td style="color: black">${grade.grade}</td>
									<td style="color: black">${grade.state}</td>
								</tr>
							</c:forEach>
						</c:if>
					</tbody>
				</table>
			</div>
		</div>
		<script>
			var grades = JSON.parse('${gradeJson}');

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
										console.log("Ok");
										ch = ch + "<tr>\n";
										ch = ch + '<td style="color: black">' + grades[i].massar_edu + '</td>\n';
										ch = ch + '<td style="color: black">' + grades[i].last_name_fr + '</td>\n';
										ch = ch + '<td style="color: black">' + grades[i].first_name_fr + '</td>\n';
										ch = ch + '<td style="color: black">' + grades[i].grade + '</td>\n';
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
										ch = ch + '<td style="color: black">' + grades[i].grade + '</td>\n';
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
										ch = ch + '<td style="color: black">' + grades[i].grade + '</td>\n';
										ch = ch + '<td style="color: black">' + grades[i].state + '</td>\n';
										ch = ch + '</tr>\n'		
	}
	$("tbody[id=grades]").html(ch);
}
		</script>
	</layout:put>
</layout:extends>
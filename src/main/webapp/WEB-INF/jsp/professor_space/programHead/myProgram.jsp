<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout-prof.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Program I lead</div>
				<h1>Modules of my program</h1>
				<p>Pick a module to adjust its coefficient and validation grade.</p>
			</div>
		</header>


		<div class="main-card mb-3 card">
			<div class="card-body">
				<div class="col-md-6">
					<div class="position-relative form-group">
						<label for="name" class="">Programs</label> <select name="program"
							id="exampleSelect" class="form-control">
							<c:forEach var="program" items="${programs}">
								<option value="${program.id_program }">${program.program_name }</option>
							</c:forEach>
						</select>
					</div>
				</div>
				<p>Modules</p>
				<div class="table-wrap"><table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Name</th>
							<th>Coefficient</th>
						</tr>
					</thead>
					<tbody id="modules">

					</tbody>
				</table></div>
			</div>
		</div>
		<script>
var modules = JSON.parse('${modulesjson}');

jQuery(document).ready(function(){
	$('select[name=program]').change(function(){
		filter();
	});
	filter();
});
function filter(){
	var program = $('select[name=program]').val();

	var string = "";
	for(let i = 0;i<modules.length;i++){
		if(modules[i].id_program == program){
			string = string + "<tr>\n";
			string = string + '<td><a href="/professor/programHead/listModules/'+ modules[i].id_module + '">' + modules[i].module_label + '</td>';
			string = string + '<td>' +modules[i].coefficient+'</td>';
			string = string + "</tr>\n";
		}
	}
	$('tbody[id=modules]').html(string);
}



		</script>

	</layout:put>
</layout:extends>
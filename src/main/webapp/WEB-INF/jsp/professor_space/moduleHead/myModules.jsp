<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout-prof.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Modules I lead</div>
				<h1>Modules I lead</h1>
				<p>Pick a module to see its elements and adjust their coefficients.</p>
			</div>
		</header>


		<div class="main-card mb-3 card">
			<div class="card-body">
				<div class="col-md-6">
					<div class="position-relative form-group">
						<label for="name" class="">Module</label> <select name="module"
							id="exampleSelect" class="form-control">
							<c:forEach var="module" items="${modules}">
								<option value="${module.id_module }">${module.module_label }</option>
							</c:forEach>
						</select>
					</div>
				</div>
				<p>Elements</p>
				<div class="table-wrap"><table class="mb-0 table table-striped">
					<thead>
						<tr>
							<th>Name</th>
							<th>Coefficient</th>
							<th>Validation</th>
						</tr>
					</thead>
					<tbody id="elements">
						<c:forEach var="element" items="${elements}">
							<tr>
								<td><a href="/professor/moduleHead/element/${element.id_element}">${element.element_label}</a></td>
								<td>${element.coefficient}</td>
								<td>${element.validation}</td>

							</tr>
						</c:forEach>
					</tbody>
				</table></div>
			</div>
		</div>
		<script>
			var elements = JSON.parse('${elementsjson}');
jQuery(document).ready(function(){
	$('select[name=module]').change(function(){
		var list_value = $('select[name=module]').val();
		var fill = "";
		for (var i = 0;i<elements.length;i++) {
			if(elements[i].id_element == list_value){
				fill = fill + '<tr>' + '\n';
				fill = fill + '<a href="/professor/moduleHead/element/' + elements[i].id_element + '">' + elements[i].element_label + '</td> \n';
				fill = fill + '<td>' + elements[i].coefficient + '</td> \n';
				fill = fill + '<td>' + elements[i].validation + '</td> \n';
				fill = fill + '</tr>' + '\n';
			}
		}
		$('tbody[id=elements]').html(fill);
	});
});
		</script>

	</layout:put>
</layout:extends>
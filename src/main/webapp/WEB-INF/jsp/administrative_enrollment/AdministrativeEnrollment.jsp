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
				<div class="eyebrow">Enrollment</div>
				<h1>Administrative enrollment</h1>
				<p>Enroll the student in a program for an academic year and attach their documents.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class=""
					action="/admin/enrollment/AdministrativeEnrollment/${onlineRegistration}"
					method="Post" enctype="multipart/form-data">


					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="Program" class="">Program</label> <select
									name="program" id="exampleSelect" class="form-control" required>
									<c:forEach var="program" items="${programs }">
										<option value="${program.getId_program()}">${program.getProgram_name() }</option>
									</c:forEach>
								</select>
							</div>

						</div>

					</div>

					<div class="form-row">

						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="academic_year" class="">Academic year</label>
								<select id="academic_year" name="academic_year" class="form-control">
									<option value="${year.id_academic_year}" selected>${year}</option>
								</select>
							</div>
						</div>
					</div>
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="academic_year" class="">Photo</label><input
									name="photo" id="file" type="file" class="form-control-file">
							</div>
						</div>
						<div class="col-md-6" id="bac">
							<div class="position-relative form-group">
								<label for="academic_year" class="">Baccalaureate certificate</label><input
									name="bac" id="file" type="file" class="form-control-file">
							</div>
						</div>

						<div class="col-md-6" id="rn">
							<div class="position-relative form-group">
								<label for="academic_year" class="">Grade transcript</label><input name="rn" id="file" type="file"
									class="form-control-file">
							</div>
						</div>
						<div class="col-md-6" id="an">
							<div class="position-relative form-group">
								<label for="academic_year" class="">Birth certificate</label><input name="an" id="file" type="file"
									class="form-control-file">
							</div>
						</div>
						<div class="col-md-6" id="cin">
							<div class="position-relative form-group">
								<label for="academic_year" class="">National ID card</label><input
									name="cin" id="file" type="file" class="form-control-file">
							</div>
						</div>
					</div>
					
					<button class="mt-2 btn btn-primary col-md-12" type="submit">Save</button>
				</form>
			</div>
		</div>

		<script>
	function displayInput(idS){
		
		
		var x=document.getElementById(idS+"");
		if (x.style.display === "none") {
		    x.style.display = "block";
		  } else {
		    x.style.display = "none";
		  }
	}
	
	</script>

	</layout:put>
</layout:extends>
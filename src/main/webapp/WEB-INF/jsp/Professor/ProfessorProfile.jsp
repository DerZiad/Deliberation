<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">


		<div class="row">
			<div class="col-md-3">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Professor: ${professor.professor_firstname } ${professor.professor_name}</h5>
						<a href="/admin/professor/profile/${professor.id_professor }/elements"><button class="mb-2 mr-2 btn btn-warning btn-block">Les éléments du professor</button></a>
					</div>
				</div>
			</div>
			<div class="col-md-9">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Modification</h5>
						<form action="/admin/professor/profile/${professor.id_professor}"
							method="POST">
							<div class="position-relative form-group">
								<label for="last_name" class="">Name: </label><input name="last_name"
									id="last_name" placeholder="Name du professor" type="text"
									class="form-control" value="${professor.professor_name }">
							</div>
							<div class="position-relative form-group">
								<label for="first_name" class="">Prénom: </label><input name="first_name"
									id="first_name" placeholder="Prénom du professor" type="text"
									class="form-control" value="${professor.professor_firstname }">
							</div>
							<div class="position-relative form-group">
								<label for="emai" class="">Email: </label><input name="email"
									id="email" placeholder="Email du professor" type="email"
									class="form-control" value="${professor.email_professor }">
							</div>
							<div class="position-relative form-group">
								<label for="username" class="">Name d'user: </label><input name="username"
									id="username" placeholder="Name d'user" type="text"
									class="form-control" value="${professor.user.username }">
							</div>
							<button class="mt-1 btn btn-primary" type="submit">Modify</button>
							<button class="mt-1 btn btn-danger"
								formaction="/admin/professor/delete/${professor.id_professor}" formmethod="GET">Delete</button>
							<button class="mt-1 btn btn-danger"
								formaction="/admin/professor/profile/${professor.id_professor}/updatepass" formmethod="GET">Rénetialiser le mot de passe</button>

						</form>
					</div>
				</div>
			</div>
		</div>
		<script type="text/javascript">
			function enable_pass_change(){
				document.getElementById("password").disabled = false;
				document.getElementById("div_password_conf").style.display = "block";
			}
		</script>
	</layout:put>
</layout:extends>
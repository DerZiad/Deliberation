<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">People</div>
				<h1>${professor.professor_firstname} ${professor.professor_name}</h1>
				<p>Contact details, account and the elements this professor teaches.</p>
			</div>
		</header>


		<div class="row">
			<div class="col-lg-4">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Related pages</h5>
						<a href="/admin/professor/profile/${professor.id_professor }/elements" class="quick-link"><i class="fa fa-angle-right" aria-hidden="true"></i><span>Professor's elements</span></a>
					</div>
				</div>
			</div>
			<div class="col-lg-8">
				<div class="main-card mb-3 card">
					<div class="card-body">
						<h5 class="card-title">Edit details</h5>
						<form action="/admin/professor/profile/${professor.id_professor}"
							method="POST">
							<div class="position-relative form-group">
								<label for="last_name" class="">Name: </label><input name="last_name"
									id="last_name" placeholder="Last name" type="text"
									class="form-control" value="${professor.professor_name }">
							</div>
							<div class="position-relative form-group">
								<label for="first_name" class="">First name</label><input name="first_name"
									id="first_name" placeholder="First name" type="text"
									class="form-control" value="${professor.professor_firstname }">
							</div>
							<div class="position-relative form-group">
								<label for="emai" class="">Email: </label><input name="email"
									id="email" placeholder="Email" type="email"
									class="form-control" value="${professor.email_professor }">
							</div>
							<div class="position-relative form-group">
								<label for="username" class="">Username</label><input name="username"
									id="username" placeholder="Username" type="text"
									class="form-control" value="${professor.user.username }">
							</div>
							<button class="mt-1 btn btn-primary" type="submit">Save changes</button>
							<button class="mt-1 btn btn-danger"
								formaction="/admin/professor/delete/${professor.id_professor}" formmethod="GET">Delete</button>
							<button class="mt-1 btn btn-danger"
								formaction="/admin/professor/profile/${professor.id_professor}/updatepass" formmethod="GET">Reset password</button>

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
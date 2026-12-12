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
				<h1>Edit administrative enrollment</h1>
				<p>Correct the student's personal details and replace their documents.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">
				<form class=""
					action="/admin/enrollment/ModifyAdministrativeEnrollment/${ia.composite_association_id.program.id_program}/${ia.composite_association_id.student.id_student}"
					method="POST" enctype="multipart/form-data">

					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="last_name_fr" class="">Last name</label><input
									name="last_name_fr" id="last_name_fr" placeholder=""
									type="text" class="form-control"
									value="<c:out value="${ia.composite_association_id.student.first_name_fr }"/>">
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="last_name_ar" class="">Last name (Arabic)</label><input
									name="last_name_ar" id="last_name_ar" placeholder=""
									type="text" class="form-control"
									value="<c:out value="${ia.composite_association_id.student.first_name_ar }" />" />
							</div>
						</div>
					</div>
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="first_name_fr" class="">First name</label><input
									name="first_name_fr" id="first_name_fr" placeholder=""
									type="text" class="form-control"
									value="<c:out value="${ia.composite_association_id.student.last_name_fr }"/>" />
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="first_name_ar" class="">First name (Arabic)</label><input
									name="first_name_ar" id="first_name_ar" placeholder=""
									type="text" class="form-control"
									value="<c:out value="${ia.composite_association_id.student.last_name_ar }"/>" />
							</div>
						</div>
					</div>

					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="massar_edu" class="">Code Massar</label><input
									name="massar_edu" id="massar_edu" placeholder="" type="text"
									class="form-control"
									value="<c:out value="${ia.composite_association_id.student.massar_edu }"/>" />
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="cne" class="">CNE</label><input name="cne" id="cne"
									placeholder="" type="text" class="form-control"
									value="<c:out value="${ia.composite_association_id.student.cne }"/>" />
							</div>
						</div>
					</div>

					<div class="form-row">
						<div class="col-md-3">
							<div class="position-relative form-group">
								<label for="nationality" class="">Nationality</label> <select
									name="nationality" id="exampleSelect" class="form-control">
									<c:forEach var="country" items="${countries}">
										<option value="${country.keyCountry}"
											<c:if test="${country eq ia.composite_association_id.student.nationality}">selected</c:if>><c:out
												value="${country.valueCountry}" /></option>
									</c:forEach>
								</select>
							</div>
						</div>
						<div class="col-md-3">
							<div class="position-relative form-group">
								<label for="city" class="">City</label><input name="city"
									id="city" placeholder="" type="text" class="form-control"
									value="<c:out value="${ia.composite_association_id.student.city }"/>" />
							</div>
						</div>

						<div class="col-md-6">

							<div class="card-body">
								<h5 class="card-title">Gender</h5>
								<div class="position-relative form-group">
									<div>
										<div class="custom-radio custom-control">
											<input type="radio" id="male" value="MALE" name="gender"
												class="custom-control-input" checked><label
												class="custom-control-label" for="male">Male</label>
										</div>
										<div class="custom-radio custom-control">
											<input type="radio" id="female" value="FEMALE" name="gender"
												class="custom-control-input"><label
												class="custom-control-label" for="female">Female</label>
										</div>
									</div>
								</div>
							</div>
						</div>

					</div>

					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="birth_date" class="">Date of birth</label><input
									name="birth_date" id="birth_date" type="date"
									class="form-control"
									value="<c:out value="${ia.composite_association_id.student.birth_date.toString().substring(0,10)}"/>" />
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="birth_place" class="">Place of birth</label><input
									name="birth_place" id="birth_place" placeholder="" type="text"
									class="form-control"
									value="<c:out value="${ia.composite_association_id.student.birth_place}"/>" />
							</div>
						</div>
					</div>
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="province" class="">Province</label><input
									name="province" id="province" placeholder="" type="text"
									value="<c:out value="${ia.composite_association_id.student.province}"/>"
									class="form-control" />
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="bac_year" class="">Baccalaureate year</label><input
									name="bac_year" id="bac_year" placeholder="" type="number"
									value="<c:out value="${ia.composite_association_id.student.bac_year}"/>"
									class="form-control">
							</div>
						</div>
					</div>
					<div class="form-row">
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="bac_type" class="">Baccalaureate type</label><input
									name="bac_type" id="bac_type" placeholder="" type="text"
									value="<c:out value="${ia.composite_association_id.student.bac_type}"/>"
									class="form-control" />
							</div>
						</div>
						<div class="col-md-6">
							<div class="position-relative form-group">
								<label for="mention" class="">Mention</label><input
									name="mention" id="mention" placeholder="" type="text"
									value="<c:out value="${ia.composite_association_id.student.mention}"/>"
									class="form-control" />
							</div>
						</div>
					</div>
					<div class="form-row">
						<div class="col-md-3">
							<div class="position-relative form-group">
								<label for="high_school" class="">High school</label><input
									name="high_school" id="high_school" placeholder="" type="text"
									value="<c:out value="${ia.composite_association_id.student.high_school}"/>"
									class="form-control" />
							</div>
						</div>
						<div class="col-md-3">
							<div class="position-relative form-group">
								<label for="bac_place" class="">Baccalaureate place</label><input
									name="bac_place" id="bac_place" placeholder="" type="text"
									value="<c:out value="${ia.composite_association_id.student.bac_place}"/>"
									class="form-control" />
							</div>
						</div>
						<div class="col-md-3">
							<div class="position-relative form-group">
								<label for="academy" class="">Academy</label><input
									name="academy" id="academy" placeholder="" type="text"
									value="<c:out value="${ia.composite_association_id.student.academy}"/>"
									class="form-control">
							</div>
						</div>
						<div class="col-md-3">
							<div class="position-relative form-group">
								<label for="email" class="">Email</label><input name="email"
									id="email" placeholder="" type="text" class="form-control"
									value="<c:out value="${ia.composite_association_id.student.email}"/>"
									disabled>
							</div>
						</div>
					</div>


					<div class="col-md-6">
						<div class="position-relative form-group">
							<label for="Program" class="">Program</label> <select
								name="program" id="exampleSelect" class="form-control">
								<c:forEach var="program" items="${programs }">
									<option value="${program.id_program}">${program.program_name}</option>
								</c:forEach>
							</select>
						</div>

					</div>

					<div class="form-row">
						<div class="col-md-3">
							<div class="position-relative form-group">
								<label for="date_pre_enrollment" class="">Pre-registration date</label><input name="date_pre_enrollment"
									id="date_pre_enrollment"
									value="${ia.date_pre_enrollment.toString().substring(0,10)}"
									type="date" class="form-control">
							</div>
						</div>
						<div class="col-md-3">
							<div class="position-relative form-group">
								<label for="date_valid_enrollment" class="">Enrollment date</label><input name="date_valid_enrollment"
									id="date_valid_enrollment"
									value="<c:out value="${ia.date_valid_enrollment.toString().substring(0,10)}"/>"
									type="date" class="form-control">
							</div>
						</div>
						<div class="col-md-3">
							<div class="position-relative form-group">
								<label for="academic_year" class="">Academic year</label>
								<select id="academic_year" name="academic_year"
									class="form-control">
									<option value="${ia.academic_year }">${ia.academic_year}
									</option>
								</select>
							</div>
						</div>
					</div>


					<div class="form-row">
						<div class="col-md-6" id="cin">
							<div class="position-relative form-group alert alert-primary">
								<div class="row">
									<div class="col-md-6">
										<img style='display: block; width: 100px; height: 100px;'
											id='base64image'
											src='data:image/jpeg;base64,${ia.encodedPhoto}' />
									</div>
									<div class="col-md-6">
										<div class="col-md-6">
											<label for="photo" class="">Photo</label> <input
												name="photo" id="file" type="file" />
										</div>
									</div>

								</div>

							</div>
						</div>

						<div class="col-md-6" id="cin">
							<div class="position-relative form-group alert alert-primary">
								<div class="row">
									<div class="col-md-6">
										<img style='display: block; width: 100px; height: 100px;'
											id='base64image'
											src='data:image/jpeg;base64,${ia.encodedBac}' />
									</div>
									<div class="col-md-6">
										<div class="col-md-6">
											<label for="file" class="">Baccalaureate certificate</label> <input
												class="form-control-file" name="bac" id="file" type="file" />
										</div>
									</div>

								</div>

							</div>
						</div>

						<div class="col-md-6" id="cin">
							<div class="position-relative form-group alert alert-primary">
								<div class="row">
									<div class="col-md-6">
										<img style='display: block; width: 100px; height: 100px;'
											id='base64image' src='data:image/jpeg;base64,${ia.encodedAn}' />
									</div>
									<div class="col-md-6">
										<div class="col-md-6">
											<label for="photo" class="">Birth certificate</label>
											<input name="an" id="file" type="file" />
										</div>
									</div>

								</div>

							</div>
						</div>


						<div class="col-md-6" id="cin">
							<div class="position-relative form-group alert alert-primary">
								<div class="row">
									<div class="col-md-6">
										<img style='display: block; width: 100px; height: 100px;'
											id='base64image' src='data:image/jpeg;base64,${ia.encodedRv}' />
									</div>
									<div class="col-md-6">
										<div class="col-md-6">
											<label for="file" class="">Grade transcript</label> <input
												name="rn" id="file" type="file" />
										</div>
									</div>

								</div>

							</div>
						</div>


						<div class="col-md-6" id="cin">
							<div class="position-relative form-group alert alert-primary">
								<div class="row">
									<div class="col-md-6">
										<img style='display: block; width: 100px; height: 100px;'
											id='base64image'
											src='data:image/jpeg;base64,${ia.encodedCin}' />
									</div>
									<div class="col-md-6">
										<div class="col-md-6">
											<label for="cin" class="">National ID card</label> <input
												name="cin" id="file" type="file" />
										</div>
									</div>

								</div>

							</div>
						</div>
					</div>



					<button class="mt-2 btn btn-primary col-md-12" type="submit">Save</button>

				</form>

			</div>
		</div>
	</layout:put>
</layout:extends>
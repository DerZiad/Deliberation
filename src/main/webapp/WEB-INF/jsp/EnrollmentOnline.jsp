<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<layout:extends name="layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Enrollment</div>
				<h1>Online registrations</h1>
				<p>Students who registered from the public form. Accept a registration to start the administrative enrollment.</p>
			</div>
		</header>

		<div class="main-card mb-3 card">
			<div class="card-body">				
				<div class="row">
					<div class="col-md-12">
						<label>Show accepted registrations only</label>
						<input type="checkbox" id="filtercheck" name="accept" value="1"/>	
					</div>
				</div>				
				<div class="table-wrap"><table class="mb-0 table table-striped table-compact" id="myTable">
					<thead>
						<tr>
							<th class="th-sm">CNE</th>
							<th class="th-sm">Name</th>
							<th class="th-sm">First name</th>
							<th class="th-sm">Gender</th>
							<th class="th-sm">Nationality</th>
							<th class="th-sm">Date of birth</th>
							<th class="th-sm">Bac type</th>
							<th class="th-sm">Mention</th>
							<th class="th-sm">Institution</th>
							<th class="th-sm">Status</th>
							<th class="th-sm">Enroll</th>
							<th class="th-sm">Action</th>
						</tr>
					</thead>
					<tbody id="enrollments">

					</tbody>
				</table></div>
			</div>
		</div>
		<script>
var enrollmentsJson = JSON.parse('${enrollments}');
jQuery(document).ready(function(){

$('input[id=filtercheck]').click(function(){
	filter();
});
filter();
});

function filter(){

	var string = "";
	let enrollmentAccepted = 1;
	
	if (!$('input[id=filtercheck]').is(':checked')) {
		enrollmentAccepted = 0;
	}
	console.log(enrollmentAccepted);
	
	for (var i = 0; i < enrollmentsJson.length; i++) {
		string = string + "<tr>\n";
		if(enrollmentAccepted == 1){
			if(enrollmentsJson[i].acceptedByAdmin == 1){
				string = string + '<td>' + enrollmentsJson[i].cne + '</td>';
				string = string + '<td>' + enrollmentsJson[i].last_name_fr + '</td>';
				string = string + '<td>' + enrollmentsJson[i].first_name_fr + '</td>';
				string = string + '<td>' + enrollmentsJson[i].gender+ '</a></td>';
				string = string + '<td>' + enrollmentsJson[i].nationality + '</td>';
				string = string + '<td>' + enrollmentsJson[i].birth_date + '</td>';
				string = string + '<td>' + enrollmentsJson[i].bac_type + '</td>';
				string = string + '<td>' + enrollmentsJson[i].mention + '</td>';
				string = string + '<td>' + enrollmentsJson[i].institution + '</td>';
				string = string + '<td>Accepted</td>';
				string = string + '<td><a href="/admin/enrollment/AdministrativeEnrollment/' + enrollmentsJson[i].id_online_registration + '"><i class="fa fa-plus-square" aria-hidden="true" title="edit"></i></a></td>';
			}
		}else{
				string = string + '<td>' + enrollmentsJson[i].cne + '</td>';
				string = string + '<td>' + enrollmentsJson[i].last_name_fr + '</td>';
				string = string + '<td>' + enrollmentsJson[i].first_name_fr + '</td>';
				string = string + '<td>' + enrollmentsJson[i].gender+ '</a></td>';
				string = string + '<td>' + enrollmentsJson[i].nationality + '</td>';
				string = string + '<td>' + enrollmentsJson[i].birth_date + '</td>';
				string = string + '<td>' + enrollmentsJson[i].bac_type + '</td>';
				string = string + '<td>' + enrollmentsJson[i].mention + '</td>';
				string = string + '<td>' + enrollmentsJson[i].institution + '</td>';
				
				string = string + '<td>';
				if(enrollmentsJson[i].acceptedByAdmin == 1){
					string = string + 'Accepted</td>';
				}else{
					string = string + 'Not accepted</td>'
				}
				string = string + '<td><a href="/admin/enrollment/AdministrativeEnrollment/' + enrollmentsJson[i].id_online_registration + '"><i class="fa fa-plus-square" aria-hidden="true" title="edit"></i></a></td>';
				if(enrollmentsJson[i].acceptedByAdmin == 0){
					string = string + '<td><a href="/admin/onlineRegistration/accept/' + enrollmentsJson[i].id_online_registration + '"><i class="fa fa-check"></i></a></td>';
					string = string + '<td><a href="/admin/onlineRegistration/delete/' + enrollmentsJson[i].id_online_registration + '"><i class="fa fa-times"></i></a></td>';
		
				}
		}
		string = string + "</tr>\n";
	}
	string = string + "</tr>\n";
	$('tbody[id=enrollments]').html(string);
}
		</script>

	</layout:put>
</layout:extends>
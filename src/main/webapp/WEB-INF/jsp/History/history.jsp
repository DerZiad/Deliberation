<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://kwonnam.pe.kr/jsp/template-inheritance"
	prefix="layout"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<layout:extends name="../layout.jsp">
	<layout:put block="content" type="REPLACE">
		<header class="page-header">
			<div>
				<div class="eyebrow">Overview</div>
				<h1>Activity log</h1>
				<p>Every change made by administrators, newest first.</p>
			</div>
		</header>
		<div class="main-card mb-3 card">
			<div class="card-body">
					<div class="col-md-6">
						<div class="position-relative form-group">
							<a class="btn btn-success" href="/admin/history/clear">Clear</a>
						</div>
					</div>
				<div class="table-wrap"><table class="mb-0 table table-hover" id="myTable">
					<thead>
						<tr>
							<th class="th-sm">History</th>
							<th class="th-sm">Date</th>
							<th class="th-sm">Action</th>

						</tr>
					</thead>
					<tbody>
						<c:forEach var="hist" items="${histories}">
							<tr>
								<td><a> ${hist.history}</a></td>
								<td><a> ${hist.date} </a></td>
								<td><a class="btn btn-sm btn-outline-danger"
									href="/admin/history/delete/${hist.id_history }">Delete</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table></div>
			</div>
		</div>
	</layout:put>
</layout:extends>
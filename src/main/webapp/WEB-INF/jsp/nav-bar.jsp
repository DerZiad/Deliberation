<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div class="app-sidebar sidebar-shadow" scrolling="yes">
	<div class="app-header__logo">
		<div class="logo-src"></div>
		<div class="header__pane ml-auto">
			<div>
				<button type="button"
					class="hamburger close-sidebar-btn hamburger--elastic"
					data-class="closed-sidebar">
					<span class="hamburger-box"> <span class="hamburger-inner"></span>
					</span>
				</button>
			</div>
		</div>
	</div>
	<div class="app-header__mobile-menu">
		<div>
			<button type="button"
				class="hamburger hamburger--elastic mobile-toggle-nav">
				<span class="hamburger-box"> <span class="hamburger-inner"></span>
				</span>
			</button>
		</div>
	</div>
	<div class="app-header__menu">
		<span>
			<button type="button"
				class="btn-icon btn-icon-only btn btn-primary btn-sm mobile-toggle-header-nav">
				<span class="btn-icon-wrapper"> <i
					class="fa fa-ellipsis-v fa-w-6"></i>
				</span>
			</button>
		</span>
	</div>
	<div class="scrollbar-sidebar">
		<div class="app-sidebar__inner">
			<ul class="vertical-nav-menu">
				<li class="app-sidebar__heading">Accueil</li>
				<li><a href="/" class="${dashboard}"> <i
						class="metismenu-icon pe-7s-rocket"></i> Tableau de bords
				</a></li>

				<li><a href="#" aria-expanded="false"> <i
						class="metismenu-icon pe-7s-id"></i> Institutions <i
						class="metismenu-state-icon pe-7s-angle-down caret-left"></i>
				</a>
					<ul class="mm-collapse" style="height: 7.04px;">
						<li><a href="/admin/institution/create"
							class="${InstitutionCreate}"> <i
								class="metismenu-icon pe-7s-add-user"></i>Add un
								institution
						</a></li>
						<li><a href="/admin/institution/list"
							class="${listInstitution}"> <i
								class="metismenu-icon pe-7s-menu"></i>List des institutions
						</a></li>
					</ul></li>
				<li><a href="#" aria-expanded="false"> <i
						class="metismenu-icon pe-7s-id"></i> Filières <i
						class="metismenu-state-icon pe-7s-angle-down caret-left"></i>
				</a>
					<ul class="mm-collapse" style="height: 7.04px;">
						<li><a href="/admin/program/create" class="${ProgramCreate}">
								<i class="metismenu-icon pe-7s-add-user"></i>Add une filière
						</a></li>
						<li><a href="/admin/program/list" class="${listProgram}">
								<i class="metismenu-icon pe-7s-menu"></i>List des filières
						</a></li>
					</ul></li>
				<li><a href="#" aria-expanded="false"> <i
						class="metismenu-icon pe-7s-id"></i> Professors <i
						class="metismenu-state-icon pe-7s-angle-down caret-left"></i>
				</a>
					<ul class="mm-collapse" style="height: 7.04px;">
						<li><a href="/admin/professor/create"
							class="${ProfessorCreate}"> <i
								class="metismenu-icon pe-7s-add-user"></i>Add un Professor
						</a></li>
						<li><a href="/admin/professor/list"
							class="${listProfessor}"> <i
								class="metismenu-icon pe-7s-menu"></i>List des Professors
						</a></li>
					</ul></li>
				<li><a href="#" aria-expanded="false"> <i
						class="metismenu-icon pe-7s-id"></i> Modules <i
						class="metismenu-state-icon pe-7s-angle-down caret-left"></i>
				</a>
					<ul class="mm-collapse" style="height: 7.04px;">
						<li><a href="/admin/module/create" class="${ModuleCreate}">
								<i class="metismenu-icon pe-7s-add-user"></i>Créer un Module
						</a></li>
						<li><a href="/admin/module/list" class="${listModule}">
								<i class="metismenu-icon pe-7s-menu"></i>List des Modules
						</a></li>
					</ul></li>
				<li><a href="/admin/student/list" class="${listStudent}"> <i
						class="metismenu-icon pe-7s-study"></i> List des étudiants
				</a></li>

				<li><a href="#" aria-expanded="false"> <i
						class="metismenu-icon pe-7s-id"></i> Enrollment Administrative <i
						class="metismenu-state-icon pe-7s-angle-down caret-left"></i>
				</a>
					<ul class="mm-collapse" style="height: 7.04px;">

						<li><a href="/admin/onlineRegistration/list"
							class="${AdministrativeEnrollment}"> <i
								class="metismenu-icon pe-7s-add-user"></i>Add I.
								Administrative
						</a></li>
						<li><a
							href="/admin/enrollment/ListAdministrativeEnrollment"
							class="${listAdministrative}"> <i
								class="metismenu-icon pe-7s-menu"></i> Lists I. Administrative
						</a></li>
						<li><a href="/admin/enrollment/uploadEnrollment"
							class="${EnrollmentAdministrativen}"> <i
								class="metismenu-icon pe-7s-add-user"></i>Upload
								I.Administrative
						</a></li>
					</ul></li>


				<li><a href="#" aria-expanded="false"> <i
						class="metismenu-icon pe-7s-id"></i>Deliberation<i
						class="metismenu-state-icon pe-7s-angle-down caret-left"></i>
				</a>
					<ul class="mm-collapse" style="height: 7.04px;">
						<li><a href="/delib/deliberationelement"
							class="${importdelib}"> <i
								class="metismenu-icon pe-7s-graph3"></i> Deliberation d'element
						</a></li>
						<li><a href="/delib/deliberationmodule"
							class="${importdelib}"> <i
								class="metismenu-icon pe-7s-graph3"></i> Deliberation de module
						</a></li>
						<li><a href="/delib/deliberationSemester"
							class="${importdelib}"> <i
								class="metismenu-icon pe-7s-graph3"></i> Deliberation de
								semester
						</a></li>
						<li><a href="/delib/deliberationLevel" class="${importdelib}">
								<i class="metismenu-icon pe-7s-graph3"></i> Deliberation de
								level
						</a></li>

						<li><a href="/gradeManagement" class="${importdelib}"> <i
								class="metismenu-icon pe-7s-graph3"></i> Modification des grades
						</a></li>
						<li><a href="/delib/listDelib" class="${importdelib}">
								<i class="metismenu-icon pe-7s-graph3"></i> Lists des
								deliberations
						</a></li>
						<li><a href="/gradeManagement/addnote" class="${importdelib}">
								<i class="metismenu-icon pe-7s-graph3"></i> List Student By Module
						</a></li>
						<li><a href="/gradeManagement/add" class="${importdelib}">
								<i class="metismenu-icon pe-7s-graph3"></i> Add Module
						</a></li>

					</ul></li>
				<li><a href="/admin/history" class=""> <i
						class="metismenu-icon pe-7s-graph3"></i> History
				</a></li>
				<li><a href="/logout" class=""> <i
						class="metismenu-icon pe-7s-graph3"></i> Se déconnecter
				</a></li>
			</ul>
		</div>
	</div>
</div>
 <%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div class="app-sidebar sidebar-shadow">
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
			<button type="button">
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
				<li><a href="/resp/myProgram" class="${MaProgram}"> <i
						class="metismenu-icon pe-7s-rocket"></i> Ma Program
				</a></li>
				<li><a href="/resp/myModules" class="${MyModules}"> <i
						class="metismenu-icon pe-7s-rocket"></i> My Modules
				</a></li>
				<li><a href="/resp/myStudents" class="${MyStudents}"> <i
						class="metismenu-icon pe-7s-rocket"></i> My Students
				</a></li>
				<li><a href="#" aria-expanded="false"> <i
						class="metismenu-icon pe-7s-id"></i> Grade Element de module <i
						class="metismenu-state-icon pe-7s-angle-down caret-left"></i>
				</a>
					<ul class="mm-collapse" style="height: 7.04px;">
						<li><a href="/grade/choix"
					class="${choixElement}"> <i
						class="metismenu-icon pe-7s-graph3"></i> Add une Grade
				</a></li>
						<li><a href="/grade/choixList"
					class="${choixElementList}"> <i
						class="metismenu-icon pe-7s-graph3"></i> List des Grade
				</a></li>
					</ul></li>
				
				<li><a href="#" aria-expanded="false"> <i
						class="metismenu-icon pe-7s-id"></i>Deliberation<i
						class="metismenu-state-icon pe-7s-angle-down caret-left"></i>
				</a>
					<ul class="mm-collapse" style="height: 7.04px;">
				<li><a href="/delib/choixList"
					class="${importdelib}"> <i
						class="metismenu-icon pe-7s-graph3"></i> Result Deliberation module
				</a></li>	
				<li><a href="/delib/choixListSemester"
					class="${importdelib}"> <i
						class="metismenu-icon pe-7s-graph3"></i> Result Deliberation semester
				</a></li>
				<li><a href="/delib/choixListLevel"
					class="${importdelib}"> <i
						class="metismenu-icon pe-7s-graph3"></i> Result Deliberation anuelle
				</a></li>
						
					</ul></li>
					
				<li><a href="/logout"
					class=""> <i
						class="metismenu-icon pe-7s-graph3"></i> Se déconnecter
				</a></li>
			</ul>
		</div>
	</div>
</div>
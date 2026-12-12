package com.ziad.controllers;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.exceptions.AnonymousException;
import com.ziad.models.Student;
import com.ziad.models.AdministrativeEnrollment;
import com.ziad.models.SemesterGrade;
import com.ziad.models.Professor;
import com.ziad.models.User;
import com.ziad.repositories.StudentRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.AdministrativeEnrollmentRepository;
import com.ziad.repositories.SemesterGradesRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.repositories.UserRepository;

@Controller
public class HomeController {
	private final static String PAGE_PROFESSOR = "professor_space/index-prof";
	private final static String PAGE_ADMINISTRATOR = "index-admin";

	private final static String ATTRIBUTE_SESSION = "user";

	private final static String ACTIVE = "mm-active";

	private final static String ATTRIBUTE_PROGRAMS = "programs";
	private final static String ATTRIBUTE_STUDENTS = "students";
	private final static String ATTRIBUTE_PROFESSORS = "professors";
	
	private final static String ATTRIBUTE_DICTS = "dic";
	
	private final static String ATTRIBUTE_SEMESTER_GRADES = "semestersGrades";

	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private ProgramRepository programRepository;
	@Autowired
	private ProfessorRepository ProfessorRepository;
	@Autowired
	private SemesterGradesRepository semesterGradeRepository;

	@Autowired
	private AdministrativeEnrollmentRepository administrativeEnrollmentRepository;

	/**
	 * Dashboards only read a few lists, so this controller talks to the
	 * repositories directly instead of going through a service.
	 **/

	@Autowired
	private UserRepository userRepository;

	@GetMapping("/admin")
	public ModelAndView getAdministratorHomePage(HttpServletRequest req) throws AnonymousException {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication instanceof AnonymousAuthenticationToken)
			throw new AnonymousException("Access denied");
		ModelAndView model = new ModelAndView(PAGE_ADMINISTRATOR);
		saveSession(req);
		model.addObject("dashboard", ACTIVE);
		model.addObject(ATTRIBUTE_PROGRAMS, programRepository.findAll());
		model.addObject(ATTRIBUTE_STUDENTS, studentRepository.findAll());

		List<Professor> lists = ProfessorRepository.findAll();

		model.addObject(ATTRIBUTE_PROFESSORS, lists);

		List<SemesterGrade> grades = semesterGradeRepository.findAll();
		grades.sort(Collections.reverseOrder());
		model.addObject(ATTRIBUTE_SEMESTER_GRADES, grades);
		model.addObject(ATTRIBUTE_DICTS,loadImages());

		return model;
	}

	@GetMapping("/professor")
	public ModelAndView getProfessorHomePage(HttpServletRequest req) throws AnonymousException {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication instanceof AnonymousAuthenticationToken)
			throw new AnonymousException("Access denied");

		String username = authentication.getName();
		User user = userRepository.getUserByUsername(username);
		saveSession(req);

		ModelAndView model = new ModelAndView(PAGE_PROFESSOR);
		model.addObject("dashboard", ACTIVE);
		model.addObject("user", user);
		return model;
	}
	
	@GetMapping("/student")
	public ModelAndView getStudentHomePage(HttpServletRequest req) throws AnonymousException {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication instanceof AnonymousAuthenticationToken)
			throw new AnonymousException("Access denied");
		saveSession(req);

		ModelAndView model = new ModelAndView("redirect:/student/view");
		return model;
	}

	public void saveSession(HttpServletRequest req) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String currentUserName = authentication.getName();
		User user = userRepository.getUserByUsername(currentUserName);
		req.getSession().setAttribute(ATTRIBUTE_SESSION, user);
	}

	private HashMap<Student, AdministrativeEnrollment> loadImages() {
		HashMap<Student, AdministrativeEnrollment> dicts = new HashMap<Student, AdministrativeEnrollment>();
		List<AdministrativeEnrollment> enrollments = administrativeEnrollmentRepository.findAll();
		for (AdministrativeEnrollment administrativeEnrollment : enrollments) {
			dicts.put(administrativeEnrollment.getStudent(), administrativeEnrollment);
		}
		return dicts;
	}
}

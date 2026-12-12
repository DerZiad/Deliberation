package com.ziad.controllers;

import java.io.IOException;
import java.util.List;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.lowagie.text.DocumentException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.services.interfaces.StudentSpaceInterface;

@Controller
@RequestMapping("/student")
public class StudentSpaceController {

	private final static String PAGE_STUDENT = "studentSpace/studentPage";

	private final static String REDIRECT_ENROLLMENT_CERTIFICATE = "redirect:/enrollmentCertificate";
	private final static String REDIRECT_VIEW_CERTIFICATE = "redirect:/view";

	private final static String PAGE_ENROLLMENT_CERTIFICATE = "studentSpace/certificate";

	private final static String ATTRIBUTE_SEMESTERS = "semesters";
	private final static String ATTRIBUTE_MODULE_GRADES = "grades";
	private final static String ATTRIBUTE_SEMESTER_GRADE = "gradeSemester";

	@Autowired
	private StudentSpaceInterface studentBusiness;

	@GetMapping("/view")
	public ModelAndView getPageStudent() throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_STUDENT);
		model.addObject(ATTRIBUTE_SEMESTERS, studentBusiness.listSemesters());
		return model;
	}

	@GetMapping("/view/download")
	public ModelAndView getPageStudent(@RequestParam("id_semester") Long id_semester,
			@RequestParam(value = "idAcademicYear", required = false) Long idAcademicYear, HttpServletResponse response)
			throws EntityNotFoundException, DataNotFoundExceptions, DocumentException, IOException {
		studentBusiness.generateTranscript(id_semester, idAcademicYear, response);
		ModelAndView model = new ModelAndView(REDIRECT_VIEW_CERTIFICATE);
		return model;
	}

	@PostMapping("/view")
	public ModelAndView filterSemester(@RequestParam("id_semester") Long id_semester,
			@RequestParam(value = "idAcademicYear", required = false) Long idAcademicYear)
			throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_STUDENT);
		model.addObject(ATTRIBUTE_SEMESTERS, studentBusiness.listSemesters());
		List<Object> requirements = studentBusiness.getGrades(id_semester, idAcademicYear);
		model.addObject(ATTRIBUTE_MODULE_GRADES, requirements.get(1));
		model.addObject(ATTRIBUTE_SEMESTER_GRADE, requirements.get(0));
		model.addObject("selectedSemester", id_semester);
		model.addObject("url", "/student/view/download?id_semester=" + id_semester);
		return model;
	}

	@GetMapping("/enrollmentCertificate")
	public ModelAndView getCertificatePage() throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_ENROLLMENT_CERTIFICATE);
		model.addObject(ATTRIBUTE_SEMESTERS, studentBusiness.getEnrollmentPage());
		return model;
	}

	@GetMapping("/enrollmentCertificate/download")
	public ModelAndView getCertificatePage(@RequestParam("id_semester") Long idSemester, HttpServletResponse response)
			throws DataNotFoundExceptions, EntityNotFoundException, DocumentException, IOException {
		ModelAndView model = new ModelAndView(REDIRECT_ENROLLMENT_CERTIFICATE);
		studentBusiness.generateEnrollmentCertificate(idSemester, response);
		return model;
	}
}

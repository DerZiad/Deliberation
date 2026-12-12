package com.ziad.controllers;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.enums.EnrollmentType;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.AcademicYear;
import com.ziad.models.Program;
import com.ziad.models.AdministrativeEnrollment;
import com.ziad.models.PedagogicalEnrollment;
import com.ziad.services.interfaces.PedagogicalEnrollmentInterface;

@Controller
@RequestMapping("/admin/pedagogicalEnrollment")
public class PedagogicalEnrollmentController {

	@Autowired
	private PedagogicalEnrollmentInterface pedagogical_enrollment_business;

	private final static String ATTRIBUTE_LIST_PROGRAMS = "programs";
	private final static String ATTRIBUTE_LIST_SEMESTERS_JSON = "semestersJson";
	private final static String ATTRIBUTE_LIST_MODULES_JSON = "modulesjson";
	private final static String ATTRIBUTE_LIST_YEAR_ACADEMIC = "academic_years";
	private final static String ATTRIBUTE_LIST_PEDAGOGICAL_ENROLLMENTS = "enrollment";

	private final static String PAGE_PEDAGOGICAL_ENROLLMENT = "pedagogical_enrollment/PedagogicalEnrollmentIndividual";
	private final static String PAGE_LIST_PEDAGOGICAL_ENROLLMENT = "pedagogical_enrollment/ListPedagogicalEnrollment";

	private final static String ATTRIBUTE_ADMINISTRATIVE_ENROLLMENT = "administrative_enrollment";
	private final static String ATTRIBUTE_LIST_SEMESTERS = "semesters";
	private final static String ATTRIBUTE_LIST_MODULES = "modules";
	private final static String ATTRIBUTE_LIST_ELEMENTS = "elements";

	private final static String ATTRIBUTE_PEDAGOGICAL_ENROLLMENTS = "enrollments";
	private final static String ATTRIBUTE_TYPES_ENROLLMENTS = "types";

	@GetMapping("/listEnrollments/{id_student}")
	public ModelAndView listPedagogicalEnrollmentByStudent(@PathVariable("id_student") Long id_student)
			throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_LIST_PEDAGOGICAL_ENROLLMENT);
		EnrollmentType types[] = EnrollmentType.values();
		model.addObject(ATTRIBUTE_TYPES_ENROLLMENTS, types);
		model.addObject(ATTRIBUTE_PEDAGOGICAL_ENROLLMENTS,
				pedagogical_enrollment_business.prepareEnrollmentListpage(id_student));
		return model;
	}

	@GetMapping("/listEnrollments")
	public ModelAndView listPedagogicalEnrollment() throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView("pedagogical_enrollment/ListPedagogicalEnrollments");
		ArrayList<Object> list = pedagogical_enrollment_business.listEnrollmentsPedagogical();
		model.addObject(ATTRIBUTE_LIST_YEAR_ACADEMIC, (List<AcademicYear>) list.get(0));
		model.addObject(ATTRIBUTE_LIST_PROGRAMS, (List<Program>) list.get(1));
		model.addObject(ATTRIBUTE_LIST_SEMESTERS_JSON, (String) list.get(2));
		model.addObject(ATTRIBUTE_LIST_MODULES_JSON, (String) list.get(3));
		List<PedagogicalEnrollment> l = (List<PedagogicalEnrollment>) list.get(4);
		model.addObject(ATTRIBUTE_LIST_PEDAGOGICAL_ENROLLMENTS, l);
		return model;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("/create/{id_enrollment_program}/{id_enrollment_student}")
	public ModelAndView PagePedagogicalEnrollmentIndividual(
			@PathVariable("id_enrollment_program") Long id_enrollment_program,
			@PathVariable("id_enrollment_student") Long id_enrollment_student) throws EntityNotFoundException {
		ModelAndView model = new ModelAndView(PAGE_PEDAGOGICAL_ENROLLMENT);
		ArrayList<Object> requirements = pedagogical_enrollment_business
				.preparePedagogicalEnrollmentPage(id_enrollment_program, id_enrollment_student);
		model.addObject("PedagogicalEnrollment", "mm-active");
		model.addObject(ATTRIBUTE_ADMINISTRATIVE_ENROLLMENT, (AdministrativeEnrollment) requirements.get(0));
		model.addObject(ATTRIBUTE_LIST_SEMESTERS, (String) requirements.get(1));
		model.addObject(ATTRIBUTE_LIST_MODULES, (String) requirements.get(2));
		model.addObject(ATTRIBUTE_LIST_ELEMENTS, (String) requirements.get(3));
		model.addObject("types", (List<String>) requirements.get(4));
		model.addObject("years", requirements.get(5));
		return model;
	}

	@PostMapping("/create/{id_enrollment_program}/{id_enrollment_student}")
	public ModelAndView savePedagogicalEnrollment(@PathVariable("id_enrollment_program") Long id_program,
			@PathVariable("id_enrollment_student") Long id_student, @RequestParam("year") Long idAcademicYear,
			HttpServletRequest request) throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView();
		pedagogical_enrollment_business.saveInformation(id_student, idAcademicYear, request);
		return model;
	}

}

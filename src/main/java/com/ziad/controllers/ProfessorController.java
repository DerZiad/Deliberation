package com.ziad.controllers;

import java.io.IOException;
import java.util.List;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.enums.GradeType;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.AcademicYear;
import com.ziad.models.Element;
import com.ziad.models.PedagogicalEnrollment;
import com.ziad.services.interfaces.ProfessorInterface;

@Controller
@RequestMapping("/professor")
public class ProfessorController {
	@Autowired
	private ProfessorInterface professor_business;

	private final static String PAGE_ELEMENTS = "professor_space/myModulesProf";
	private final static String PAGE_MY_STUDENTS = "professor_space/myStudents";
	
	private final static String ACTIVE ="mm-active";
	private final static String ATTRIBUTE_NAVBAR_MY_ELEMENTS = "myElements";
	
	private final static String ATTRIBUTES_PEDAGOGICAL_ENROLLMENTS = "enrollments";
	private final static String ATTRIBUTES_ELEMENTS = "elements";
	private final static String ATTRIBUTES_ACADEMIC_YEAR = "year";
	private final static String ATTRIBUTE_ELEMENT = "element";
	private final static String ATTRIBUTE_TYPE_RETAKE = "retake";
	private final static String ATTRIBUTE_TYPE_REGULAR = "regular";

	
	@GetMapping("/listElements")
	public ModelAndView listElements() throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_ELEMENTS);
		model.addObject(ATTRIBUTE_NAVBAR_MY_ELEMENTS,ACTIVE);
		List<Element> elements = professor_business.listElements();
		System.out.println(elements.size());
		model.addObject(ATTRIBUTES_ELEMENTS, elements);
		return model;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("/listElements/{id_element}")
	public ModelAndView listStudents(@PathVariable("id_element") Long id_element)
			throws DataNotFoundExceptions, EntityNotFoundException {
		ModelAndView model = new ModelAndView(PAGE_MY_STUDENTS);
		model.addObject(ATTRIBUTE_NAVBAR_MY_ELEMENTS,ACTIVE);
		List<Object> requirements = professor_business.listStudents(id_element);
		model.addObject(ATTRIBUTES_PEDAGOGICAL_ENROLLMENTS, (List<PedagogicalEnrollment>) requirements.get(0));
		model.addObject(ATTRIBUTES_ACADEMIC_YEAR, requirements.get(1));
		model.addObject(ATTRIBUTE_ELEMENT,(Element)requirements.get(2));
		model.addObject(ATTRIBUTE_TYPE_REGULAR,GradeType.EXAM_REGULAR);
		model.addObject(ATTRIBUTE_TYPE_RETAKE,GradeType.EXAM_RETAKE);
		return model;
	}

	@PostMapping("/listElements/{id_element}")
	public void makeListtoDownload(@PathVariable("id_element") Long id_element,
			@RequestParam("year") Long id_year,@RequestParam("type")String type,HttpServletResponse response) throws EntityNotFoundException,IOException {
		response.setContentType("application/octet-stream");
		String header_key = "Content-Disposition";
		String header_value = "attachment; filename=Students.xlsx";
		response.setHeader(header_key, header_value);
		professor_business.generateExcel(id_element, id_year, response,type);
		
	}
	
}

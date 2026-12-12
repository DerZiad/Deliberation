package com.ziad.controllers;

import java.util.HashMap;
import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Element;
import com.ziad.models.Program;
import com.ziad.models.Professor;
import com.ziad.services.interfaces.ProfessorManagementInterface;

@Controller
@RequestMapping("/admin")
public class ProfessorManagementController {
	@Autowired
	private ProfessorManagementInterface professor_business;

	/**
	 * Chemin au Html
	 **/
	private final static String PAGE_PROFESSOR_CREATE = "Professor/ProfessorCreate";
	private final static String PAGE_PROFESSOR_LIST = "Professor/ListProfessor";
	private final static String PAGE_PROFESSOR_PROFILE = "Professor/ProfessorProfile";
	
	/**
	 * Redirect
	 **/
	private final static String REDIRECT_PROFESSOR_LIST_LINK = "redirect:/admin/professor/list";
	private final static String REDIRECT_PROFESSOR_PROFILE_LINK = "redirect:/admin/professor/profile/";

	/**
	 * mm active attribute
	 **/
	private final static String ACTIVE = "mm-active";

	private final static String ATTRIBUTE_PROFESSOR_CREATE_PAGE = "ProfessorCreate";

	// ***** Attributes de list Professor
	private final static String ATTRIBUTE_PROFESSOR_LIST_PAGE = "listProfessor";
	private final static String ATTRIBUTE_PROFESSOR_LISTS = "professors";

	// ***** Attributes de profile de Professor
	private final static String ATTRIBUTE_PROFESSOR_PROFILE_PAGE = "professor";
	
	
	/**
	 * 
	 * Les élements du professors
	 * 
	 * */
	private final static String PAGE_ADD_ELEMENTS = "Professor/AddElements";
	private final static String PAGE_ELEMENTS_LIST = "Professor/ListElements";
	
	private final static String REDIRECT_ELEMENTS_LIST = "/professor/profile/%l/elements";
	
	private final static String ATTRIBUTE_ELEMENTS_PROFESSOR = "elements";
	private final static String ATTRIBUTE_PROGRAMS_PROFESSOR = "programs";
	
	@GetMapping("/professor/create")
	public ModelAndView professorCreatePage() {
		ModelAndView model = new ModelAndView(PAGE_PROFESSOR_CREATE);
		model.addObject(ATTRIBUTE_PROFESSOR_CREATE_PAGE, ACTIVE);
		return model;
	}

	@PostMapping("/professor/create")
	public ModelAndView professorCreate(@RequestParam("first_name") String first_name,
			@RequestParam("last_name") String last_name, @RequestParam("email") String email) {
		professor_business.createProfessor(first_name, last_name, email);
		return new ModelAndView(REDIRECT_PROFESSOR_LIST_LINK);
	}

	@GetMapping("/professor/list")
	public ModelAndView listProfessor() throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_PROFESSOR_LIST);
		List<Professor> professors = professor_business.listProfessors();
		model.addObject(ATTRIBUTE_PROFESSOR_LISTS, professors);
		model.addObject(ATTRIBUTE_PROFESSOR_LIST_PAGE, "mm-active");
		return model;
	}

	@GetMapping("/professor/profile/{id}")
	public ModelAndView professorProfile(@PathVariable("id") Long id) throws EntityNotFoundException {
		ModelAndView model = new ModelAndView(PAGE_PROFESSOR_PROFILE);
		model.addObject(ATTRIBUTE_PROFESSOR_PROFILE_PAGE, professor_business.getProfessor(id));
		return model;
	}

	@PostMapping("/professor/profile/{id}")
	public ModelAndView modifyProfessor(@PathVariable("id") Long id, @RequestParam("last_name") String last_name,
			@RequestParam("first_name") String first_name, @RequestParam("email") String email) throws EntityNotFoundException {
		professor_business.modifyProfessor(id, last_name, first_name, email);
		return new ModelAndView(REDIRECT_PROFESSOR_PROFILE_LINK + id);
	}

	@GetMapping("/professor/delete/{id}")
	public ModelAndView deleteProfessor(@PathVariable("id") Long id) throws EntityNotFoundException {
		professor_business.deleteProfessor(id);
		return new ModelAndView(REDIRECT_PROFESSOR_LIST_LINK);
	}

	@GetMapping("/professor/profile/{id}/updatepass")
	public ModelAndView resetPassword(@PathVariable("id") Long id) throws EntityNotFoundException {
		ModelAndView model = new ModelAndView(REDIRECT_PROFESSOR_PROFILE_LINK + id);
		professor_business.resetPassword(id);
		return model;
	}

	/**
	 * 
	 * ADD and Delete professors element
	 * 
	 **/
	
	@GetMapping("/professor/profile/{id_professor}/elements")
	public ModelAndView listElements(@PathVariable("id_professor") Long id_professor) throws EntityNotFoundException,DataNotFoundExceptions{
		ModelAndView model = new ModelAndView(PAGE_ELEMENTS_LIST);
		model.addObject(ATTRIBUTE_ELEMENTS_PROFESSOR,professor_business.listElementsByProfessor(id_professor));
		return model;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping("/professor/profile/{id_professor}/elements/add")
	public ModelAndView addElementsProfessor(@PathVariable("id_professor") Long id_professor) throws DataNotFoundExceptions{
		ModelAndView model = new ModelAndView(PAGE_ADD_ELEMENTS);
		HashMap<String, Object> components = professor_business.listProgramsElements();
		model.addObject(ATTRIBUTE_ELEMENTS_PROFESSOR,((List<Element>)components.get(ProfessorManagementInterface.ATTRIBUTE_ELEMENTS)));
		model.addObject(ATTRIBUTE_PROGRAMS_PROFESSOR,((List<Element>)components.get(ProfessorManagementInterface.ATTRIBUTE_PROGRAMS)));
		return model;
	}
	@SuppressWarnings("unchecked")
	@PostMapping("/professor/profile/{id_professor}/elements/add")
	public ModelAndView filterElementsProfessor(@PathVariable("id_program")Long id_program) throws DataNotFoundExceptions{
		ModelAndView model = new ModelAndView(PAGE_ADD_ELEMENTS);
		HashMap<String, Object> components = professor_business.filterElement(id_program);
		model.addObject(ATTRIBUTE_ELEMENTS_PROFESSOR,((List<Element>)components.get(ProfessorManagementInterface.ATTRIBUTE_ELEMENTS)));
		model.addObject(ATTRIBUTE_PROGRAMS_PROFESSOR,((List<Program>)components.get(ProfessorManagementInterface.ATTRIBUTE_PROGRAMS)));
		return model;
	}

	@GetMapping("/professor/profile/{id_professor}/elements/delete/{id_element}")
	public ModelAndView deleteElementByProfessor(@PathVariable("id_professor") Long id_professor,@PathVariable("id_element") Long id_element) throws EntityNotFoundException{
		professor_business.deleteElement(id_professor,id_element);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_ELEMENTS_LIST, id_professor));
		return model;
	}

	@GetMapping("/professor/profile/{id_professor}/elements/addelement/{id_elements}")
	public ModelAndView patchElementByProfessor(@PathVariable("id_professor") Long id_professor) {
		return null;
	}

}

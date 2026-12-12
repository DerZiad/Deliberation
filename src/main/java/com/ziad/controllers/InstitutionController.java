package com.ziad.controllers;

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
import com.ziad.models.Institution;
import com.ziad.models.Program;
import com.ziad.models.Professor;
import com.ziad.services.interfaces.InstitutionInterface;

@Controller
@RequestMapping("/admin")
public class InstitutionController {
	@Autowired
	private InstitutionInterface institution_business;

	@GetMapping("/institution/create")
	public ModelAndView createInstitutionPage() {
		ModelAndView model = new ModelAndView("/Institution/InstitutionCreate");
		model.addObject("InstitutionCreate", "mm-active");
		return model;
	}

	@PostMapping("/institution/create")
	public ModelAndView createInstitution(@RequestParam("name") String name) {
		institution_business.createInstitution(name);
		return new ModelAndView("redirect:/admin/institution/list");
	}

	@GetMapping("/institution/list")
	public ModelAndView listInstitution() throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView("/Institution/ListInstitution");
		List<Institution> institutions = institution_business.getInstitutions();
		model.addObject("institutions", institutions);
		model.addObject("listInstitution", "mm-active");
		return model;

	}

	@GetMapping("/institution/profile/{id}")
	public ModelAndView institutionProfile(@PathVariable("id") Long id) throws EntityNotFoundException {
		ModelAndView model = new ModelAndView("/Institution/InstitutionProfile");
		Institution institution = institution_business.getInstitutionById(id);
		model.addObject("institution", institution);
		return model;
	}

	@PostMapping("/institution/modify/{id}")
	public ModelAndView institutionModify(@PathVariable("id") Long id, @RequestParam("name") String name)
			throws EntityNotFoundException {
		institution_business.modifyInstitutionById(id, name);
		return new ModelAndView("redirect:/admin/institution/profile/" + id);
	}

	@PostMapping("/institution/delete/{id}")
	public ModelAndView institutionDelete(@PathVariable("id") Long id) throws EntityNotFoundException {
		institution_business.deleteInstitution(id);
		return new ModelAndView("redirect:/admin/institution/list");
	}

	@GetMapping("/institution/profile/{id}/program/list")
	public ModelAndView institutionProgramList(@PathVariable("id") Long id)
			throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView("/Institution/InstitutionProfilesProgramList");
		List<Program> programs = institution_business.getProgramsListByInstitution(id);
		model.addObject("programs", programs);
		model.addObject("institution", institution_business.getInstitutionById(id));

		return model;
	}

	@GetMapping("/institution/profile/{id}/professor/list")
	public ModelAndView institutionProfessorList(@PathVariable("id") Long id)
			throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView("/Institution/InstitutionProfilesProfessorList");
		List<Professor> lists_de_professors = institution_business.getProfessorsListByInstitution(id);
		model.addObject("professors", lists_de_professors);
		model.addObject("institution", institution_business.getInstitutionById(id));

		return model;
	}

}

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
import com.ziad.services.interfaces.ProgramInterface;

@Controller
@RequestMapping("/admin")
public class ProgramController {

	@Autowired
	private ProgramInterface program_business;
	
	
	
	@GetMapping("/program/create")
	public ModelAndView programCreatePage() throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView("Program/ProgramCreate");
		List<Institution> institutions = program_business.getInstitution();
		model.addObject("professors",program_business.listProgramHead());
		model.addObject("institutions", institutions);
		model.addObject("ProgramCreate", "mm-active");
		return model;
	}

	@PostMapping("/program/create")
	public ModelAndView getProgramCreate(@RequestParam("name") String program_name,
			@RequestParam("institution") Long institution_id,
			@RequestParam(name="professor",required = false) Long id_professor,
			@RequestParam("semester_number") Integer semester_number) throws EntityNotFoundException {
		program_business.createProgram(institution_id, program_name,id_professor,semester_number);
		return new ModelAndView("redirect:/admin/program/list");
	}

	@GetMapping("/program/list")
	public ModelAndView getProgramList() throws DataNotFoundExceptions {
		List<Program> programs = program_business.getProgramList();
		ModelAndView model = new ModelAndView("Program/ListProgram");
		model.addObject("listProgram", "mm-active");
		model.addObject("programs", programs);
		return model;
	}

	@GetMapping("/program/profile/{id}")
	public ModelAndView getProgramProfile(@PathVariable("id") Long id) throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView("Program/ProgramProfile");
		Program program = program_business.getProgramProfile(model, id);
		model.addObject("professors",program_business.listProgramHead());
		model.addObject("levels",program.getLevels());
		return model;
	}


	@PostMapping("/program/profile/{id}")
	public ModelAndView modifyProgram(@PathVariable("id") Long id, @RequestParam("name") String name,
			@RequestParam("institution_id") Long institution_id,
			@RequestParam("semester_number") Integer semester_number) throws EntityNotFoundException {
		program_business.modifyProgramProfile(id, name, institution_id, semester_number);
		return new ModelAndView("redirect:/admin/program/profile/" + id);
	}

	@PostMapping("/program/delete/{id}")
	public ModelAndView deleteProgram(@PathVariable("id") Long id) throws EntityNotFoundException {
		program_business.deleteProgram(id);
		return new ModelAndView("redirect:/admin/program/list");
	}
}

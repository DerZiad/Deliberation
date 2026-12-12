package com.ziad.controllers;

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
import com.ziad.services.interfaces.ModuleInterface;

@Controller
@RequestMapping("/admin/module")
public class ModuleController {
	
	@Autowired
	private ModuleInterface business;

	@GetMapping("/create")
	public ModelAndView moduleCreatePage() {
		ModelAndView model = new ModelAndView("Module/ModuleCreate");
		business.makeFirstPage(model);
		return model;
	}

	@PostMapping("/create")
	public ModelAndView moduleCreate(@RequestParam(name = "semester_id",required = false) Long semester_id,
			@RequestParam(name = "professor_id",required = false) Long professor_id, @RequestParam("name") String name,@RequestParam(name = "checktheelement",required = false) Integer composed_single_element) throws EntityNotFoundException{
		business.createModule(semester_id, professor_id, name,composed_single_element);
		return new ModelAndView("redirect:/admin/module/list");
	}

	@GetMapping("/list")
	public ModelAndView listModule() throws DataNotFoundExceptions{
		ModelAndView model = new ModelAndView("Module/ListModule");
		business.listModules(model);
		return model;
	}

	@GetMapping("/profile/{id}")
	public ModelAndView moduleProfile(@PathVariable("id") Long id) throws EntityNotFoundException{
		ModelAndView model = new ModelAndView("Module/ModuleProfile");
		business.getProfileModuleById(model, id);
		return model;
	}

	@PostMapping("/profile/{id}")
	public ModelAndView modifyModule(@PathVariable("id") Long id, @RequestParam("name") String name,
			@RequestParam("semester_id") Long semester_id, @RequestParam(name="professor_id",required = false) Long professor_id) throws EntityNotFoundException{
		business.modifyModule(id, name, semester_id, professor_id);
		return new ModelAndView("redirect:/admin/module/profile/" + id);
	}

	@GetMapping("/delete/{id}")
	public ModelAndView deleteModule(@PathVariable("id") Long id) throws EntityNotFoundException{
		business.deleteModule(id);
		return new ModelAndView("redirect:/admin/module/list");
	}

}

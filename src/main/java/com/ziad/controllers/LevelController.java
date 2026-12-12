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
import com.ziad.models.Program;
import com.ziad.services.interfaces.LevelInterface;

@Controller
@RequestMapping("/admin//program/profile/{id_program}/levels")
public class LevelController {

	private final static String PAGE_PROFILE_LEVEL = "level/LevelProfile";
	private final static String PAGE_LIST_LEVEL= "level/levels";
	private final static String PAGE_CREATE_LEVEL = "level/LevelCreate";
	
	private final static String REDIRECT_PROFILE_LEVEL ="redirect:/admin/program/profile/%d/levels/modify/%d";
	private final static String REDIRECT_LIST_LEVEL = "redirect:/admin/program/profile/%d/levels";


	private final static String ATTRIBUTE_LEVEL = "level";
	private final static String ATTRIBUTE_PROGRAM = "program";

	@Autowired
	private LevelInterface levelBusiness;

	@GetMapping("/modify/{id_level}")
	public ModelAndView getModificationLevel(@PathVariable("id_level")Long idLevel) throws EntityNotFoundException{
		ModelAndView model = new ModelAndView(PAGE_PROFILE_LEVEL);
		model.addObject(ATTRIBUTE_LEVEL,levelBusiness.getLevel(idLevel));
		return model;	
	}

	@PostMapping("/modify/{id_level}")
	public ModelAndView modifyLevel(@PathVariable("id_program")Long id_program,@RequestParam("level_label")String level_name,@RequestParam("validation") Double validation,@PathVariable("id_level")Long id_level) throws EntityNotFoundException{
		levelBusiness.modifyLevel(id_level, level_name, validation);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_PROFILE_LEVEL,id_program,id_level));
		return model;
	}
	
	@GetMapping("")
	public ModelAndView listLevels(@PathVariable("id_program") Long id_program)throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_LIST_LEVEL);
		System.out.println("I m hona");
		Program program = levelBusiness.listLevels(id_program);
		model.addObject("levels",program.getLevels());
		model.addObject(ATTRIBUTE_PROGRAM,program);
		return model;
	}
	@GetMapping("/graduate/{id_level}")
	public ModelAndView graduateLevel(@PathVariable("id_level")Long id_level,@RequestParam("graduating")Integer graduating) throws EntityNotFoundException{
		Program program = levelBusiness.graduateLevels(id_level,graduating);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_LIST_LEVEL, program.getId_program()));
		return model;
	}
	
	@GetMapping("/delete/{id_level}")
	public ModelAndView deleteLevel(@PathVariable("id_program")Long id_program,@PathVariable("id_level")Long id_level) throws EntityNotFoundException{
		levelBusiness.deleteLevel(id_level);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_LIST_LEVEL,id_program));
		return model;
	}
	
	@GetMapping("/create")
	public ModelAndView getCreatePage(@PathVariable("id_program")Long id_program) throws EntityNotFoundException{
		Program program = levelBusiness.getPageCreateLevel(id_program);
		ModelAndView model = new ModelAndView(PAGE_CREATE_LEVEL);
		model.addObject(ATTRIBUTE_PROGRAM,program);
		return model;
	}
	
	@PostMapping("/create")
	public ModelAndView createLevel(@PathVariable("id_program")Long id_program,@RequestParam("level_label")String level_label,@RequestParam("validation")Double validation,@RequestParam(name = "graduation",required = false)Integer graduation) throws EntityNotFoundException{
		levelBusiness.createLevel(id_program, level_label, validation,graduation);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_LIST_LEVEL,id_program));
		return model;
	}
	
}

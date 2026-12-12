package com.ziad.controllers;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Program;
import com.ziad.services.interfaces.EditProgramInterface;

@Controller
public class EditProgramController {

	private final static String ACTIVE = "mm-active";
	
	private final static String ATTRIBUTE_NAVBAR_PROGRAM = "myPrograms";
	
	private final static String PAGE_MODULE_LIST ="professor_space/programHead/myProgram";
	private final static String PAGE_MODULE_PROFILE = "professor_space/programHead/ModuleProfile";
	
	private final static String REDIRECT_MODULE_PROFILE = "redirect:/professor/programHead/listModules/%d";
	
	private final static String ATTRIBUTE_MODULE = "module";
	private final static String ATTRIBUTE_PROGRAMS_JSON = "programs";
	private final static String ATTRIBUTE_MODULES_JSON = "modulesjson";
	
	@Autowired
	private EditProgramInterface editProgramBusiness;
	
	@SuppressWarnings("unchecked")
	@GetMapping("/professor/programHead/listModules")
	public ModelAndView getModuleByProgram() throws DataNotFoundExceptions{
		ModelAndView model = new ModelAndView(PAGE_MODULE_LIST);
		ArrayList<Object> lists = editProgramBusiness.loadListModuleByProgram();
		model.addObject(ATTRIBUTE_NAVBAR_PROGRAM,ACTIVE);
		model.addObject(ATTRIBUTE_PROGRAMS_JSON,(List<Program>)lists.get(0));
		model.addObject(ATTRIBUTE_MODULES_JSON,(String)lists.get(1));
		return model;
	}
	
	@GetMapping("/professor/programHead/listModules/{idModule}")
	public ModelAndView getModuleProfile(@PathVariable("idModule")Long idModule) throws EntityNotFoundException{
		ModelAndView model = new ModelAndView(PAGE_MODULE_PROFILE);
		model.addObject(ATTRIBUTE_NAVBAR_PROGRAM,ACTIVE);
		model.addObject(ATTRIBUTE_MODULE,editProgramBusiness.getModuleById(idModule));
		return model;
	}
	
	@PostMapping("/professor/programHead/listModules/{idModule}")
	public ModelAndView saveInformationModule(@PathVariable("idModule")Long idModule,@RequestParam("coefficient")Double coefficient) throws EntityNotFoundException {
		ModelAndView model = new ModelAndView(String.format(REDIRECT_MODULE_PROFILE, idModule));
		model.addObject(ATTRIBUTE_NAVBAR_PROGRAM,ACTIVE);
		editProgramBusiness.updateModule(idModule, coefficient);
		return model;
	}
	
}

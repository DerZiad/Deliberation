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
import com.ziad.models.Element;
import com.ziad.models.CourseModule;
import com.ziad.services.interfaces.EditModuleInterface;

@Controller
@RequestMapping("/professor/moduleHead")
public class EditModuleController {

	private final static String PAGE_PROFILE_ELEMENT = "professor_space/moduleHead/ElementProfile";
	private final static String PAGE_LIST_MODULES = "professor_space/moduleHead/myModules";

	private final static String ATTRIBUTE_ELEMENT = "element";
	private final static String ATTRIBUTE_ELEMENTS = "elements";
	private final static String ATTRIBUTE_MODULES = "modules";
	private final static String ATTRIBUTE_ELEMENTS_JSON = "elementsjson";
	
	private final static String ACTIVE = "mm-active";
	private final static String ATTRIBUTE_NAVBAR_MY_MODULES = "myModules";
	
	
	@Autowired
	private EditModuleInterface editBusiness;

	@SuppressWarnings("unchecked")
	@GetMapping("/listModules")
	public ModelAndView listModules() throws DataNotFoundExceptions{
		ModelAndView model = new ModelAndView(PAGE_LIST_MODULES);
		List<Object> requirements = editBusiness.getModulesElementsProfessor();
		model.addObject(ATTRIBUTE_MODULES,(List<CourseModule>)requirements.get(0));
		model.addObject(ATTRIBUTE_ELEMENTS,(List<Element>)requirements.get(1));
		model.addObject(ATTRIBUTE_ELEMENTS_JSON,(String)requirements.get(2));
		model.addObject(ATTRIBUTE_NAVBAR_MY_MODULES,ACTIVE);
		return model;
	}

	@GetMapping("/element/{idElement}")
	public ModelAndView getElementProfile(@PathVariable("idElement") Long idElement) throws EntityNotFoundException {
		ModelAndView model = new ModelAndView(PAGE_PROFILE_ELEMENT);
		model.addObject(ATTRIBUTE_ELEMENT, editBusiness.getElement(idElement));
		model.addObject(ATTRIBUTE_NAVBAR_MY_MODULES,ACTIVE);
		return model;
	}

	@PostMapping("/element/{idElement}")
	public ModelAndView editElement(@PathVariable("idElement") Long idElement,
			@RequestParam("validation") Double validation, @RequestParam("coefficient") Double coefficient)
			throws EntityNotFoundException {
		ModelAndView model = new ModelAndView(PAGE_PROFILE_ELEMENT);
		editBusiness.saveInformations(idElement, validation, coefficient);
		model.addObject(ATTRIBUTE_ELEMENT, editBusiness.getElement(idElement));
		model.addObject(ATTRIBUTE_NAVBAR_MY_MODULES,ACTIVE);
		return model;
	}
}

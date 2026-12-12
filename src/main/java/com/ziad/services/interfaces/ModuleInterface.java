package com.ziad.services.interfaces;

import javax.persistence.EntityNotFoundException;

import org.springframework.web.servlet.ModelAndView;

import com.ziad.exceptions.DataNotFoundExceptions;

public interface ModuleInterface {

	public void makeFirstPage(ModelAndView model);

	public void createModule(Long semester_id, Long professor_id, String name,Integer composed_single_element)
			throws EntityNotFoundException;

	public void listModules(ModelAndView model) throws DataNotFoundExceptions;

	public void getProfileModuleById(ModelAndView model, Long id) throws EntityNotFoundException;

	public void modifyModule(Long id, String name, Long semester_id, Long professor_id) throws EntityNotFoundException;

	public void deleteModule(Long id) throws EntityNotFoundException;

}

package com.ziad.services.interfaces;

import java.util.ArrayList;

import javax.persistence.EntityNotFoundException;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.CourseModule;

public interface EditProgramInterface {

	public ArrayList<Object> loadListModuleByProgram() throws DataNotFoundExceptions;
	
	public CourseModule getModuleById(Long idModule) throws EntityNotFoundException;
	
	public void updateModule(Long idModule,Double coefficient) throws EntityNotFoundException;
}

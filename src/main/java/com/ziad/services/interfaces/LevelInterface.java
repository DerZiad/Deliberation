package com.ziad.services.interfaces;

import javax.persistence.EntityNotFoundException;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Level;
import com.ziad.models.Program;

public interface LevelInterface {

	
	public Level getLevel(Long idLevel) throws EntityNotFoundException;
	
	public Program getPageCreateLevel(Long idProgram) throws EntityNotFoundException;
	
	public void modifyLevel(Long idLevel,String levelName,Double validation) throws EntityNotFoundException;
	
	public void deleteLevel(Long id_level) throws EntityNotFoundException;
	
	public Program listLevels(Long id_program) throws DataNotFoundExceptions;
	
	public Program graduateLevels(Long id_level,Integer action) throws EntityNotFoundException;
	
	public void createLevel(Long id_program,String level_label,Double validation,Integer graduation)throws EntityNotFoundException;
}

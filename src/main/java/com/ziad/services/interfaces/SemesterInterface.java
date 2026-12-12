package com.ziad.services.interfaces;

import java.util.List;

import javax.persistence.EntityNotFoundException;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Semester;

public interface SemesterInterface {

	
	public List<Object> getPageCreateSemester(Long idProgram) throws DataNotFoundExceptions;
	
	public Semester getPageEditSemester(Long idSemester)throws EntityNotFoundException;
	
	public void removeSemester(Long idSemester) throws EntityNotFoundException;
	
	
	public void modifySemester(Long idSemester,String semester_Label,Double validation,Long idLevel)throws EntityNotFoundException;
	
	public void createSemester(Long idLevel,String semester_Label,Double validation)throws EntityNotFoundException;

}

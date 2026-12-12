package com.ziad.services.interfaces;

import java.util.List;

import javax.persistence.EntityNotFoundException;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Institution;
import com.ziad.models.Program;
import com.ziad.models.Professor;

public interface InstitutionInterface {
	
	public void createInstitution(String name);
	
	public Institution getInstitutionById(Long id) throws EntityNotFoundException;
	
	public void modifyInstitutionById(Long id,String name) throws EntityNotFoundException;
	
	public List<Institution> getInstitutions() throws DataNotFoundExceptions;
	
	public void deleteInstitution(Long id) throws EntityNotFoundException;
	
	public List<Program> getProgramsListByInstitution(Long id) throws EntityNotFoundException, DataNotFoundExceptions;
	
	public List<Professor> getProfessorsListByInstitution(Long id) throws EntityNotFoundException, DataNotFoundExceptions;
	
}

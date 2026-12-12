package com.ziad.services.interfaces;

import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.web.servlet.ModelAndView;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Institution;
import com.ziad.models.Program;
import com.ziad.models.Professor;

public interface ProgramInterface {
	
	public List<Professor> listProgramHead() throws DataNotFoundExceptions;
	public List<Institution> getInstitution() throws DataNotFoundExceptions;

	public void createProgram(Long id_institution, String program_name, Long id_professor,Integer semester_number)
			throws EntityNotFoundException;

	public List<Program> getProgramList() throws DataNotFoundExceptions;

	public Program getProgramProfile(ModelAndView model,Long id) throws EntityNotFoundException,DataNotFoundExceptions;

	public void modifyProgramProfile(Long id_program, String name, Long institution_id, Integer semester_number) throws EntityNotFoundException;
	
	public void deleteProgram(Long id) throws EntityNotFoundException;
	

	
}

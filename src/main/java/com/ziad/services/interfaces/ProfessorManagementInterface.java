package com.ziad.services.interfaces;

import java.util.HashMap;
import java.util.List;

import javax.persistence.EntityNotFoundException;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Element;
import com.ziad.models.Professor;

public interface ProfessorManagementInterface {
	
	public void createProfessor(String first_name, String last_name, String email);
	
	public List<Professor> listProfessors() throws DataNotFoundExceptions;
	
	public Professor getProfessor(Long id) throws EntityNotFoundException;
	public void modifyProfessor(Long id_professor,String last_name,String first_name,String email) throws EntityNotFoundException;
	public void deleteProfessor(Long id) throws EntityNotFoundException;

	public void resetPassword(Long id) throws EntityNotFoundException;
	
	/**
	 * 
	 * Elements by professor operations
	 * 
	 * */
	public static final String ATTRIBUTE_ELEMENTS = "elements";
	public static final String ATTRIBUTE_PROGRAMS = "programs";
	
	public List<Element> listElementsByProfessor(Long id) throws EntityNotFoundException,DataNotFoundExceptions;
	
	public HashMap<String,Object> listProgramsElements() throws DataNotFoundExceptions;
	public HashMap<String,Object> filterElement(Long id_program);
	
	public void deleteElement(Long id_professor,Long id_element) throws EntityNotFoundException;
	
	public void addElement(Long id_professor,Long id_element) throws EntityNotFoundException;
}

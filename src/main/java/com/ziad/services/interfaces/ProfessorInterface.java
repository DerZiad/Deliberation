package com.ziad.services.interfaces;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Element;

public interface ProfessorInterface {

	/*
	 * Listage
	 **/

	public List<Element> listElements() throws DataNotFoundExceptions;

	public ArrayList<Object> listStudents(Long id_element) throws DataNotFoundExceptions, EntityNotFoundException;

	/**
	 * Excel generater
	 **/

	public void generateExcel(Long id_element, Long id_year, HttpServletResponse response,String gradeType)
			throws EntityNotFoundException, IOException;
	
}

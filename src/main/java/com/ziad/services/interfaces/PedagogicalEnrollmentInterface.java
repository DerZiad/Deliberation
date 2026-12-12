package com.ziad.services.interfaces;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletRequest;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.PedagogicalEnrollment;

public interface PedagogicalEnrollmentInterface {
	/*
	 * Create a pedagogical enrollment
	 * **/
	public ArrayList<Object> preparePedagogicalEnrollmentPage(Long id_enrollment_program,Long id_enrollment_student) throws EntityNotFoundException;
	public void saveInformation(Long id_student,Long idAcademicYear, HttpServletRequest request)
			throws DataNotFoundExceptions, EntityNotFoundException;
	
	public ArrayList<Object> listEnrollmentsPedagogical() throws DataNotFoundExceptions;
	
	/**
	 * List pedagogical enrollments
	 * */
	public List<PedagogicalEnrollment> prepareEnrollmentListpage(Long id_student) throws EntityNotFoundException,DataNotFoundExceptions;


	/**
	 * Delete Pedagogical enrollment
	 * */
	
}

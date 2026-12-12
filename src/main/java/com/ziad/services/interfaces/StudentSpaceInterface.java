package com.ziad.services.interfaces;

import java.io.IOException;
import java.util.List;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;

import com.lowagie.text.DocumentException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Semester;

public interface StudentSpaceInterface {

	public List<Semester> listSemesters() throws DataNotFoundExceptions;

	public List<Object> getGrades(Long idSemester, Long idAcademicYear) throws EntityNotFoundException;

	public List<Semester> getEnrollmentPage() throws DataNotFoundExceptions;

	public void generateEnrollmentCertificate(Long idSemester, HttpServletResponse response)
			throws EntityNotFoundException, DocumentException, IOException;

	public void generateTranscript(Long idSemester,Long idAcademicYear, HttpServletResponse response)
			throws DocumentException, IOException;
}

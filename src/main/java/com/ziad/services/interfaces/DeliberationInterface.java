package com.ziad.services.interfaces;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.multipart.MultipartFile;

import com.lowagie.text.DocumentException;
import com.ziad.exceptions.CSVReaderOException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.exceptions.DeliberationElementNotAllowed;
import com.ziad.exceptions.DeliberationLevelNotAllowed;
import com.ziad.exceptions.DeliberationModuleNotAllowed;
import com.ziad.exceptions.DeliberationSemesterNotAllowed;
import com.ziad.exceptions.InvalidCredentials;
import com.ziad.models.Deliberation;

public interface DeliberationInterface {
	
	/**
	 * 
	 * Déliberations Méthodes
	 * 
	 * **/
	public Deliberation deliberateModule(Long idModule,Long idYear) throws DeliberationModuleNotAllowed, DeliberationElementNotAllowed;
	
	public Deliberation deliberateElementRetake(Long idDeliberation,MultipartFile file,Double coefficientExamRetake, Integer consideration)
			throws InvalidCredentials, CSVReaderOException, IOException;
	public Deliberation deliberateLevel(Long idLevel, Long idYear) throws DeliberationLevelNotAllowed;
	
	
	
	
	public ArrayList<Object> getRequirementPageDeliberationByModule(HttpServletRequest req)
			throws DataNotFoundExceptions, EntityNotFoundException;

	public ArrayList<Object> getRequirementPageDeliberationBySemester(HttpServletRequest req)
			throws DataNotFoundExceptions, EntityNotFoundException;

	public ArrayList<Object> getRequirementPageDeliberationByLevel(HttpServletRequest req)
			throws DataNotFoundExceptions, EntityNotFoundException;

	public Deliberation fetchDeliberation(Long idDelib) throws EntityNotFoundException;

	public void generateExcel(HttpServletResponse response, Long idDeliberation, Integer retake)
			throws EntityNotFoundException, DocumentException, IOException;

	public List<Deliberation> listDeliberation(HttpServletRequest req) throws DataNotFoundExceptions;

	public void generateUltimatePv(Long idDeliberation, HttpServletResponse response)
			throws EntityNotFoundException, DocumentException, IOException;

	public void generateExcelLevel(HttpServletResponse response, Long idDeliberation)
			throws EntityNotFoundException, DocumentException, IOException;

	public void saveExtendsLayout(HttpServletRequest req);

	public void generateExcel(Long id_element, Long id_year, HttpServletResponse response)
			throws EntityNotFoundException, IOException;
	
	public void generateExcelRetake(Long idDeliberation, HttpServletResponse response)
			throws EntityNotFoundException, IOException;

	public ArrayList<Object> getRequirementPageDeliberationByElement(HttpServletRequest req)
			throws DataNotFoundExceptions, EntityNotFoundException;

	
	
	public String getStudents(Long idElement,Long idAcademicYear);
	
	public Deliberation deliberateSemester(Long idSemester,Long idAcademicYear) throws DeliberationSemesterNotAllowed;
	
	public Deliberation deliberateElementRegular(Long idAcademicYear, Long id_element,MultipartFile file,Double coefficientControl,Double coefficientTp,Double coefficientExam)
			throws EntityNotFoundException, InvalidCredentials, DataNotFoundExceptions, IOException, CSVReaderOException;
	
	public Deliberation generatePvDeliberationElement(Long idDeliberation,HttpServletResponse response)
			throws EntityNotFoundException, DataNotFoundExceptions, MalformedURLException, IOException, DocumentException;

}

package com.ziad.services.interfaces;

import java.io.IOException;
import java.util.ArrayList;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.multipart.MultipartFile;

import com.ziad.exceptions.CSVReaderOException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.GradeNorm;

public interface EditGradeInterface {

	public GradeNorm getElementGrade(Long idStudent, Long idElement, String type) throws EntityNotFoundException;

	public GradeNorm editGrade(Long idStudent, Long idElement, Double grade, String type) throws EntityNotFoundException;

	public ArrayList<Object> grabRequirements() throws DataNotFoundExceptions;

	public ArrayList<Object> grabRequirementsByFilter(Long idAcademicYear, Long idLevel, Long idModule, Long idElement,
			Long idSemester,String action) throws EntityNotFoundException, DataNotFoundExceptions;

	public void downloadExcel(HttpServletResponse resp, Long idElement, Long idAcademicYear)
			throws DataNotFoundExceptions, IOException;
	
	public void readExcel(MultipartFile file, String type,Double coefficient)
			throws DataNotFoundExceptions, EntityNotFoundException, IOException, CSVReaderOException;
}

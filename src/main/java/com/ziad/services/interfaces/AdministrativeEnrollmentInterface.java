package com.ziad.services.interfaces;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

import javax.mail.MessagingException;
import javax.persistence.EntityNotFoundException;

import org.springframework.web.multipart.MultipartFile;

import com.ziad.enums.Gender;
import com.ziad.exceptions.CSVReaderOException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.exceptions.FormatReaderException;
import com.ziad.models.AdministrativeEnrollment;

public interface AdministrativeEnrollmentInterface {

	public void createAdministrativeEnrollment(Long id_academic_year, Long id_online_registration, Long id_program,
			MultipartFile photo, MultipartFile bac, MultipartFile transcript, MultipartFile birth_certificate,
			MultipartFile cin) throws EntityNotFoundException, IOException,MessagingException;

	public ArrayList<Object> prepareEnrollmentDatas() throws DataNotFoundExceptions;

	public void deleteAdministrativeEnrollment(Long id_student, Long id_program) throws EntityNotFoundException;

	public ArrayList<Object> listAdministrativeEnrollments() throws DataNotFoundExceptions;

	public void modifyAdministrativeEnrollment(String last_name_fr, String last_name_ar, String first_name_fr,
			String first_name_ar, String massar_edu, String cne, String nationality, Gender gender, String birth_date,
			String birth_place, String city, String province, Integer bac_year, String bac_type, String mention,
			String high_school, String bac_place, String academy, String date_pre_enrollment,
			String date_valid_enrollment, Long id_student, Long id_program, MultipartFile photo, MultipartFile bac,
			MultipartFile transcript_grade, MultipartFile birth_certificate_document, MultipartFile cin, Long id_academic_year)
			throws IOException;

	public ArrayList<Object> getAdministrativeEnrollment(Long id_program, Long id_student)
			throws EntityNotFoundException, UnsupportedEncodingException;

	public List<AdministrativeEnrollment> listAdministrativeEnrollmentByFilter(Long idProgram, Long idAcademicYear,
			Long idSemester, Long idModule) throws DataNotFoundExceptions, EntityNotFoundException;

	public List<String> uploadAdministrativeEnrollment(MultipartFile file)
			throws CSVReaderOException, IOException, FormatReaderException;
}

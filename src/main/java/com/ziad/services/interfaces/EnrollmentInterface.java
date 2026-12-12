package com.ziad.services.interfaces;

import java.util.List;

import javax.mail.MessagingException;
import javax.persistence.EntityNotFoundException;

import com.ziad.enums.Gender;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Institution;

public interface EnrollmentInterface {

	public void createStudent(String last_name_fr, String last_name_ar, String first_name_fr, String first_name_ar,
			String massar_edu, String cne, String nationality, Gender gender, String birth_date, String birth_place,
			String city, String province, Integer bac_year, String bac_type, String mention, String high_school,
			String bac_place, String academy,String email,Long id_institution) throws EntityNotFoundException,MessagingException;

	
	public void confirmOnlineRegistration(Long id_online_registration) throws EntityNotFoundException;

	public List<Institution> listInstitutions() throws DataNotFoundExceptions;
}

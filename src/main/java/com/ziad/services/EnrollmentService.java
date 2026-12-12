package com.ziad.services;

import java.util.Date;
import java.util.List;

import javax.mail.MessagingException;
import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.ziad.enums.Gender;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Country;
import com.ziad.models.Institution;
import com.ziad.models.History;
import com.ziad.models.OnlineRegistration;
import com.ziad.repositories.CountryRepository;
import com.ziad.repositories.InstitutionRepository;
import com.ziad.repositories.HistoryRepository;
import com.ziad.repositories.OnlineRegistrationRepository;
import com.ziad.services.interfaces.EnrollmentInterface;
import com.ziad.utilities.SendEmailService;
import com.ziad.utilities.beans.ContinueMessage;

@Service
@Primary
public class EnrollmentService implements EnrollmentInterface {
	@Autowired
	private SendEmailService mailer;

	@Autowired
	private OnlineRegistrationRepository online_registration_repository;

	@Autowired
	private HistoryRepository history_repository;

	@Autowired
	private InstitutionRepository institution_repository;

	@Autowired
	private CountryRepository countryRepository;

	@Override
	public void createStudent(String last_name_fr, String last_name_ar, String first_name_fr, String first_name_ar,
			String massar_edu, String cne, String nationality, Gender gender, String birth_date, String birth_place,
			String city, String province, Integer bac_year, String bac_type, String mention, String high_school,
			String bac_place, String academy, String email, Long id_institution)
			throws EntityNotFoundException, MessagingException {
		OnlineRegistration online_registration = new OnlineRegistration();
		Institution institution = institution_repository.getOne(id_institution);
		online_registration.setLast_name_fr(last_name_fr);
		online_registration.setLast_name_ar(last_name_ar);
		online_registration.setFirst_name_fr(first_name_fr);
		online_registration.setFirst_name_ar(first_name_ar);
		online_registration.setMassar_edu(massar_edu);
		online_registration.setCne(cne);
		System.out.println(birth_date);
		/**
		 * Grabbing country
		 */
		Country country = countryRepository.getOne(nationality);

		online_registration.setNationality(country);
		online_registration.setGender(gender);
		online_registration.setBirth_date(convertDate(birth_date));
		online_registration.setBirth_place(birth_place);
		online_registration.setCity(city);
		online_registration.setProvince(province);
		online_registration.setBac_year(bac_year);
		online_registration.setBac_type(bac_type);
		online_registration.setMention(mention);
		online_registration.setHigh_school(high_school);
		online_registration.setBac_place(bac_place);
		online_registration.setAcademy(academy);
		online_registration.setRegistration_date(new java.util.Date());
		online_registration.setEmail(email);
		online_registration.setAccepted(0);
		online_registration.setInstitution(institution);
		online_registration_repository.save(online_registration);
		ContinueMessage message = new ContinueMessage(online_registration.getEmail(),
				"Veuillez confirm votre enrollment en ligne", "Confirmation email",
				online_registration.getFirst_name_fr() + " " + online_registration.getLast_name_fr(),
				"/student/confirmation/" + online_registration.getId_online_registration());
		mailer.sendEmail(message);
		
		history_repository
				.save(new History("student " + first_name_fr + " " + last_name_fr + " créé", new java.util.Date()));
	}

	@SuppressWarnings({ "deprecation"})
	private Date convertDate(String dateString) throws EntityNotFoundException {
		try {
			Date date = new Date();
			String year = dateString.substring(0, 4);
			String month = dateString.substring(5, 7);
			String day = dateString.substring(8, 10);
			date.setYear(Integer.parseInt(year)); 
			date.setMonth(Integer.parseInt(month));
			date.setDate(Integer.parseInt(day));
			return date;
		} catch (Exception e) {
			throw new EntityNotFoundException();
		}
	}

	@Override
	public void confirmOnlineRegistration(Long id_online_registration) throws EntityNotFoundException {
		OnlineRegistration online_registration = online_registration_repository.getOne(id_online_registration);
		online_registration.setAccepted(1);
		online_registration_repository.save(online_registration);
	}

	@Override
	public List<Institution> listInstitutions() throws DataNotFoundExceptions {
		List<Institution> institutions = institution_repository.findAll();
		if (institutions.size() == 0)
			throw new DataNotFoundExceptions("La list des établissements est empty");
		return institutions;
	}
}

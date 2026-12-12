package com.ziad.controllers;

import javax.mail.MessagingException;
import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.enums.Gender;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.services.interfaces.EnrollmentInterface;

@Controller
public class EnrollController {
		
	private final static String PAGE_SUCCES = "student/succes";
	private final static String PAGE_ENROLLMENT = "student/createStudent";
	
	
	private final static String ATTRIBUTE_MESSAGE = "message";
	//For enrollment page
	private final static String ATTRIBUTE_INSTITUTIONS = "institutions";
	private final static String ATTRIBUTE_STUDENT_ACTIVE = "createStudent";

	@Autowired
	private EnrollmentInterface enrollment_business;

	@GetMapping("/signup")
	public ModelAndView createANewStudent() throws DataNotFoundExceptions{
		ModelAndView model = new ModelAndView(PAGE_ENROLLMENT);
		model.addObject(ATTRIBUTE_STUDENT_ACTIVE, "mm-active");// will be used in the nav-bar
		model.addObject(ATTRIBUTE_INSTITUTIONS,enrollment_business.listInstitutions());
		return model;
	}

	@PostMapping("/signup")
	public ModelAndView receiveStudentData(@RequestParam("last_name_fr") String last_name_fr,
			@RequestParam("last_name_ar") String last_name_ar, @RequestParam("first_name_fr") String first_name_fr,
			@RequestParam("first_name_ar") String first_name_ar, @RequestParam("massar_edu") String massar_edu,
			@RequestParam("cne") String cne, @RequestParam("nationality") String nationality,
			@RequestParam("gender") Gender gender, @RequestParam("birth_date") String birth_date,
			@RequestParam("birth_place") String birth_place, @RequestParam("city") String city,
			@RequestParam("province") String province, @RequestParam("bac_year") Integer bac_year,
			@RequestParam("bac_type") String bac_type, @RequestParam("mention") String mention,
			@RequestParam("high_school") String high_school, @RequestParam("bac_place") String bac_place,
			@RequestParam("academy") String academy, @RequestParam("email") String email,
			@RequestParam("institution") Long id_institution, HttpServletRequest request)
			throws EntityNotFoundException, MessagingException {
		enrollment_business.createStudent(last_name_fr, last_name_ar, first_name_fr, first_name_ar, massar_edu, cne,
				nationality, gender, birth_date, birth_place, city, province, bac_year, bac_type, mention, high_school,
				bac_place, academy, email, id_institution);
		ModelAndView model = new ModelAndView(PAGE_SUCCES);
		model.addObject(ATTRIBUTE_MESSAGE,"Vous allez receive un email de confirmation de votre enrollment");
		return model;
	}

	@GetMapping("/student/confirmation/{id_online_registration}")
	public ModelAndView confirmPerSms(@PathVariable("id_online_registration") Long id_online_registration) {
		enrollment_business.confirmOnlineRegistration(id_online_registration);
		ModelAndView model = new ModelAndView(PAGE_SUCCES);
		model.addObject(ATTRIBUTE_MESSAGE,"Votre enrollment a été confirmé avec succes");
		return model;
	}
}

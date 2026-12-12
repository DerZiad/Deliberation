package com.ziad.controllers;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.models.OnlineRegistration;
import com.ziad.repositories.AdministrativeEnrollmentRepository;
import com.ziad.repositories.OnlineRegistrationRepository;
import com.ziad.utilities.JSONConverter;

@Controller
public class StudentController {
	@Autowired
	private AdministrativeEnrollmentRepository administrative_enrollment_repository;

	@Autowired
	private OnlineRegistrationRepository onlineRegistrationRepository;
	
	@Autowired
	private JSONConverter converter;
	
	@GetMapping("/admin/onlineRegistration/list")
	public ModelAndView listOnlineRegistrations() {
		ModelAndView model = new ModelAndView("EnrollmentOnline");
		model.addObject("enrollments",converter.convertOnlineRegistrations(onlineRegistrationRepository.findAll()));
		return model;
	}

	@GetMapping("/admin/onlineRegistration/accept/{idOnlineRegistration}")
	public ModelAndView acceptOnlineRegistration(@PathVariable("idOnlineRegistration") Long idEnrollmentOnline)
			throws EntityNotFoundException {
		OnlineRegistration enrollment = onlineRegistrationRepository.getOne(idEnrollmentOnline);
		enrollment.setAcceptedByAdmin(1);
		onlineRegistrationRepository.save(enrollment);
		return new ModelAndView("redirect:/admin/onlineRegistration/list");
	}
	
	@GetMapping("/admin/onlineRegistration/delete/{idOnlineRegistration}")
	public ModelAndView deleteOnlineRegistration(@PathVariable("idOnlineRegistration") Long idEnrollmentOnline)
			throws EntityNotFoundException {
		OnlineRegistration enrollment = onlineRegistrationRepository.getOne(idEnrollmentOnline);
		enrollment.setAcceptedByAdmin(1);
		onlineRegistrationRepository.deleteById(idEnrollmentOnline);
		return new ModelAndView("redirect:/admin/onlineRegistration/list");
	}
	@GetMapping("/admin/student/list")
	public ModelAndView listStudent() {
		ModelAndView model = new ModelAndView("listStudent");
		model.addObject("enrollments", administrative_enrollment_repository.findAll());
		return model;

	}
}

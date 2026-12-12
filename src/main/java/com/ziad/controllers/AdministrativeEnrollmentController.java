package com.ziad.controllers;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

import javax.mail.MessagingException;
import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.enums.Gender;
import com.ziad.exceptions.CSVReaderOException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.exceptions.FormatReaderException;
import com.ziad.models.AcademicYear;
import com.ziad.models.Student;
import com.ziad.models.Program;
import com.ziad.models.AdministrativeEnrollment;
import com.ziad.models.OnlineRegistration;
import com.ziad.services.interfaces.AdministrativeEnrollmentInterface;

@Controller
@RequestMapping("/admin")
public class AdministrativeEnrollmentController {
	@Autowired
	private AdministrativeEnrollmentInterface enrollment_business;

	private final static String ATTRIBUTE_LIST_STUDENTS = "students";
	private final static String ATTRIBUTE_LIST_PROGRAMS = "programs";
	private final static String ATTRIBUTE_LIST_SEMESTERS_JSON = "semestersJson";
	private final static String ATTRIBUTE_LIST_MODULES_JSON = "modulesjson";
	private final static String ATTRIBUTE_LIST_YEAR_ACADEMIC = "academic_years";
	private final static String ATTRIBUTE_ACADEMIC_YEAR = "year";
	private final static String ATTRIBUTE_ONLINE_REGISTRATION = "onlineRegistration";
	private final static String ATTRIBUTE_LIST_ADMINISTRATIVE_ENROLLMENTS = "EnrollmentAssociative";
	private final static String ATTRIBUTE_STUDENT = "student";
	private final static String ATTRIBUTE_ADMINISTRATIVE_ENROLLMENT = "ia";
	private final static String ATTRIBUTE_COUNTRIES= "countries";
	private final static String ATTRIBUTE_ADMINISTRATIVE_ENROLLMENT_NAVBAR = "AdministrativeEnrollment";
	private final static String ATTRIBUTE_EDIT_ADMINISTRATIVE_ENROLLMENT_NAVBAR = "ListAdministrativeEnrollment";
	private final static String ATTRIBUTE_ADMINISTRATIVE_ENROLLMENT_LIST_NAVBAR = "listAdministrative";
	
	private final static String REDIRECT_ADMINISTRATIVE_ENROLLMENTS_LIST = "redirect:/admin/enrollment/ListAdministrativeEnrollment";
	
	private final static String PAGE_ADMINISTRATIVE_ENROLLMENTS_LIST = "administrative_enrollment/ListAdministrativeEnrollment";
	private final static String PAGE_EDIT_ADMINISTRATIVE_ENROLLMENT = "administrative_enrollment/ModifyAdministrativeEnrollment";
	private final static String PAGE_UPLOAD_ADMINISTRATIVE_ENROLLMENT = "administrative_enrollment/UploadAdministrativeEnrollment";
	private final static String PAGE_ADMINISTRATIVE_ENROLLMENT = "administrative_enrollment/AdministrativeEnrollment";
	
	private final static String ACTIVE = "mm-active";

	@SuppressWarnings("unchecked")
	@GetMapping("/enrollment/AdministrativeEnrollment/{onlineRegistration}")
	public ModelAndView AdministrativeEnrollment(@PathVariable("onlineRegistration") Long idEnrollment)
			throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_ADMINISTRATIVE_ENROLLMENT);
		model.addObject(ATTRIBUTE_ADMINISTRATIVE_ENROLLMENT_NAVBAR, ACTIVE);// will be used in the nav-bar
		ArrayList<Object> requirements = enrollment_business.prepareEnrollmentDatas();
		model.addObject(ATTRIBUTE_LIST_STUDENTS, (List<Student>) requirements.get(0));
		model.addObject(ATTRIBUTE_LIST_PROGRAMS, (List<Program>) requirements.get(1));
		model.addObject(ATTRIBUTE_ACADEMIC_YEAR,requirements.get(2));
		model.addObject(ATTRIBUTE_ONLINE_REGISTRATION, idEnrollment);
		return model;
	}

//---------------------------------action :création d'une nouvelle enrollment administrative-----------------------------//

	@PostMapping("/enrollment/AdministrativeEnrollment/{onlineRegistration}")
	public ModelAndView createANewAdministrativeEnrollment(@RequestParam("academic_year") Long id_academic_year,
			@PathVariable("onlineRegistration") Long id_online_registration, @RequestParam("program") Long id_program,
			@RequestParam("photo") MultipartFile photo, @RequestParam("bac") MultipartFile bac,
			@RequestParam("rn") MultipartFile transcript, @RequestParam("an") MultipartFile birth_certificate,
			@RequestParam("cin") MultipartFile cin) throws IOException,MessagingException {
		enrollment_business.createAdministrativeEnrollment(id_academic_year, id_online_registration, id_program,
				photo, bac, transcript, birth_certificate, cin);
		return new ModelAndView(REDIRECT_ADMINISTRATIVE_ENROLLMENTS_LIST);
	}

//-----------------------------------action : modify enrollment administrative---------------------------------------//

	@PostMapping("/enrollment/ModifyAdministrativeEnrollment/{id_program}/{id_student}")
	public ModelAndView ModifyAdministrativeEnrollment(@RequestParam("last_name_fr") String last_name_fr,
			@RequestParam("last_name_ar") String last_name_ar, @RequestParam("first_name_fr") String first_name_fr,
			@RequestParam("first_name_ar") String first_name_ar, @RequestParam("massar_edu") String massar_edu,
			@RequestParam("cne") String cne, @RequestParam("nationality") String nationality,
			@RequestParam("gender") Gender gender, @RequestParam("birth_date") String birth_date,
			@RequestParam("birth_place") String birth_place, @RequestParam("city") String city,
			@RequestParam("province") String province, @RequestParam("bac_year") Integer bac_year,
			@RequestParam("bac_type") String bac_type, @RequestParam("mention") String mention,
			@RequestParam("high_school") String high_school, @RequestParam("bac_place") String bac_place,
			@RequestParam("academy") String academy, @RequestParam("date_pre_enrollment") String date_pre_enrollment,
			@RequestParam("date_valid_enrollment") String date_valid_enrollment,
			@PathVariable("id_student") Long id_student, @PathVariable("id_program") Long id_program,
			@RequestParam("photo") MultipartFile photo, @RequestParam("bac") MultipartFile bac,
			@RequestParam("rn") MultipartFile transcript_grade, @RequestParam("an") MultipartFile acte_de_birth,
			@RequestParam("cin") MultipartFile cin, @RequestParam("academic_year") Long id_academic_year)
			throws IOException {
		enrollment_business.modifyAdministrativeEnrollment(last_name_fr, last_name_ar, first_name_fr, first_name_ar,
				massar_edu, cne, nationality, gender, birth_date, birth_place, city, province, bac_year, bac_type,
				mention, high_school, bac_place, academy, date_pre_enrollment, date_valid_enrollment, id_student,
				id_program, photo, bac, transcript_grade, acte_de_birth, cin, id_academic_year);
		return new ModelAndView(REDIRECT_ADMINISTRATIVE_ENROLLMENTS_LIST);
	}

//---------------------------------------action : delete enrollment administrative----------------------------------------//

	@GetMapping("/enrollment/DeleteAdministrativeEnrollment/{id_program}/{id_student}")
	public ModelAndView DeleteAdministrativeEnrollment(@PathVariable("id_student") Long id_student,
			@PathVariable("id_program") Long id_program) throws EntityNotFoundException {
		enrollment_business.deleteAdministrativeEnrollment(id_student, id_program);
		return new ModelAndView(REDIRECT_ADMINISTRATIVE_ENROLLMENTS_LIST);
	}

//-----------------------------------------page affichant la list des enrollments administrative-------------------------------//

	@SuppressWarnings("unchecked")
	@GetMapping("/enrollment/ListAdministrativeEnrollment")
	public ModelAndView listEnrollmentAdministrative() throws UnsupportedEncodingException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView("administrative_enrollment/ListAdministrativeEnrollment");
		ArrayList<Object> list = enrollment_business.listAdministrativeEnrollments();
		model.addObject(ATTRIBUTE_ADMINISTRATIVE_ENROLLMENT_LIST_NAVBAR, ACTIVE);
		model.addObject(ATTRIBUTE_LIST_YEAR_ACADEMIC, (List<AcademicYear>) list.get(0));
		model.addObject(ATTRIBUTE_LIST_PROGRAMS, (List<Program>) list.get(1));
		model.addObject(ATTRIBUTE_LIST_SEMESTERS_JSON, (String) list.get(2));
		model.addObject(ATTRIBUTE_LIST_MODULES_JSON, (String) list.get(3));
		List<AdministrativeEnrollment> l = (List<AdministrativeEnrollment>) list.get(4);
		model.addObject(ATTRIBUTE_LIST_ADMINISTRATIVE_ENROLLMENTS, l);
		return model;
	}

//***************** Filtrage et display de la list ********************************************
	@PostMapping("/enrollment/ListAdministrativeEnrollment")
	public ModelAndView listAdministrativeEnrollment(
			@RequestParam(name = "id_program", required = false) Long idProgram,
			@RequestParam(name = "id_academic_year", required = false) Long idAcademicYear,
			@RequestParam(name = "id_semester", required = false) Long idSemester,
			@RequestParam(name = "id_module", required = false) Long idModule)
			throws EntityNotFoundException, DataNotFoundExceptions, UnsupportedEncodingException {
		ModelAndView model = new ModelAndView(PAGE_ADMINISTRATIVE_ENROLLMENTS_LIST);
		ArrayList<Object> list = enrollment_business.listAdministrativeEnrollments();
		model.addObject(ATTRIBUTE_ADMINISTRATIVE_ENROLLMENT_LIST_NAVBAR, ACTIVE);
		model.addObject(ATTRIBUTE_LIST_YEAR_ACADEMIC, list.get(0));
		model.addObject(ATTRIBUTE_LIST_PROGRAMS, list.get(1));
		model.addObject(ATTRIBUTE_LIST_SEMESTERS_JSON, (String) list.get(2));
		model.addObject(ATTRIBUTE_LIST_MODULES_JSON, (String) list.get(3));
		model.addObject(ATTRIBUTE_LIST_ADMINISTRATIVE_ENROLLMENTS, enrollment_business
				.listAdministrativeEnrollmentByFilter(idProgram, idAcademicYear, idSemester, idModule));
		return model;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("/enrollment/PageModifyAdministrativeEnrollment/{id_program}/{id_student}")
	public ModelAndView PageModifyAdministrativeEnrollment(@PathVariable("id_program") Long id_program,
			@PathVariable("id_student") Long id_student) throws UnsupportedEncodingException {
		ArrayList<Object> requirements = enrollment_business.getAdministrativeEnrollment(id_program, id_student);

		AdministrativeEnrollment ia = (AdministrativeEnrollment) requirements.get(0);
		ModelAndView model = new ModelAndView(PAGE_EDIT_ADMINISTRATIVE_ENROLLMENT);
		model.addObject(ATTRIBUTE_EDIT_ADMINISTRATIVE_ENROLLMENT_NAVBAR, ACTIVE);
		model.addObject(ATTRIBUTE_ADMINISTRATIVE_ENROLLMENT, ia);
		model.addObject(ATTRIBUTE_STUDENT, (List<OnlineRegistration>) requirements.get(1));
		model.addObject(ATTRIBUTE_LIST_PROGRAMS, (List<Program>) requirements.get(2));
		model.addObject(ATTRIBUTE_LIST_YEAR_ACADEMIC, (List<AcademicYear>) requirements.get(3));
		model.addObject(ATTRIBUTE_COUNTRIES, requirements.get(4));
		return model;
	}

	@GetMapping("/enrollment/uploadEnrollment")
	public ModelAndView PageUploadAdministrativeEnrollment() {
		ModelAndView model = new ModelAndView(PAGE_UPLOAD_ADMINISTRATIVE_ENROLLMENT);
		model.addObject(ATTRIBUTE_ADMINISTRATIVE_ENROLLMENT_NAVBAR, ACTIVE);
		return model;
	}

	@PostMapping("/enrollment/uploadEnrollment")
	public ModelAndView enrollByExcel(@RequestParam("excel") MultipartFile file)
			throws FormatReaderException, IOException, CSVReaderOException {
		ModelAndView model = new ModelAndView(PAGE_UPLOAD_ADMINISTRATIVE_ENROLLMENT);
		enrollment_business.uploadAdministrativeEnrollment(file);
		return model;
	}

}

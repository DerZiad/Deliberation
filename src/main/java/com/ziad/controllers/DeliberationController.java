package com.ziad.controllers;

import java.io.IOException;
import java.util.List;

import javax.persistence.EntityNotFoundException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.lowagie.text.DocumentException;
import com.ziad.enums.DeliberationType;
import com.ziad.enums.GradeType;
import com.ziad.exceptions.CSVReaderOException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.exceptions.DeliberationElementNotAllowed;
import com.ziad.exceptions.DeliberationLevelNotAllowed;
import com.ziad.exceptions.DeliberationModuleNotAllowed;
import com.ziad.exceptions.DeliberationSemesterNotAllowed;
import com.ziad.exceptions.ErrorException;
import com.ziad.exceptions.InvalidCredentials;
import com.ziad.models.AcademicYear;
import com.ziad.models.Deliberation;
import com.ziad.models.Level;
import com.ziad.models.Program;
import com.ziad.models.Semester;
import com.ziad.services.interfaces.DeliberationInterface;
import com.ziad.utilities.JSONConverter;

@Controller
@RequestMapping("/delib")
@RestController
public class DeliberationController {

	private final static String PAGE_DELIBERATION_BY_MODULE = "admin/Ele";
	private final static String PAGE_DELIBERATION_BY_SEMESTER = "admin/DeliberationSemester";
	private final static String PAGE_DELIBERATION_BY_LEVEL = "admin/DeliberationLevel";
	private final static String PAGE_DELIBERATION_BY_ELEMENT = "admin/DeliberationElement";
	private final static String PAGE_RESULT_ELEMENT = "admin/ResultElement";

	private final static String ATTRIBUTE_PROGRAMS = "programs";
	private final static String ATTRIBUTE_ACADEMIC_YEAR = "year";
	private final static String ATTRIBUTE_SEMESTERS = "semesters";
	private final static String ATTRIBUTE_LEVELS = "levels";

	private final static String ATTRIBUTE_MODULES_JSON = "modulesjson";
	private final static String ATTRIBUTE_LEVELS_JSON = "levelsJson";
	private final static String ATTRIBUTE_SEMESTERS_JSON = "semestersJson";
	private final static String ATTRIBUTE_ELEMENTS_JSON = "elementsjson";
	private final static String ATTRIBUTE_GRADES_JSON = "gradesJson";

	private final static String ATTRIBUTE_SEMESTER = "semester";
	private final static String ATTRIBUTE_ERROR = "error";

	private final static String ATTRIBUTE_DELIBERATIONS = "deliberations";
	private final static String ATTRIBUTE_DELIBERATION = "deliberation";
	private final static String ATTRIBUTE_MODULE_GRADES = "gradeJson";

	private final static String PATH_DELIBERATION_LIST = "admin/ResultDeliberation";
	private final static String PATH_DELIBERATIONS_LIST = "admin/listsDeliberation";

	private final static String REDIRECT_DELIBERATION_LIST = "redirect:/delib/listDelib?id=%d";
	private final static String REDIRECT_DELIBERATION_BY_SEMESTER = "redirect:/delib/deliberationSemester";
	private final static String REDIRECT_DELIBERATION_BY_MODULE = "redirect:/delib/deliberationmodule";
	private final static String REDIRECT_DELIBERATION_BY_ELEMENT_DISPLAY = "redirect:/delib/deliberationelementprofile/%d";

	@Autowired
	private DeliberationInterface deliberationBusiness;

	@Autowired
	private JSONConverter converter;

	/***
	 * 
	 * Deliberation d'element
	 * 
	 **/
	@SuppressWarnings("unchecked")
	@GetMapping("/deliberationelement")
	public ModelAndView getPageDeliberationByElement(HttpServletRequest req)
			throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_DELIBERATION_BY_ELEMENT);
		List<Object> requirements = deliberationBusiness.getRequirementPageDeliberationByElement(req);
		model.addObject(ATTRIBUTE_PROGRAMS, (List<Program>) requirements.get(0));
		model.addObject(ATTRIBUTE_ACADEMIC_YEAR, (AcademicYear) requirements.get(1));
		model.addObject(ATTRIBUTE_SEMESTERS, (List<Semester>) requirements.get(2));
		model.addObject(ATTRIBUTE_MODULES_JSON, (String) requirements.get(3));
		model.addObject(ATTRIBUTE_SEMESTERS_JSON, (String) requirements.get(4));
		model.addObject(ATTRIBUTE_ELEMENTS_JSON, (String) requirements.get(5));
		return model;
	}

	@PostMapping("/deliberationelement")
	public ModelAndView deliberateElement(@RequestParam("year") Long idAcademicYear,
			@RequestParam("type") String type, @RequestParam("element") Long id_element,
			@RequestParam("file") MultipartFile file, @RequestParam("coefficientControl") Double coefficientControl,
			HttpServletRequest req,@RequestParam("coefficientTp") Double coefficientTp, @RequestParam("coefficientExam") Double coefficientExam)
			throws EntityNotFoundException, DataNotFoundExceptions, IOException, CSVReaderOException {
		ModelAndView model = new ModelAndView(PAGE_DELIBERATION_BY_ELEMENT);
		List<Object> requirements = deliberationBusiness.getRequirementPageDeliberationByElement(req);
		model.addObject(ATTRIBUTE_PROGRAMS, (List<Program>) requirements.get(0));
		model.addObject(ATTRIBUTE_ACADEMIC_YEAR, (AcademicYear) requirements.get(1));
		model.addObject(ATTRIBUTE_SEMESTERS, (List<Semester>) requirements.get(2));
		model.addObject(ATTRIBUTE_MODULES_JSON, (String) requirements.get(3));
		model.addObject(ATTRIBUTE_SEMESTERS_JSON, (String) requirements.get(4));
		model.addObject(ATTRIBUTE_ELEMENTS_JSON, (String) requirements.get(5));
		Deliberation deliberation = null;
		try {
			deliberation = deliberationBusiness.deliberateElementRegular(idAcademicYear, id_element, file,
					coefficientControl, coefficientTp, coefficientExam);
			model = new ModelAndView(
					String.format(REDIRECT_DELIBERATION_BY_ELEMENT_DISPLAY, deliberation.getIdDeliberation()));
		} catch (InvalidCredentials e) {
			model.addObject(ATTRIBUTE_ERROR, e);
		}

		return model;
	}

	@GetMapping("/deliberationelementprofile/{idDeliberation}")
	public ModelAndView getPageDeliberationByElementProfile(@PathVariable("idDeliberation") Long idDeliberation,
			HttpServletRequest req) throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_RESULT_ELEMENT);
		Deliberation deliberation = deliberationBusiness.fetchDeliberation(idDeliberation);
		model.addObject(ATTRIBUTE_DELIBERATION, deliberation);
		model.addObject(ATTRIBUTE_GRADES_JSON, converter.convertElementGrades(deliberation.getElementGrades()));
		return model;
	}

	@PostMapping("/deliberationelementprofile/{idDeliberation}")
	public ModelAndView deliberateElementRetake(@PathVariable("idDeliberation") Long idDeliberation,
			@RequestParam("file") MultipartFile file, @RequestParam("coefficientExam") Double coefficientExam,

			@RequestParam(name = "consideration", required = false) Integer consideration)
			throws EntityNotFoundException, DataNotFoundExceptions, IOException, CSVReaderOException {
		ModelAndView model = new ModelAndView(PAGE_RESULT_ELEMENT);
		Deliberation deliberation1 = deliberationBusiness.fetchDeliberation(idDeliberation);
		model.addObject(ATTRIBUTE_DELIBERATION, deliberation1);
		model.addObject(ATTRIBUTE_GRADES_JSON, converter.convertElementGrades(deliberation1.getElementGrades()));
		Deliberation deliberation = null;
		try {
			deliberation = deliberationBusiness.deliberateElementRetake(idDeliberation, file, coefficientExam,
					consideration);
			model = new ModelAndView(
					String.format(REDIRECT_DELIBERATION_BY_ELEMENT_DISPLAY, deliberation.getIdDeliberation()));
		} catch (InvalidCredentials e) {
			model = new ModelAndView(PAGE_RESULT_ELEMENT);
			model.addObject(ATTRIBUTE_ERROR, e);
		}

		return model;
	}

	@GetMapping("/downloadRegular")
	public void downloadListStudent(HttpServletResponse response, @RequestParam("element") Long id_element,
			@RequestParam("year") Long id_year) throws EntityNotFoundException, IOException {
		response.setContentType("application/octet-stream");
		String header_key = "Content-Disposition";
		String header_value = "attachment; filename=Students.xlsx";
		response.setHeader(header_key, header_value);
		deliberationBusiness.generateExcel(id_element, id_year, response);
	}

	@GetMapping("/downloadRetake/{idDeliberation}")
	public void downloadListStudentRetake(HttpServletResponse response,
			@PathVariable("idDeliberation") Long idDeliberation) throws EntityNotFoundException, IOException {
		response.setContentType("application/octet-stream");
		String header_key = "Content-Disposition";
		String header_value = "attachment; filename=Students.xlsx";
		response.setHeader(header_key, header_value);
		deliberationBusiness.generateExcelRetake(idDeliberation, response);
	}

	/**
	 * Méthode REST API pour Ajax Request Deliberation Element
	 * 
	 **/
	@GetMapping("/listStudents")
	@JsonAnyGetter
	public String listStudents(@RequestParam("element") Long id_element, @RequestParam("year") Long id_year) {
		String students = deliberationBusiness.getStudents(id_element, id_year);
		return students;
	}

	@GetMapping("/generatePvElement/{idDeliberation}")
	public ModelAndView generatePvElement(@PathVariable("idDeliberation") Long idDeliberation,
			HttpServletResponse response) throws EntityNotFoundException, DataNotFoundExceptions, DocumentException,
			IOException, DataNotFoundExceptions {
		deliberationBusiness.generatePvDeliberationElement(idDeliberation, response);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_DELIBERATION_LIST, idDeliberation));
		return model;
	}

	/**
	 * 
	 * *
	 * 
	 * 
	 * 
	 * 
	 */

	@GetMapping("/download/{id_module}")
	public void makeListtoDownload(@PathVariable("id_module") Long id_module, @RequestParam("year") Long id_year,
			HttpServletResponse response) throws EntityNotFoundException, IOException {
		response.setContentType("application/octet-stream");
		String header_key = "Content-Disposition";
		String header_value = "attachment; filename=Students.xlsx";
		response.setHeader(header_key, header_value);
		deliberationBusiness.generateExcel(id_module, id_year, response);

	}

	/**
	 * Deliberation de Module
	 **/

	@SuppressWarnings("unchecked")
	@GetMapping("/deliberationmodule")
	public ModelAndView getPageByModule(HttpServletRequest req)
			throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_DELIBERATION_BY_MODULE);
		List<Object> requirements = deliberationBusiness.getRequirementPageDeliberationByModule(req);
		model.addObject(ATTRIBUTE_PROGRAMS, (List<Program>) requirements.get(0));
		model.addObject(ATTRIBUTE_ACADEMIC_YEAR, (AcademicYear) requirements.get(1));
		model.addObject(ATTRIBUTE_SEMESTERS, (List<Semester>) requirements.get(2));
		model.addObject(ATTRIBUTE_MODULES_JSON, (String) requirements.get(3));
		model.addObject(ATTRIBUTE_SEMESTERS_JSON, (String) requirements.get(4));
		return model;
	}

	@PostMapping("/deliberationmodule")
	public ModelAndView deliberateModule(@RequestParam("element") Long idModule,
			@RequestParam("year") Long idAcademicYear, HttpServletRequest req)
			throws EntityNotFoundException, DataNotFoundExceptions {
		ErrorException error = null;
		ModelAndView model = new ModelAndView(PAGE_DELIBERATION_BY_MODULE);
		try {
			Deliberation delib = deliberationBusiness.deliberateModule(idModule, idAcademicYear);
			model = new ModelAndView(String.format(REDIRECT_DELIBERATION_LIST, delib.getIdDeliberation()));
		} catch (DeliberationModuleNotAllowed e) {
			error = new ErrorException("Error dans " + e.getModule().getModule_label(), e.getMessage());
			model.addObject(ATTRIBUTE_ERROR, error);
			List<Object> requirements = deliberationBusiness.getRequirementPageDeliberationByModule(req);
			model.addObject(ATTRIBUTE_PROGRAMS, (List<Program>) requirements.get(0));
			model.addObject(ATTRIBUTE_ACADEMIC_YEAR, (AcademicYear) requirements.get(1));
			model.addObject(ATTRIBUTE_SEMESTERS, (List<Semester>) requirements.get(2));
			model.addObject(ATTRIBUTE_MODULES_JSON, (String) requirements.get(3));
			model.addObject(ATTRIBUTE_SEMESTERS_JSON, (String) requirements.get(4));
			System.out.println("ErrorMod");
		} catch (DeliberationElementNotAllowed e1) {
			List<Object> requirements = deliberationBusiness.getRequirementPageDeliberationByModule(req);
			model.addObject(ATTRIBUTE_PROGRAMS, (List<Program>) requirements.get(0));
			model.addObject(ATTRIBUTE_ACADEMIC_YEAR, (AcademicYear) requirements.get(1));
			model.addObject(ATTRIBUTE_SEMESTERS, (List<Semester>) requirements.get(2));
			model.addObject(ATTRIBUTE_MODULES_JSON, (String) requirements.get(3));
			model.addObject(ATTRIBUTE_SEMESTERS_JSON, (String) requirements.get(4));
			model.addObject(ATTRIBUTE_ERROR, error);
			return model;
		}
		return model;
	}

	/**
	 * 
	 * Déliberation Semester
	 * 
	 **/

	@SuppressWarnings("unchecked")
	@GetMapping("/deliberationSemester")
	public ModelAndView getPageBySemester(@RequestParam(name = "message", required = false) String msg,
			HttpServletRequest req) throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_DELIBERATION_BY_SEMESTER);
		List<Object> requirements = deliberationBusiness.getRequirementPageDeliberationBySemester(req);
		if (msg != null) {
			model.addObject(ATTRIBUTE_ERROR, msg);
		}
		model.addObject(ATTRIBUTE_PROGRAMS, (List<Program>) requirements.get(0));
		model.addObject(ATTRIBUTE_ACADEMIC_YEAR, (AcademicYear) requirements.get(1));
		model.addObject(ATTRIBUTE_SEMESTERS, (List<Semester>) requirements.get(2));
		model.addObject(ATTRIBUTE_SEMESTERS_JSON, (String) requirements.get(3));
		return model;
	}
	
	@PostMapping("/deliberationSemester")
	public ModelAndView deliberateSemester(@RequestParam("element") Long idSemester,
			@RequestParam("year") Long idAcademicYear, HttpServletRequest req)
			throws EntityNotFoundException, DataNotFoundExceptions {
		ErrorException error = null;
		ModelAndView model = new ModelAndView(PAGE_DELIBERATION_BY_SEMESTER);
		try {
			Deliberation delib = deliberationBusiness.deliberateSemester(idSemester, idAcademicYear);
			model = new ModelAndView(String.format(REDIRECT_DELIBERATION_LIST, delib.getIdDeliberation()));
		} catch (DeliberationSemesterNotAllowed e) {
			error = new ErrorException("Error dans " + e.getModule().getModule_label(), e.getMessage());
			model.addObject(ATTRIBUTE_ERROR, error);
			List<Object> requirements = deliberationBusiness.getRequirementPageDeliberationBySemester(req);
			model.addObject(ATTRIBUTE_PROGRAMS, (List<Program>) requirements.get(0));
			model.addObject(ATTRIBUTE_ACADEMIC_YEAR, (AcademicYear) requirements.get(1));
			model.addObject(ATTRIBUTE_SEMESTERS, (List<Semester>) requirements.get(2));
			model.addObject(ATTRIBUTE_SEMESTERS_JSON, (String) requirements.get(3));
		}
		return model;
	}

	/**
	 * 
	 * Déliberation Level
	 * 
	 **/

	@SuppressWarnings("unchecked")
	@GetMapping("/deliberationLevel")
	public ModelAndView getPageByLevel(HttpServletRequest req) throws EntityNotFoundException, DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_DELIBERATION_BY_LEVEL);
		List<Object> requirements = deliberationBusiness.getRequirementPageDeliberationByLevel(req);
		model.addObject(ATTRIBUTE_PROGRAMS, (List<Program>) requirements.get(0));
		model.addObject(ATTRIBUTE_ACADEMIC_YEAR, (AcademicYear) requirements.get(1));
		model.addObject(ATTRIBUTE_LEVELS, (List<Level>) requirements.get(2));
		model.addObject(ATTRIBUTE_LEVELS_JSON, (String) requirements.get(3));
		return model;
	}
	
	@PostMapping("/deliberationLevel")
	public ModelAndView deliberateLevel(@RequestParam("element") Long idLevel,
			@RequestParam("year") Long idAcademicYear, HttpServletRequest req)
			throws EntityNotFoundException, DataNotFoundExceptions {
		ErrorException error = null;
		ModelAndView model = new ModelAndView(PAGE_DELIBERATION_BY_LEVEL);
		try {
			Deliberation delib = deliberationBusiness.deliberateLevel(idLevel, idAcademicYear);
			model = new ModelAndView(String.format(REDIRECT_DELIBERATION_LIST, delib.getIdDeliberation()));
		} catch (DeliberationLevelNotAllowed e) {
			error = new ErrorException("Error dans " + e.getSemester().getSemester_label(), e.getMessage());
			model.addObject(ATTRIBUTE_ERROR, error);
			List<Object> requirements = deliberationBusiness.getRequirementPageDeliberationByLevel(req);
			model.addObject(ATTRIBUTE_PROGRAMS, (List<Program>) requirements.get(0));
			model.addObject(ATTRIBUTE_ACADEMIC_YEAR, (AcademicYear) requirements.get(1));
			model.addObject(ATTRIBUTE_LEVELS, (List<Level>) requirements.get(2));
			model.addObject(ATTRIBUTE_LEVELS_JSON, (String) requirements.get(3));
		}
		return model;
	}

	/**
	 * Result deliberation by module
	 **/
	@GetMapping("/listDelib")
	public ModelAndView listDeliberationByModule(@RequestParam(name = "id", required = false) Long idDelib,
			HttpServletRequest req) throws DataNotFoundExceptions {
		ModelAndView model = null;
		if (idDelib == null) {
			model = new ModelAndView(PATH_DELIBERATIONS_LIST);
			model.addObject(ATTRIBUTE_DELIBERATIONS, deliberationBusiness.listDeliberation(req));
		} else {

			model = new ModelAndView(PATH_DELIBERATION_LIST);
			Deliberation delib = deliberationBusiness.fetchDeliberation(idDelib);
			model.addObject(ATTRIBUTE_DELIBERATION, delib);
			if (delib.getModule() != null) {
				model.addObject(ATTRIBUTE_MODULE_GRADES, converter.convertModuleGrades(delib.getModuleGrades()));
			}

			if (delib.getSemester() != null) {
				model.addObject(ATTRIBUTE_MODULE_GRADES, converter.convertSemesterGrades(delib.getSemesterGrades()));
			}

			if (delib.getLevel() != null) {
				model.addObject(ATTRIBUTE_MODULE_GRADES, converter.convertLevelGrades(delib.getLevelGrades()));
			}

			deliberationBusiness.saveExtendsLayout(req);
		}
		return model;
	}

	@GetMapping("/generatePvModule")
	public ModelAndView generatePvModule(@RequestParam("idDeliberation") Long idDeliberation,
			@RequestParam(name = "retake", required = false) Integer retake, HttpServletResponse response)
			throws EntityNotFoundException, DocumentException, IOException {
		deliberationBusiness.generateExcel(response, idDeliberation, retake);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_DELIBERATION_LIST, idDeliberation));
		return model;
	}

	@GetMapping("/generatePvLevel")
	public ModelAndView generatePvLevel(@RequestParam("idDeliberation") Long idDeliberation,
			HttpServletResponse response) throws EntityNotFoundException, DocumentException, IOException {
		deliberationBusiness.generateExcelLevel(response, idDeliberation);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_DELIBERATION_LIST, idDeliberation));
		return model;
	}

	@GetMapping("/generateUltimatePv")
	public ModelAndView generateUltimatePv(@RequestParam("idDeliberation") Long idDeliberation,
			@RequestParam(name = "retake", required = false) Integer retake, HttpServletResponse response)
			throws EntityNotFoundException, DocumentException, IOException {
		deliberationBusiness.generateUltimatePv(idDeliberation, response);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_DELIBERATION_LIST, idDeliberation));
		return model;
	}

}

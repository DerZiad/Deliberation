package com.ziad.controllers;

import java.io.IOException;
import java.util.ArrayList;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.enums.GradeType;
import com.ziad.exceptions.CSVReaderOException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.GradeNorm;
import com.ziad.services.interfaces.EditGradeInterface;

@Controller
@RequestMapping("/gradeManagement")
public class EditGradeController {

	private final static String PAGE_GRADE_LIST_MANAGEMENT = "gradeManagement/gradeManagement";
	private final static String PAGE_GRADE_LIST_GRADE_MANAGEMENT = "gradeManagement/addGrade";
	private final static String PAGE_GRADE_ADD_GRADE = "gradeManagement/add";

	private final static String ATTRIBUTE_TYPES = "types";

	private final static String ACTIVE = "mm-active";
	private final static String ATTRIBUTE_NAVBAR_ADD_GRADE = "addGradeForm";

	private final static String REDIRECT_TO_GRADE = "redirect:/gradeManagement/add";

	private final static String PAGE_GRADE_LIST = "gradeManagement/GradeList";

	private final static String PAGE_GRADE_EDIT = "gradeManagement/EditGrade";

	private final static String ATTRIBUTE_ELEMENTS_JSON = "elementsjson";
	private final static String ATTRIBUTE_MODULES_JSON = "modulesjson";
	private final static String ATTRIBUTE_SEMESTERS_JSON = "semestersJson";
	private final static String ATTRIBUTE_LEVELS_JSON = "levelsJson";
	private final static String ATTRIBUTE_PROGRAMS = "programs";
	private final static String ATTRIBUTE_ACADEMIC_YEARS = "academicYears";
	private final static String ATTRIBUTE_GRADES = "grades";
	private final static String ATTRIBUTE_GRADE = "grade";

	@Autowired
	private EditGradeInterface editGradeBusiness;

	@GetMapping("/addnote")
	public ModelAndView getGradePage() throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_GRADE_LIST_GRADE_MANAGEMENT);

		ArrayList<Object> requirements = editGradeBusiness.grabRequirements();
		model.addObject(ATTRIBUTE_PROGRAMS, requirements.get(0));
		model.addObject(ATTRIBUTE_ACADEMIC_YEARS, requirements.get(1));
		model.addObject(ATTRIBUTE_ELEMENTS_JSON, requirements.get(2));
		model.addObject(ATTRIBUTE_MODULES_JSON, requirements.get(3));
		model.addObject(ATTRIBUTE_SEMESTERS_JSON, requirements.get(4));
		model.addObject(ATTRIBUTE_LEVELS_JSON, requirements.get(5));
		return model;
	}

	@PostMapping("/addnote")
	public void downloadStudent(@RequestParam("id_academic_year") Long idAcademicYear,
			@RequestParam(name = "id_level") Long idLevel, @RequestParam(name = "id_semester") Long idSemester,
			@RequestParam(name = "id_module") Long idModule, @RequestParam(name = "id_element") Long idElement,
			HttpServletResponse resp) throws DataNotFoundExceptions, IOException {
		resp.setContentType("application/octet-stream");
		String header_key = "Content-Disposition";
		String header_value = "attachment; filename=Students.xlsx";
		resp.setHeader(header_key, header_value);
		editGradeBusiness.downloadExcel(resp, idElement, idAcademicYear);
	}

	@GetMapping("/add")
	public ModelAndView createPageGrade() {
		ModelAndView model = new ModelAndView(PAGE_GRADE_ADD_GRADE);
		model.addObject(ATTRIBUTE_NAVBAR_ADD_GRADE, ACTIVE);
		model.addObject(ATTRIBUTE_TYPES, GradeType.values());
		return model;
	}

	@PostMapping("/add")
	public ModelAndView uploadGrade(@RequestParam("file") MultipartFile file, @RequestParam("type") String type_exam,
			@RequestParam("coefficient") Double coefficient)
			throws DataNotFoundExceptions, EntityNotFoundException, IOException, CSVReaderOException {
		ModelAndView model = new ModelAndView(REDIRECT_TO_GRADE);
		editGradeBusiness.readExcel(file, type_exam, coefficient);
		return model;
	}

	@GetMapping("")
	public ModelAndView getPageModification() throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_GRADE_LIST_MANAGEMENT);

		ArrayList<Object> requirements = editGradeBusiness.grabRequirements();
		model.addObject(ATTRIBUTE_PROGRAMS, requirements.get(0));
		model.addObject(ATTRIBUTE_ACADEMIC_YEARS, requirements.get(1));
		model.addObject(ATTRIBUTE_ELEMENTS_JSON, requirements.get(2));
		model.addObject(ATTRIBUTE_MODULES_JSON, requirements.get(3));
		model.addObject(ATTRIBUTE_SEMESTERS_JSON, requirements.get(4));
		model.addObject(ATTRIBUTE_LEVELS_JSON, requirements.get(5));

		return model;

	}

	@PostMapping("")
	public ModelAndView getPageModificationWithFiler(@RequestParam("id_academic_year") Long idAcademicYear,
			@RequestParam(name = "id_level", required = false) Long idLevel,
			@RequestParam(name = "id_semester", required = false) Long idSemester,
			@RequestParam(name = "id_module", required = false) Long idModule,
			@RequestParam(name = "id_element", required = false) Long idElement,
			@RequestParam(name = "action", required = false) String action)
			throws DataNotFoundExceptions, EntityNotFoundException {

		ModelAndView model = new ModelAndView(PAGE_GRADE_LIST);
		ArrayList<Object> requirements = editGradeBusiness.grabRequirementsByFilter(idAcademicYear, idLevel, idModule, idElement,
				idSemester, action);
		model.addObject(ATTRIBUTE_GRADES, requirements.get(0));
		model.addObject("id_academic_year",idAcademicYear);
		model.addObject("id_level",idLevel);
		model.addObject("id_semester",idSemester);
		model.addObject("id_module",idModule);
		model.addObject("id_element",idElement);
		
		return model;

	}

	@GetMapping("/edit/{idStudent}/{idElement}")
	public ModelAndView getPageEditGrade(@PathVariable("idStudent") Long idStudent,
			@PathVariable("idElement") Long idElement, @RequestParam("type") String type)
			throws EntityNotFoundException {
		ModelAndView model = new ModelAndView(PAGE_GRADE_EDIT);
		GradeNorm grade = editGradeBusiness.getElementGrade(idStudent, idElement, type);
		model.addObject(ATTRIBUTE_GRADE, grade);
		return model;

	}

	@PostMapping("/edit/{idStudent}/{idElement}")
	public ModelAndView getPageModificationWithFiler(@PathVariable("idStudent") Long idStudent,
			@PathVariable("idElement") Long idElement, @RequestParam("type") String type,
			@RequestParam("grade") Double grade) throws DataNotFoundExceptions, EntityNotFoundException {

		ModelAndView model = new ModelAndView(PAGE_GRADE_EDIT);
		GradeNorm elementGrade = editGradeBusiness.editGrade(idStudent, idElement, grade, type);
		model.addObject(ATTRIBUTE_GRADE, elementGrade);
		return model;

	}
}

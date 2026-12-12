package com.ziad.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.services.interfaces.SemesterInterface;

@Controller
@RequestMapping("/admin/program/profile/{id_program}/levels/semesters")
public class SemesterController {

	private final static String ATTRIBUTE_PROGRAM = "program";
	private final static String ATTRIBUTE_SEMESTER = "semester";

	private final static String PAGE_CREATE_SEMESTER = "semester/SemesterCreate";
	private final static String PAGE_PROFILE_SEMESTER = "semester/SemesterProfile";

	private final static String REDIRECT_LIST_LEVELS = "redirect:/admin/program/profile/%d/levels";
	private final static String REDIRECT_PROFILE_SEMESTER="redirect:/admin/program/profile/%d/levels/semesters/modify/%d";

	@Autowired
	private SemesterInterface semesterBusiness;

	@GetMapping("/create")
	public ModelAndView getPageCreateSemester(@PathVariable("id_program") Long idProgram)
			throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_CREATE_SEMESTER);

		List<Object> requirements = semesterBusiness.getPageCreateSemester(idProgram);
		model.addObject(ATTRIBUTE_PROGRAM, requirements.get(0));
		return model;
	}

	@PostMapping("/create")
	public ModelAndView createSemester(@PathVariable("id_program")Long idProgram,@RequestParam("level")Long idLevel,@RequestParam("validation")Double validation,@RequestParam("semester_label")String semester_label) throws DataNotFoundExceptions {
		semesterBusiness.createSemester(idLevel, semester_label, validation);		
		ModelAndView model = new ModelAndView(String.format(REDIRECT_LIST_LEVELS, idProgram));
		return model;
	}

	@GetMapping("/modify/{id_semester}")
	public ModelAndView getPageEditSemester(@PathVariable("id_semester") Long id_semester)
			throws DataNotFoundExceptions {
		ModelAndView model = new ModelAndView(PAGE_PROFILE_SEMESTER);
		model.addObject(ATTRIBUTE_SEMESTER, semesterBusiness.getPageEditSemester(id_semester));
		return model;
	}

	@PostMapping("/modify/{id_semester}")
	public ModelAndView modifySemester(@PathVariable("id_program")Long idProgram,@PathVariable("id_semester")Long id_semester,@RequestParam("level")Long idLevel,@RequestParam("validation")Double validation,@RequestParam("semester_label")String semester_label) throws DataNotFoundExceptions{
		semesterBusiness.modifySemester(id_semester, semester_label, validation, idLevel);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_PROFILE_SEMESTER, idProgram,id_semester));
		return model;
	}

	@GetMapping("/delete/{id_semester}")
	public ModelAndView removeSemester(@PathVariable("id_program") Long idProgram,
			@PathVariable("id_semester") Long idSemester) {
		semesterBusiness.removeSemester(idSemester);
		ModelAndView model = new ModelAndView(String.format(REDIRECT_LIST_LEVELS, idProgram));
		return model;
	}
}

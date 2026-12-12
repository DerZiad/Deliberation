package com.ziad.services;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.enums.AppRole;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Element;
import com.ziad.models.History;
import com.ziad.models.CourseModule;
import com.ziad.models.Professor;
import com.ziad.models.Semester;
import com.ziad.repositories.InstitutionRepository;
import com.ziad.repositories.LevelRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.HistoryRepository;
import com.ziad.repositories.ModuleRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.repositories.SemesterRepository;
import com.ziad.services.interfaces.ModuleInterface;
import com.ziad.utilities.JSONConverter;

@Primary
@Service
public class ModuleService implements ModuleInterface {

	@Autowired
	private ModuleRepository moduleRepository;
	@Autowired
	private ProfessorRepository professorRepository;
	@Autowired
	private SemesterRepository semesterRepository;
	@Autowired
	private HistoryRepository historyRepository;
	@Autowired
	private JSONConverter converter;
	@Autowired
	private LevelRepository levelRepository;
	@Autowired
	private ProgramRepository programRepository;
	@Autowired
	private InstitutionRepository institution;
	
	@Override
	public void makeFirstPage(ModelAndView model) {
		List<Semester> semesters = semesterRepository.findAll();
		model.addObject("semestersJson", converter.convertSemester(semesters));
		model.addObject("levelsJson",converter.convertLevel(levelRepository.findAll()));
		model.addObject("programsJson",converter.convertPrograms(programRepository.findAll()));
		model.addObject("institutionJson",converter.convertInstitution(institution.findAll()));
		List<Professor> professors = professorRepository.findAll();
		model.addObject("professors", professors);
		model.addObject("ModuleCreate", "mm-active");
	}

	@Override
	public void createModule(Long semester_id, Long professor_id, String name,Integer composed_single_element)
			throws EntityNotFoundException {
		CourseModule module = new CourseModule();
		module.setModule_label(name);
		if(semester_id != null) {
			Semester semester = semesterRepository.getOne(semester_id);
			module.setSemester(semester);
		}
		if(professor_id != null) {
			Professor	professor = professorRepository.getOne(professor_id);
			professor.getUser().addRole(AppRole.ROLE_MODULE_HEAD);
			professorRepository.save(professor);
			module.setModule_head(professor);
			try {
				module.setComposite(composed_single_element != 1,professor);
			}catch (Exception e) {
				/**
				 * 
				 * Exception en cas ou le module ne se composed pas d'un single element
				 * 
				 **/
			}
		}
		moduleRepository.save(module);
		historyRepository.save(new History("Module " + name + " créé", new java.util.Date()));
	}

	@Override
	public void listModules(ModelAndView model) throws DataNotFoundExceptions {
		List<CourseModule> modules = moduleRepository.findAll();
		if (modules.size() == 0)
			throw new DataNotFoundExceptions("La list des modules est empty");
		model.addObject("modules", modules);
		model.addObject("listModules", "mm-active");
	}

	@Override
	public void getProfileModuleById(ModelAndView model, Long id) throws EntityNotFoundException {
		CourseModule module = moduleRepository.getOne(id);
		model.addObject("module", module);
		List<Semester> semesters = semesterRepository.findAll();
		model.addObject("semesters", semesters);
		List<Professor> professors = professorRepository.findAll();
		model.addObject("professors", professors);

	}

	@Override
	public void modifyModule(Long id, String name, Long semester_id, Long professor_id)
			throws EntityNotFoundException {
		
		CourseModule module = moduleRepository.findById(id).get();
		Professor professor = null;
		if(professor_id != null) {
			professor = professorRepository.findById(professor_id).get();
			module.setModule_head(professor);
		}
		Semester semester = semesterRepository.getOne(semester_id);
		if (semester != null)
			module.setSemester(semester);
		List<Element> elements = module.getElements();
		module.setModule_label(name);

		if (!module.isComposed()) {
			Element element = null;
			switch (elements.size()) {
			case 0:
				element = new Element();
				element.setElement_label(name);
				element.setModule(module);
				if (professor != null)
					element.addProfessor(professor);
				break;
			case 1:
				element = module.getElements().get(0);
				element.setElement_label(name);
				element.setModule(module);
				element.addProfessor(professor);
				break;
			}
		}
		module = moduleRepository.save(module);
		historyRepository
				.save(new History("Module " + module.getModule_label() + " modifié en " + name, new Date()));
	}

	@Override
	public void deleteModule(Long id) throws EntityNotFoundException {
		CourseModule module = moduleRepository.getOne(id);
		moduleRepository.delete(module);
		historyRepository
				.save(new History("Module " + module.getModule_label() + " supprimé", new java.util.Date()));
	}

}

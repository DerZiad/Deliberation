package com.ziad.services;

import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.models.Element;
import com.ziad.models.CourseModule;
import com.ziad.models.Professor;
import com.ziad.repositories.ElementRepository;
import com.ziad.repositories.ModuleRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.services.interfaces.ElementInterface;

@Service
@Primary
public class ElementBusiness implements ElementInterface {
	@Autowired
	private ModuleRepository moduleRepository;
	@Autowired
	private ProfessorRepository professorRepository;
	@Autowired
	private ElementRepository elementRepository;

	@Override
	public void modifyElementsModule(Long idelement, Long idProfessor, Long idmodule, String element_label,
			Double coefficient, Double validation) throws EntityNotFoundException {
		Element element = elementRepository.findById(idelement).get();
		CourseModule module = moduleRepository.findById(idmodule).get();
		Professor professor = professorRepository.getOne(idProfessor);
		element.addProfessor(professor);
		element.setModule(module);
		element.setCoefficient(coefficient);
		element.setElement_label(element_label);
		element.setValidation(validation);
		elementRepository.save(element);
		professorRepository.save(professor);
	}

	@Override
	public void deleteElementsModule(Long id) throws EntityNotFoundException {
		Element element = elementRepository.findById(id).get();
		elementRepository.delete(element);

	}

	@Override
	public void createElementsModule(Long idmodule, ModelAndView model) throws EntityNotFoundException {
		CourseModule module = moduleRepository.findById(idmodule).get();
		model.addObject("module", module);
		List<Professor> professors = professorRepository.findAll();
		model.addObject("professors", professors);
		model.addObject("elements",module.getElements());
	}

	@Override
	public void createPageModification(Long idelement, Long idmodule, ModelAndView model) {
		Element element = elementRepository.findById(idelement).get();
		CourseModule module = moduleRepository.findById(idmodule).get();
		model.addObject("professors", professorRepository.findAll());
		model.addObject("element", element);
		model.addObject("module", module);

	}

	@Override
	public void createElement(Long idmodule, Long idProfessor, String element_label, Double coefficient,
			Double validation) {
		Element element = new Element();
		CourseModule module = moduleRepository.findById(idmodule).get();
		if (module != null)
			element.setModule(module);
		if(idProfessor != null) {
			Professor professor = professorRepository.findById(idProfessor).get();
			element.addProfessor(professor);
		}
		element.setElement_label(element_label);
		element.setCoefficient(coefficient);
		element.setValidation(validation);
		elementRepository.save(element);

	}
}

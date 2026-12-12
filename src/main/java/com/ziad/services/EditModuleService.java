package com.ziad.services;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Element;
import com.ziad.models.CourseModule;
import com.ziad.models.Professor;
import com.ziad.models.User;
import com.ziad.repositories.ElementRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.repositories.UserRepository;
import com.ziad.services.interfaces.EditModuleInterface;
import com.ziad.utilities.JSONConverter;

@Service
@Primary
public class EditModuleService implements EditModuleInterface {

	@Autowired
	private ElementRepository elementRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private ProfessorRepository professorRepository;
	@Autowired
	private JSONConverter converter;
	@Override
	public void saveInformations(Long idElement, Double validation, Double coefficient) throws EntityNotFoundException {
		Element element = elementRepository.getOne(idElement);
		element.setCoefficient(coefficient);
		element.setValidation(validation);
		elementRepository.save(element);
	}

	@Override
	public Element getElement(Long idElement) throws EntityNotFoundException {
		return elementRepository.getOne(idElement);
	}

	@Override
	public List<Object> getModulesElementsProfessor() throws DataNotFoundExceptions {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		User user = userRepository.getUserByUsername(username);
		Professor professor = professorRepository.getProfessorByUser(user);
		if (professor.getModules().size() == 0)
			throw new DataNotFoundExceptions("La list des modules est empty");
		List<Element> elements = new ArrayList<Element>();
		for (CourseModule module : professor.getModules()) {
			elements.addAll(module.getElements());
		}
		if (elements.size() == 0)
			throw new DataNotFoundExceptions("La list des elements des modules est empty");
		List<Object> requirements = new ArrayList<Object>();
		requirements.add(professor.getModules());
		requirements.add(elements);
		requirements.add(converter.convertElements(elements));
		return requirements;
	}
}

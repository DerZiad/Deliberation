package com.ziad.services;

import java.util.HashMap;
import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ziad.enums.AppRole;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Element;
import com.ziad.models.Program;
import com.ziad.models.History;
import com.ziad.models.Professor;
import com.ziad.models.User;
import com.ziad.repositories.ElementRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.HistoryRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.services.interfaces.ProfessorManagementInterface;

@Service
@Primary
public class ProfessorManagementService implements ProfessorManagementInterface {
	@Autowired
	private ProfessorRepository professorRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private HistoryRepository historyRepository;
	@Autowired
	private ProgramRepository programRepository;
	@Autowired
	private ElementRepository elementRepository;

	@Override
	public void createProfessor(String first_name, String last_name, String email) {
		User user = new User();
		user.setActive(1);
		user.setUsername(email);
		user.setPassword(passwordEncoder.encode(last_name.toLowerCase()));
		Professor professor = new Professor(last_name, first_name, email, user);
		user.addRole(AppRole.ROLE_PROFESSOR);
		professorRepository.save(professor);
		historyRepository
				.save(new History("Professor " + first_name + " " + last_name + " créé", new java.util.Date()));
	}

	@Override
	public void modifyProfessor(Long id_professor, String last_name, String first_name, String email)
			throws EntityNotFoundException {
		Professor professor = professorRepository.getOne(id_professor);
		professor.setProfessor_firstname(first_name);
		professor.setProfessor_name(last_name);
		professor.setEmail_professor(email);

		User user = professor.getUser();
		user.addRole(AppRole.ROLE_PROFESSOR);
		historyRepository
				.save(new History("Professor " + first_name + " " + last_name + " modifié", new java.util.Date()));
		professorRepository.save(professor);
	}

	@Override
	public List<Professor> listProfessors() throws DataNotFoundExceptions {
		List<Professor> professors = professorRepository.findAll();
		if (professors == null || professors.size() == 0)
			throw new DataNotFoundExceptions("La list des professors est empty");
		return professors;
	}

	@Override
	public Professor getProfessor(Long id) throws EntityNotFoundException {
		return professorRepository.getOne(id);
	}

	@Override
	public void deleteProfessor(Long id) throws EntityNotFoundException {
		Professor professor = professorRepository.getOne(id);
		historyRepository.save(new History(
				"Professor " + professor.getProfessor_firstname() + " " + professor.getProfessor_name() + " supprimé",
				new java.util.Date()));
		professorRepository.delete(professor);
	}

	@Override
	public void resetPassword(Long id) throws EntityNotFoundException {
		Professor professor = professorRepository.getOne(id);
		professor.getUser().setPassword(passwordEncoder.encode(professor.getProfessor_name().toLowerCase()));
	}

	@Override
	public List<Element> listElementsByProfessor(Long id) throws EntityNotFoundException, DataNotFoundExceptions {
		Professor professor = professorRepository.getOne(id);
		List<Element> elements = professor.getElements();
		if (elements.size() == 0)
			throw new DataNotFoundExceptions("La list des élements du professor " + professor.getProfessor_name()
					+ " " + professor.getProfessor_firstname() + " est empty");
		return elements;
	}

	@Override
	public void deleteElement(Long id_professor, Long id_element) throws EntityNotFoundException {
		Professor professor = professorRepository.getOne(id_professor);
		Element element = elementRepository.getOne(id_element);

		professor.getElements().remove(element);
		element.getProfessors().remove(professor);

		professorRepository.save(professor);
		elementRepository.save(element);

	}

	@Override
	public void addElement(Long id_professor, Long id_element) throws EntityNotFoundException {
		Professor professor = professorRepository.getOne(id_professor);
		Element element = elementRepository.getOne(id_element);

		professor.addElement(element);
		element.addProfessor(professor);

		professorRepository.save(professor);
		elementRepository.save(element);
	}

	@Override
	public HashMap<String, Object> listProgramsElements() throws DataNotFoundExceptions {
		List<Program> programs = programRepository.findAll();
		List<Element> elements = elementRepository.findAll();
		if (programs.size() == 0)
			throw new DataNotFoundExceptions("La list des programs est empty");
		if (elements.size() == 0)
			throw new DataNotFoundExceptions("La list des elements est empty");
		HashMap<String, Object> components = new HashMap<String, Object>();
		components.put(ATTRIBUTE_PROGRAMS, programs);
		components.put(ATTRIBUTE_ELEMENTS, elements);
		return components;
	}

	@Override
	public HashMap<String, Object> filterElement(Long id_program) {

		return null;
	}

}

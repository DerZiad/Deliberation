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
import com.ziad.models.Level;
import com.ziad.models.Program;
import com.ziad.models.CourseModule;
import com.ziad.models.Professor;
import com.ziad.models.Semester;
import com.ziad.models.User;
import com.ziad.repositories.ModuleRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.repositories.UserRepository;
import com.ziad.services.interfaces.EditProgramInterface;
import com.ziad.utilities.JSONConverter;

@Service
@Primary
public class EditProgramService implements EditProgramInterface {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private ProfessorRepository professorRepository;
	@Autowired
	private JSONConverter Converter;
	
	@Autowired
	private ModuleRepository moduleRepository;
	
	@Override
	public ArrayList<Object> loadListModuleByProgram() throws DataNotFoundExceptions {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		User user = userRepository.getUserByUsername(username);

		Professor professor = professorRepository.getProfessorByUser(user);

		ArrayList<Object> requirements = new ArrayList<Object>();

		/*
		 * Dumping list module de chaque program
		 **/
		List<CourseModule> modules = new ArrayList<CourseModule>();

		getModuleByPrograms(professor, modules);

		if (professor.getPrograms().size() == 0)
			throw new DataNotFoundExceptions("La list des programs est empty");

		if (modules.size() == 0)
			throw new DataNotFoundExceptions("La list des modules est empty");

		requirements.add(professor.getPrograms());
		requirements.add(Converter.convertCourseModule(modules));
		return requirements;
	}
	
	

	private void getModuleByPrograms(Professor professor, List<CourseModule> modules) {
		for (Program program : professor.getPrograms()) {
			for (Level level : program.getLevels()) {
				for (Semester semester : level.getSemesters()) {
					modules.addAll(semester.getModules());
				}
			}
		}
	}



	@Override
	public CourseModule getModuleById(Long idModule) throws EntityNotFoundException {
		return moduleRepository.getOne(idModule);
	}



	@Override
	public void updateModule(Long idModule, Double coefficient) throws EntityNotFoundException {
		CourseModule module = moduleRepository.getOne(idModule);
		module.setCoefficient(coefficient);
		moduleRepository.save(module);
	}

}

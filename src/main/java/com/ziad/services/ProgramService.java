package com.ziad.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.enums.AppRole;
import com.ziad.enums.SemesterType;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Institution;
import com.ziad.models.Level;
import com.ziad.models.Program;
import com.ziad.models.History;
import com.ziad.models.Professor;
import com.ziad.models.Semester;
import com.ziad.repositories.InstitutionRepository;
import com.ziad.repositories.LevelRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.HistoryRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.repositories.SemesterRepository;
import com.ziad.services.interfaces.ProgramInterface;

@Primary
@Service
public class ProgramService implements ProgramInterface {
	@Autowired
	private ProgramRepository programRepository;
	@Autowired
	private InstitutionRepository institutionRepository;
	@Autowired
	private LevelRepository levelRepository;
	@Autowired
	private SemesterRepository semesterRepository;
	@Autowired
	private HistoryRepository historyRepository;
	@Autowired
	private ProfessorRepository professorRepository;

	@Override
	public List<Institution> getInstitution() throws DataNotFoundExceptions {
		List<Institution> lists_institutions = institutionRepository.findAll();
		if (lists_institutions.size() == 0)
			throw new DataNotFoundExceptions("Les lists des établissements sont empty");
		return lists_institutions;
	}

	@Override
	public void createProgram(Long id_institution, String program_name, Long id_professor, Integer semester_number)
			throws EntityNotFoundException {
		Institution institution = institutionRepository.getOne(id_institution);
		Program program = new Program();
		program.setProgram_name(program_name);
		program.setInstitutions(institution);
		program = programRepository.save(program);
		if (id_professor != null) {
			Professor professor = professorRepository.getOne(id_professor);
			professor.addProgram(program);
			professor.getUser().addRole(AppRole.ROLE_PROGRAM_HEAD);
			professorRepository.save(professor);
			program.setProgram_head(professor);
		}

		int years = (int) (semester_number / 2) + semester_number % 2;
		int order = 0;
		for (int i = 1; i <= years; i++) {
			Level level = new Level((i == 1) ? "1 ère Année" : i + " ème Année", false, 10d, program);
			Semester semester1 = new Semester(10d, "Semester " + ++order, level, SemesterType.WINTER, order);
			Semester semester2 = new Semester(10d, "Semester " + ++order, level, SemesterType.SPRING, order);
			levelRepository.save(level);
			semesterRepository.save(semester1);
			if (i != years || (i == years && semester_number % 2 == 0))
				semesterRepository.save(semester2);
		}
		historyRepository.save(new History("program " + program_name + " créée", new Date()));

	}

	@Override
	public List<Program> getProgramList() throws DataNotFoundExceptions {
		List<Program> lists_programs = programRepository.findAll();
		if (lists_programs.size() == 0)
			throw new DataNotFoundExceptions("La list des filière est empty");
		return lists_programs;
	}

	@Override
	public Program getProgramProfile(ModelAndView model, Long id) throws EntityNotFoundException,DataNotFoundExceptions {
		Program program = programRepository.getOne(id);
		model.addObject("program", program);
		List<Institution> institutions = institutionRepository.findAll();
		if (institutions.size() == 0)
			throw new DataNotFoundExceptions("La list des établissement est empty");
		model.addObject("institutions", institutions);
		List<Semester> semesters = new ArrayList<Semester>();
		for (Level level : program.getLevels()) {
			for (Semester semester : level.getSemesters()) {
				semesters.add(semester);
			}
		}

		model.addObject("semester_number", (semesters == null) ? 0 : semesters.size());
		model.addObject("institution_program", program.getInstitution().getId_institution());
		return program;
	}

	@Override
	public void modifyProgramProfile(Long id_program, String name, Long institution_id, Integer semester_number)
			throws EntityNotFoundException {
		Program program = programRepository.getOne(id_program);
		List<Semester> old_semesters = semesterRepository.getSemestersByProgram(program);
		int old_semester_num = (old_semesters == null) ? 0 : old_semesters.size();
		historyRepository.save(new History("program " + program.getProgram_name() + " modifié en " + name
				+ ", number de semester changé de " + old_semester_num + " en " + semester_number, new Date()));
		program.setProgram_name(name);
		Institution institution = institutionRepository.getOne(institution_id);
		if (institution != null)
			program.setInstitutions(institution);
		program = programRepository.save(program);
		List<Level> levels = program.getLevels();
		List<Semester> semesters = semesterRepository.getSemestersByProgram(program);
		if (old_semester_num != semester_number)
			if (levels != null) {
				for (Semester semester : semesters) {
					semesterRepository.delete(semester);
				}
			}
		if (old_semester_num != semester_number)
			if (levels != null) {
				for (Level level : levels) {

					levelRepository.delete(level);
				}
			}
		long years = (long) (semester_number / 2) + semester_number % 2;
		if (old_semester_num != semester_number)
			for (int i = 1; i <= years; i++) {
				Level level = new Level((i == 1) ? "1 ère Année" : i + " ème Année", false, 10d, program);
				Semester semester1 = new Semester(10d, "Semester " + i, level, SemesterType.WINTER, 1);
				Semester semester2 = new Semester(10d, "Semester " + (2 * i), level, SemesterType.SPRING, 2);
				level.addSemester(semester1);
				level.addSemester(semester2);
				levelRepository.save(level);
				semesterRepository.save(semester1);
				if (i != years || (i == years && semester_number % 2 == 0))
					semesterRepository.save(semester2);
			}
	}

	@Override
	public void deleteProgram(Long id) throws EntityNotFoundException {
		Program program = programRepository.getOne(id);
		String name = program.getProgram_name();
		historyRepository.save(new History("program " + name + " supprimée", new Date()));
		programRepository.delete(program);
	}

	@Override
	public List<Professor> listProgramHead() throws DataNotFoundExceptions {
		return professorRepository.findAll();
	}

}

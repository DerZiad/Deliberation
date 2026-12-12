package com.ziad.services;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Level;
import com.ziad.models.Program;
import com.ziad.repositories.LevelRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.services.interfaces.LevelInterface;

@Service
@Primary
public class LevelService implements LevelInterface{
	@Autowired
	private LevelRepository levelRepository;
	
	@Autowired
	private ProgramRepository programRepository;
	
	@Override
	public Level getLevel(Long idLevel) throws EntityNotFoundException {
		Level level = levelRepository.getOne(idLevel);
		return level;
	}
	
	@Override
	public void modifyLevel(Long idLevel,String levelName,Double validation) throws EntityNotFoundException{
		Level level = levelRepository.getOne(idLevel);
		level.setValidation(validation);
		level.setLevel_label(levelName);
		levelRepository.save(level);
	}

	@Override
	public void deleteLevel(Long id_level) throws EntityNotFoundException {
		levelRepository.deleteById(id_level);
	}
	
	@Override
	public Program listLevels(Long id_program) throws DataNotFoundExceptions, EntityNotFoundException {
		Program program = programRepository.getOne(id_program);
		return program;
	}

	@Override
	public Program graduateLevels(Long id_level,Integer action) throws EntityNotFoundException {
		Level level = levelRepository.getOne(id_level);
		level.setGraduating(action == 1);
		levelRepository.save(level);
		return level.getProgram();
	}

	@Override
	public Program getPageCreateLevel(Long idProgram) throws EntityNotFoundException {
		return programRepository.getOne(idProgram);
	}

	@Override
	public void createLevel(Long id_program, String level_label, Double validation,Integer graduation) throws EntityNotFoundException {
		Program program = programRepository.getOne(id_program);
		
		Level level = new Level();
		level.setLevel_label(level_label);
		level.setProgram(program);
		level.setValidation(validation);
		level.setGraduating(graduation != null);
		
		levelRepository.save(level);
		
	}
}

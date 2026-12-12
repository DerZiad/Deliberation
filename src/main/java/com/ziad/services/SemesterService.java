package com.ziad.services;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Level;
import com.ziad.models.Program;
import com.ziad.models.Semester;
import com.ziad.repositories.LevelRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.SemesterRepository;
import com.ziad.services.interfaces.SemesterInterface;

@Service
@Primary
public class SemesterService implements SemesterInterface{

	@Autowired
	private ProgramRepository programRepository;
	
	@Autowired
	private LevelRepository levelRepository;
	
	@Autowired
	private SemesterRepository semesterRepository;
	
	@Override
	public List<Object> getPageCreateSemester(Long idProgram) throws DataNotFoundExceptions {
		
		Program program = programRepository.getOne(idProgram);
		ArrayList<Object> lists = new ArrayList<Object>();
		lists.add(program);
		return lists;
	}

	@Override
	public void removeSemester(Long idSemester) throws EntityNotFoundException {
		semesterRepository.deleteById(idSemester);	
	}

	@Override
	public Semester getPageEditSemester(Long idSemester) throws EntityNotFoundException {
		return semesterRepository.getOne(idSemester);
	}

	@Override
	public void modifySemester(Long idSemester, String semester_Label, Double validation, Long idLevel)
			throws EntityNotFoundException {
		Semester semester = semesterRepository.getOne(idSemester);
		Level level = levelRepository.getOne(idLevel);
		semester.setSemester_label(semester_Label);
		semester.setValidation(validation);
		semester.setLevel(level);
		if(!level.getSemesters().contains(semester))
			level.addSemester(semester);
		levelRepository.save(level);
		
	}

	@Override
	public void createSemester(Long idLevel, String semester_Label, Double validation)
			throws EntityNotFoundException {
		Level level = levelRepository.getOne(idLevel);
		List<Semester> semesters = level.getSemesters();
		Collections.sort(semesters,new Comparator<Semester>() {

			@Override
			public int compare(Semester o1, Semester o2) {
				Integer om1 = o1.getOrder();
				Integer om2 = o2.getOrder();
				return om1.compareTo(om2);
			}
			
		});
		
		Semester semester = new Semester(validation, semester_Label, level, null, semesters.get(semesters.size() - 1).getOrder() + 1);
		level.addSemester(semester);
		levelRepository.save(level);
	}

	
	
}

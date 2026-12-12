package com.ziad.support;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ziad.models.AcademicYear;
import com.ziad.models.CourseModule;
import com.ziad.models.Element;
import com.ziad.models.Program;
import com.ziad.models.Semester;
import com.ziad.models.Student;
import com.ziad.repositories.ModuleRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.SemesterRepository;
import com.ziad.repositories.StudentRepository;
import com.ziad.utilities.Algorithms;

/** Finds the records of the demo data set by their business names. */
@Component
public class DemoData {

	public static final String ADMIN = "admin";
	public static final String ADMIN_PASSWORD = "admin123";
	/** Head of the Computer Science program and of the Introduction to Programming module. */
	public static final String ALICE = "alice.martin@deliberation.local";
	/** Head of the Discrete Mathematics module. */
	public static final String MICHAEL = "michael.lee@deliberation.local";
	public static final String EMMA = "emma.wilson@student.local";

	@Autowired
	private ProgramRepository programRepository;
	@Autowired
	private SemesterRepository semesterRepository;
	@Autowired
	private ModuleRepository moduleRepository;
	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private Algorithms algorithms;

	public Program computerScience() {
		return programRepository.findAll().stream().filter(p -> "Computer Science".equals(p.getProgram_name()))
				.findFirst().orElseThrow();
	}

	/** Semesters of Computer Science, in order. */
	public List<Semester> semesters() {
		return semesterRepository.getSemesterOrderProgram(computerScience()).stream()
				.sorted(Comparator.comparingInt(Semester::getOrder)).collect(Collectors.toList());
	}

	public Semester semester(int order) {
		return semesters().get(order - 1);
	}

	public CourseModule module(String label) {
		return moduleRepository.findAll().stream().filter(m -> label.equals(m.getModule_label())).findFirst()
				.orElseThrow();
	}

	public Element element(String label) {
		return moduleRepository.findAll().stream().flatMap(m -> m.getElements().stream())
				.filter(e -> label.equals(e.getElement_label())).findFirst().orElseThrow();
	}

	public Student student(String lastName) {
		return studentRepository.findAll().stream().filter(s -> lastName.equals(s.getLast_name_fr())).findFirst()
				.orElseThrow();
	}

	public AcademicYear year() {
		return algorithms.grabCurrentAcademicYear();
	}
}

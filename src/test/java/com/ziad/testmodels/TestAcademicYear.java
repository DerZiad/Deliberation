package com.ziad.testmodels;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import com.ziad.enums.DeliberationType;
import com.ziad.models.AcademicYear;
import com.ziad.models.Deliberation;
import com.ziad.models.Level;
import com.ziad.models.Student;
import com.ziad.models.AdministrativeEnrollment;
import com.ziad.models.CourseModule;
import com.ziad.models.ModuleGrade;
import com.ziad.models.Professor;
import com.ziad.models.compositeid.ComposedModuleGrade;
import com.ziad.repositories.AcademicYearRepository;
import com.ziad.repositories.DeliberationRepository;
import com.ziad.repositories.LevelRepository;
import com.ziad.repositories.StudentRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.AdministrativeEnrollmentRepository;
import com.ziad.repositories.ModuleRepository;
import com.ziad.repositories.ModuleGradesRepository;
import com.ziad.repositories.ProfessorRepository;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application.properties")
public class TestAcademicYear {
	@Autowired
	private MockMvc mvc;

	@Autowired
	private ProgramRepository programRepository;
	
	@Autowired
	private DeliberationRepository deliberationRepository;
	
	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private ModuleRepository moduleRepository;

	@Autowired
	private AcademicYearRepository academic_year_repository;

	@Autowired
	private ModuleGradesRepository moduleGradeRepository;

	@Autowired
	private AcademicYearRepository academicYear;
	
	@Autowired
	private AdministrativeEnrollmentRepository administrativeEnrollmentRepo;

	@Test
	public void testCff() {

	}
/*
	@Test
	public void test_academic_year() throws Exception {
		List<Level> levels = programRepository.findAll().get(0).getLevels();
		assertEquals(levels.size(), 3);

	}

	@Test
	public void CreationModuleGrade() {
		List<Student> students = studentRepository.findAll();
		List<CourseModule> modules = moduleRepository.findAll();
		moduleGradeRepository.deleteAll();
		AcademicYear year = academicYear.findAll().get(0);
		
		for (CourseModule courseModule : modules) {
			Deliberation deliberation = new Deliberation(DeliberationType.REGULAR.name(), null, null, null, null);
			for (Student student : students) {
				ModuleGrade grade = new ModuleGrade(new ComposedModuleGrade(courseModule, student), 18d, deliberation,year);
				deliberation.addModuleGrade(grade);
			}
			deliberationRepository.save(deliberation);
			
		}
	}
	
	@Test
	public void deleteAdministrativeEnrollment() {
		List<AdministrativeEnrollment> list = administrativeEnrollmentRepo.findAll();
		
		AdministrativeEnrollment ia = list.get(0);
		administrativeEnrollmentRepo.deleteAdministrativeEnrollment(ia.getProgram(), ia.getStudent());
		List<AdministrativeEnrollment> lists = administrativeEnrollmentRepo.findAll();
		assertEquals(lists.size(), list.size() - 1);
		
	}*/
}

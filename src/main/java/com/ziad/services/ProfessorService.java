package com.ziad.services;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ziad.enums.GradeType;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.AcademicYear;
import com.ziad.models.Element;
import com.ziad.models.Student;
import com.ziad.models.PedagogicalEnrollment;
import com.ziad.models.Professor;
import com.ziad.models.User;
import com.ziad.repositories.AcademicYearRepository;
import com.ziad.repositories.ElementRepository;
import com.ziad.repositories.PedagogicalEnrollmentRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.repositories.UserRepository;
import com.ziad.services.interfaces.ProfessorInterface;
import com.ziad.utilities.Algorithms;
import com.ziad.utilities.ExcelExport;
import com.ziad.utilities.JSONConverter;

@Service
@Primary
public class ProfessorService implements ProfessorInterface {
	
	
	
	@Autowired
	private AcademicYearRepository academicYearRepository;
	@Autowired
	private ElementRepository elementRepository;
	@Autowired
	private PedagogicalEnrollmentRepository pedagogicalEnrollmentRepository;
	@Autowired
	private JSONConverter converter;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private ProfessorRepository professorRepository;

	private ExcelExport generator_excel;
	
	@Autowired
	private Algorithms algorithmRepository;
	
	public List<Element> listElements() throws DataNotFoundExceptions {
		/**
		 * Recuperer l'user
		 **/
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String currentUserName = authentication.getName();
		User user = userRepository.getUserByUsername(currentUserName);
		Professor professor = professorRepository.getProfessorByUser(user);

		List<Element> elements = elementRepository.findAll();

		elements = elements.stream().filter(e -> e.getProfessors().contains(professor)).collect(Collectors.toList());
		if (elements.size() == 0)
			throw new DataNotFoundExceptions("Vous n'avez pas encore une list des élements");
		return elements;
	}

	public ArrayList<Object> listStudents(Long id_element) throws DataNotFoundExceptions, EntityNotFoundException {
		AcademicYear yearCurrent = algorithmRepository.grabCurrentAcademicYear();
		
		Element element = elementRepository.getOne(id_element);
		List<PedagogicalEnrollment> pedagogical_enrollments = pedagogicalEnrollmentRepository
				.getEnrollmentPedagogicalByElementAndAcademicYear(element,yearCurrent);
		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(pedagogical_enrollments);
		requirements.add(yearCurrent);
		requirements.add(element);
		return requirements;
	}

	@Override
	public void generateExcel(Long id_element, Long id_year, HttpServletResponse response,String gradeType)
			throws EntityNotFoundException, IOException {
		Element element = elementRepository.getOne(id_element);
		AcademicYear year = academicYearRepository.getOne(id_year);
		List<Student> students = pedagogicalEnrollmentRepository.getStudentsByElementAndAcademicYear(element,
				year);
		GradeType grade = null;
		if(gradeType.equals(GradeType.EXAM_REGULAR.name())) {
			grade = GradeType.EXAM_REGULAR;
		}else {
			grade = GradeType.EXAM_RETAKE;
		}
		
		
		generator_excel = new ExcelExport(students);
		generator_excel.export(response,grade);

	}

}

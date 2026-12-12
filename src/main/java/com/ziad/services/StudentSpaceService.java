package com.ziad.services;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.lowagie.text.DocumentException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.AcademicYear;
import com.ziad.models.Deliberation;
import com.ziad.models.Student;
import com.ziad.models.PedagogicalEnrollment;
import com.ziad.models.CourseModule;
import com.ziad.models.ModuleGrade;
import com.ziad.models.SemesterGrade;
import com.ziad.models.Semester;
import com.ziad.models.User;
import com.ziad.models.compositeid.ComposedModuleGrade;
import com.ziad.models.compositeid.ComposedSemesterGrade;
import com.ziad.repositories.AcademicYearRepository;
import com.ziad.repositories.StudentRepository;
import com.ziad.repositories.PedagogicalEnrollmentRepository;
import com.ziad.repositories.ModuleGradesRepository;
import com.ziad.repositories.SemesterGradesRepository;
import com.ziad.repositories.SemesterRepository;
import com.ziad.repositories.UserRepository;
import com.ziad.services.interfaces.StudentSpaceInterface;
import com.ziad.utilities.Algorithms;
import com.ziad.utilities.PDFExport;

@Service
@Primary
public class StudentSpaceService implements StudentSpaceInterface {

	@Autowired
	public UserRepository userRepository;
	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private PedagogicalEnrollmentRepository pedagogicalEnrollmentRepository;
	@Autowired
	private SemesterGradesRepository semesterGradeRepository;
	@Autowired
	private SemesterRepository semesterRepository;
	@Autowired
	private ModuleGradesRepository moduleGradesRepository;
	@Autowired
	private AcademicYearRepository academicYearRepository;
	@Autowired
	private Algorithms algorithms;

	/** Uses the given academic year, or the current one when none is given. */
	private AcademicYear resolveAcademicYear(Long idAcademicYear) {
		if (idAcademicYear == null) {
			return algorithms.grabCurrentAcademicYear();
		}
		return academicYearRepository.getOne(idAcademicYear);
	}

	@Override
	public List<Semester> listSemesters() throws DataNotFoundExceptions {
		Student student = getSessionStudent();
		List<PedagogicalEnrollment> pedagogicalEnrollments = pedagogicalEnrollmentRepository
				.getEnrollmentsPedagogicalByStudent(student);
		ArrayList<Semester> semesters = new ArrayList<Semester>();

		for (PedagogicalEnrollment pedagogicalEnrollment : pedagogicalEnrollments) {
			if (!semesters.contains(pedagogicalEnrollment.getElement().getModule().getSemester())) {
				semesters.add(pedagogicalEnrollment.getElement().getModule().getSemester());
			}
		}

		return semesters;
	}

	@Override
	public List<Object> getGrades(Long idSemester,Long idAcademicYear) throws EntityNotFoundException {
		Student student = getSessionStudent();
		Semester semester = semesterRepository.getOne(idSemester);
		AcademicYear year = resolveAcademicYear(idAcademicYear);
		SemesterGrade grade = semesterGradeRepository.findById(new ComposedSemesterGrade(semester, student, year))
				.orElse(null);

		ArrayList<ModuleGrade> moduleGrades = new ArrayList<ModuleGrade>();

		for (CourseModule module : semester.getModules()) {
			try {

				Optional<ModuleGrade> moduleGrade = moduleGradesRepository
						.findById(new ComposedModuleGrade(module, student,year));
				ModuleGrade moduleGradeOpt = moduleGrade.get();
				moduleGrades.add(moduleGradeOpt);
			} catch (NoSuchElementException e) {
				// No grade recorded yet for this module
			}
		}

		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(grade);
		requirements.add(moduleGrades);
		return requirements;
	}

	private Student getSessionStudent() {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		User user = userRepository.getUserByUsername(username);
		return studentRepository.getStudentByUser(user);
	}

	@Override
	public List<Semester> getEnrollmentPage() throws DataNotFoundExceptions {
		Student student = getSessionStudent();
		List<Semester> semesters = filterSemester(pedagogicalEnrollmentRepository.getSemestersByStudent(student));
		return semesters;
	}

	private List<Semester> filterSemester(List<Semester> semesters) {
		List<Semester> semesterFiltered = new ArrayList<Semester>();
		for (Semester sem : semesters) {
			if (!semesterFiltered.contains(sem)) {
				semesterFiltered.add(sem);
			}
		}
		return semesterFiltered;
	}

	@Override
	public void generateEnrollmentCertificate(Long idSemester, HttpServletResponse response)
			throws EntityNotFoundException, DocumentException, IOException {
		Semester semester = semesterRepository.getOne(idSemester);
		PDFExport pdf = new PDFExport(response, "EnrollmentCertificate");
		pdf.generateEnrollmentCertificate(semester, getSessionStudent());
		pdf.closeDocument();
	}

	@Override
	public void generateTranscript(Long idSemester,Long idAcademicYear, HttpServletResponse response)
			throws DocumentException, IOException {
		AcademicYear year = resolveAcademicYear(idAcademicYear);
		Semester semester = semesterRepository.getOne(idSemester);
		Student student = getSessionStudent();
		SemesterGrade semesterGrade = semesterGradeRepository
				.findById(new ComposedSemesterGrade(semester, student, year)).orElse(null);
		PDFExport pdf = new PDFExport(response, "Transcript");
		pdf.generateStudentTranscript(semester, student, moduleGradesRepository, year, semesterGrade);
		pdf.closeDocument();
	}

}

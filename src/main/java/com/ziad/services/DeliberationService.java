package com.ziad.services;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.lowagie.text.DocumentException;
import com.ziad.enums.DeliberationType;
import com.ziad.enums.GradeType;
import com.ziad.exceptions.CSVReaderOException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.exceptions.DeliberationElementNotAllowed;
import com.ziad.exceptions.DeliberationLevelNotAllowed;
import com.ziad.exceptions.DeliberationModuleNotAllowed;
import com.ziad.exceptions.DeliberationSemesterNotAllowed;
import com.ziad.exceptions.InvalidCredentials;
import com.ziad.models.AcademicYear;
import com.ziad.models.Deliberation;
import com.ziad.models.Element;
import com.ziad.models.Level;
import com.ziad.models.Student;
import com.ziad.models.Program;
import com.ziad.models.PedagogicalEnrollment;
import com.ziad.models.CourseModule;
import com.ziad.models.Grade;
import com.ziad.models.ElementGrade;
import com.ziad.models.LevelGrade;
import com.ziad.models.ModuleGrade;
import com.ziad.models.Professor;
import com.ziad.models.Semester;
import com.ziad.models.User;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;
import com.ziad.repositories.AcademicYearRepository;
import com.ziad.repositories.DeliberationRepository;
import com.ziad.repositories.ElementRepository;
import com.ziad.repositories.LevelRepository;
import com.ziad.repositories.StudentRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.PedagogicalEnrollmentRepository;
import com.ziad.repositories.ModuleRepository;
import com.ziad.repositories.ElementGradeRepository;
import com.ziad.repositories.ModuleGradesRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.repositories.SemesterRepository;
import com.ziad.repositories.UserRepository;
import com.ziad.services.interfaces.DeliberationInterface;
import com.ziad.utilities.Algorithms;
import com.ziad.utilities.ExcelExport;
import com.ziad.utilities.ExcelReader;
import com.ziad.utilities.JSONConverter;
import com.ziad.utilities.PDFExport;

@Service
@Primary
public class DeliberationService implements DeliberationInterface {

	@Autowired
	private LevelRepository levelRepository;

	@Autowired
	private ModuleRepository moduleRepository;

	@Autowired
	private SemesterRepository semesterRepository;

	@Autowired
	private ProgramRepository programRepository;

	@Autowired
	private AcademicYearRepository academicYearRepository;

	@Autowired
	private DeliberationRepository deliberationRepository;

	@Autowired
	private Algorithm algorithm;

	@Autowired
	private ProfessorRepository professorRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private ModuleGradesRepository moduleGradeRepository;

	@Autowired
	private JSONConverter converter;

	@Autowired
	private ElementRepository elementRepository;

	@Autowired
	private PedagogicalEnrollmentRepository pedagogicalEnrollmentRepository;

	@Autowired
	private ExcelReader reader;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private ElementGradeRepository elementGradeRepository;

	private ExcelExport generator_excel;

	@Autowired
	private Algorithms algorithmRepository;

	private static final String ATTRIBUTE_PARENT_CLASS = "mero";

	public void generateExcel(Long id_element, Long id_year, HttpServletResponse response)
			throws EntityNotFoundException, IOException {
		Element element = elementRepository.getOne(id_element);
		AcademicYear year = academicYearRepository.getOne(id_year);
		List<Student> students = pedagogicalEnrollmentRepository.getStudentsByElementAndAcademicYear(element,
				year);

		generator_excel = new ExcelExport(students);
		generator_excel.export(response, GradeType.EXAM_REGULAR);

	}

	private void readExcelRegular(AcademicYear year, Element element, MultipartFile file,
			Double coefficientControl, Double coefficientTp, Double coefficientExam)
			throws DataNotFoundExceptions, EntityNotFoundException, IOException, CSVReaderOException, InvalidCredentials {
		// Exception
		InvalidCredentials credentials = new InvalidCredentials();

		List<ElementGrade> elementGrades = new ArrayList<ElementGrade>();

		Iterator<Row> rows = reader.readAdministrativeEnrollment(file);
		rows.next();
		int cmp = 1;
		while (rows.hasNext()) {
			try {

				Row row = rows.next();
				String massar = row.getCell(0).getStringCellValue();
				String name = row.getCell(1).getStringCellValue();
				String firstname = row.getCell(2).getStringCellValue();
				Double gradeControl = null;
				try {
					gradeControl = row.getCell(3).getNumericCellValue();
				} catch (Exception e) {
					gradeControl = 0d;
				}

				Double gradeTp = null;
				try {
					gradeTp = row.getCell(4).getNumericCellValue();
				} catch (Exception e) {
					gradeTp = 0d;
				}

				Double gradeExam = null;
				boolean absent = false;
				try {
					gradeExam = row.getCell(5).getNumericCellValue();
				} catch (Exception e) {
					gradeExam = 0d;
					absent = true;
				}

				List<Student> student = studentRepository.listStudentByMassarNameFirstname(massar, name, firstname);
				if (student.size() != 1) {
					credentials.addError("Error " + cmp,
							"l'student " + massar + " " + name + " " + firstname + " est introuvable");

				} else {
					ElementGrade elementGrade = elementGradeRepository
							.getOne(new ComposedPedagogicalEnrollment(student.get(0), element, year));
					Grade gradeControlObj = new Grade(gradeControl, coefficientControl, GradeType.CONTROL, elementGrade);
					Grade gradeTpObj = new Grade(gradeTp, coefficientTp, GradeType.TP, elementGrade);
					Grade gradeExamObj = new Grade(gradeExam, coefficientExam, GradeType.EXAM_REGULAR, elementGrade);
					elementGrade.addGrade(gradeExamObj);
					elementGrade.addGrade(gradeControlObj);
					elementGrade.addGrade(gradeTpObj);
					elementGrade.setAbsent(absent);
					elementGrades.add(elementGrade);
				}

				cmp++;
			} catch (Exception e) {
				credentials.addError("Error " + cmp, " il se trouve une error dans la ligne " + cmp);
			}

		}
		if (credentials.allow()) {
			elementGradeRepository.saveAll(elementGrades);
		} else {
			throw credentials;
		}

	}

	private void readExcelRetake(AcademicYear year, Element element, MultipartFile file, Double coefficientExam)
			throws CSVReaderOException, IOException, InvalidCredentials {
		// Exception
		InvalidCredentials credentials = new InvalidCredentials();
		List<ElementGrade> elementGrades = new ArrayList<ElementGrade>();

		Iterator<Row> rows = reader.readAdministrativeEnrollment(file);
		rows.next();
		int cmp = 1;
		while (rows.hasNext()) {
			try {

				Row row = rows.next();
				String massar = row.getCell(0).getStringCellValue();
				String name = row.getCell(1).getStringCellValue();
				String firstname = row.getCell(2).getStringCellValue();
				Double gradeExam = null;
				boolean absent = false;
				try {
					gradeExam = row.getCell(3).getNumericCellValue();

				} catch (Exception e) {
					gradeExam = 0d;
					absent = true;
				}

				List<Student> student = studentRepository.listStudentByMassarNameFirstname(massar, name, firstname);
				if (student.size() != 1) {
					credentials.addError("Error " + cmp,
							"l'student " + massar + " " + name + " " + firstname + " est introuvable");

				} else {
					ElementGrade elementGrade = elementGradeRepository
							.getOne(new ComposedPedagogicalEnrollment(student.get(0), element, year));
					Grade gradeExamObj = new Grade(gradeExam, coefficientExam, GradeType.EXAM_RETAKE, elementGrade);
					elementGrade.addGrade(gradeExamObj);
					elementGrade.setAbsent(absent);
					elementGrades.add(elementGrade);
				}

				cmp++;
			} catch (Exception e) {
				credentials.addError("Error " + cmp, " il se trouve une error dans la ligne " + cmp);
			}

		}
		if (credentials.allow()) {
			elementGradeRepository.saveAll(elementGrades);
		} else {
			throw credentials;
		}
	}

	public Deliberation deliberateElementRegular(Long idAcademicYear, Long id_element, MultipartFile file,
			Double coefficientControl, Double coefficientTp, Double coefficientExam)
			throws EntityNotFoundException, InvalidCredentials, DataNotFoundExceptions, IOException, CSVReaderOException {
		AcademicYear year = academicYearRepository.getOne(idAcademicYear);
		Element element = elementRepository.getOne(id_element);
		readExcelRegular(year, element, file, coefficientControl, coefficientTp, coefficientExam);
		return algorithm.deliberateElementRegular(element, year);
	}

	public Deliberation deliberateElementRetake(Long idDeliberation, MultipartFile file,
			Double coefficientExamRetake, Integer consideration)
			throws InvalidCredentials, CSVReaderOException, IOException {
		Deliberation deliberation = deliberationRepository.getOne(idDeliberation);
		AcademicYear year = deliberation.getAcademicYear();
		Element element = deliberation.getElement();

		readExcelRetake(deliberation.getAcademicYear(), element, file, coefficientExamRetake);

		return algorithm.deliberateElementRetake(element, year, consideration);
	}

	public Deliberation deliberateModule(Long idModule, Long idYear)
			throws DeliberationModuleNotAllowed, DeliberationElementNotAllowed {
		CourseModule module = moduleRepository.getOne(idModule);
		AcademicYear year = academicYearRepository.getOne(idYear);
		return algorithm.deliberateModule(module, year);
	}
	
	@Override
	public Deliberation deliberateSemester(Long idSemester, Long idYear) throws DeliberationSemesterNotAllowed {
		Semester semester = semesterRepository.getOne(idSemester);
		AcademicYear year = academicYearRepository.getOne(idYear);
		return algorithm.deliberateSemester(semester, year);
	}
	
	@Override
	public Deliberation deliberateLevel(Long idLevel, Long idYear) throws DeliberationLevelNotAllowed {
		Level level = levelRepository.getOne(idLevel);
		AcademicYear year = academicYearRepository.getOne(idYear);
		return algorithm.deliberateLevel(level, year);
	}

	@Override
	public ArrayList<Object> getRequirementPageDeliberationByElement(HttpServletRequest req)
			throws DataNotFoundExceptions, EntityNotFoundException {
		List<Program> programs = programRepository.findAll();
		AcademicYear academicYears = algorithmRepository.grabCurrentAcademicYear();
		List<Semester> semesters = semesterRepository.findAll();

		/**
		 * Verifier la connexion
		 **/
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userRepository.getUserByUsername(auth.getName());
		List<CourseModule> modules = null;

		if (user.isAdministrator()) {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../layout.jsp");
		} else {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../professor_space/layout-prof.jsp");
		}

		if (user.isAdministrator() || user.isProgramHead()) {
			modules = moduleRepository.findAll();
		} else {
			if (user.isModuleHead()) {
				Professor prof = professorRepository.getProfessorByUser(user);
				modules = prof.getModules();
			}
		}
		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(programs);
		requirements.add(academicYears);
		requirements.add(semesters);
		requirements.add(converter.convertCourseModule(modules));
		requirements.add(converter.convertSemester(semesterRepository.findAll()));
		requirements.add(converter.convertElements(elementRepository.findAll()));
		return requirements;
	}

	@Override
	public ArrayList<Object> getRequirementPageDeliberationByModule(HttpServletRequest req)
			throws DataNotFoundExceptions, EntityNotFoundException {
		List<Program> programs = programRepository.findAll();
		List<Semester> semesters = semesterRepository.findAll();

		/**
		 * Verifier la connexion
		 **/
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userRepository.getUserByUsername(auth.getName());
		List<CourseModule> modules = null;
		if (user.isAdministrator()) {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../layout.jsp");
		} else {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../professor_space/layout-prof.jsp");
		}
		if (user.isAdministrator() || user.isProgramHead()) {
			modules = moduleRepository.findAll();
		} else {
			if (user.isModuleHead()) {
				Professor prof = professorRepository.getProfessorByUser(user);
				modules = prof.getModules();
			}
		}
		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(programs);
		requirements.add(algorithmRepository.grabCurrentAcademicYear());
		requirements.add(semesters);
		requirements.add(converter.convertCourseModule(modules));
		requirements.add(converter.convertSemester(semesterRepository.findAll()));
		return requirements;
	}

	@Override
	public Deliberation fetchDeliberation(Long idDelib) throws EntityNotFoundException {
		return deliberationRepository.getOne(idDelib);
	}

	@Override
	public void generateExcel(HttpServletResponse response, Long idDeliberation, Integer retake)
			throws EntityNotFoundException, DocumentException, IOException {
		Deliberation deliberation = deliberationRepository.getOne(idDeliberation);
		List<ModuleGrade> grades = deliberation.getModuleGrades();
		if (retake != null) {
			grades = grades.stream().filter(n -> n.getState().equals(DeliberationType.RETAKE.name()))
					.collect(Collectors.toList());
		}
		PDFExport pdf = new PDFExport(response, "moduleGrades");
		pdf.generatePvModule(grades, deliberation.getModule());
		pdf.closeDocument();

	}

	@Override
	public void generateExcelLevel(HttpServletResponse response, Long idDeliberation)
			throws EntityNotFoundException, DocumentException, IOException {
		Deliberation deliberation = deliberationRepository.getOne(idDeliberation);
		List<LevelGrade> grades = deliberation.getLevelGrades();
		PDFExport pdf = new PDFExport(response, "levelGrades");
		pdf.generatePvLevel(grades, deliberation.getLevel());
		pdf.closeDocument();

	}

	@Override
	public List<Deliberation> listDeliberation(HttpServletRequest req) throws DataNotFoundExceptions {
		/**
		 * Verifier la connexion
		 **/
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userRepository.getUserByUsername(auth.getName());
		if (user.isAdministrator()) {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../layout.jsp");
		} else {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../professor_space/layout-prof.jsp");
		}

		List<Deliberation> lists = deliberationRepository.findAll();
		if (lists.size() == 0)
			throw new DataNotFoundExceptions();
		return lists;
	}

	@Override
	public ArrayList<Object> getRequirementPageDeliberationBySemester(HttpServletRequest req)
			throws DataNotFoundExceptions, EntityNotFoundException {

		/**
		 * Verifier la connexion
		 **/
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userRepository.getUserByUsername(auth.getName());
		List<Program> programs = new ArrayList<Program>();
		List<Semester> semesters = new ArrayList<Semester>();
		if (user.isAdministrator()) {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../layout.jsp");
			programs = programRepository.findAll();
			semesters = semesterRepository.findAll();
		} else {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../professor_space/layout-prof.jsp");
			Professor prof = professorRepository.getProfessorByUser(user);
			programs = prof.getPrograms();
			for (Program program : programs) {
				for (Level level : program.getLevels())
					semesters.addAll(level.getSemesters());
			}
		}

		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(programs);
		requirements.add(algorithmRepository.grabCurrentAcademicYear());
		requirements.add(semesters);
		JSONConverter converter = new JSONConverter();
		List<Semester> semestersNew = new ArrayList<Semester>();
		
		List<Semester> semester = semesterRepository.findAll();
		semester.stream().forEach((Semester s) -> semestersNew.add(new Semester(s)));
		requirements.add(converter.convertSemester(semestersNew));
		return requirements;
	}

	@Override
	public ArrayList<Object> getRequirementPageDeliberationByLevel(HttpServletRequest req)
			throws DataNotFoundExceptions, EntityNotFoundException {
		/**
		 * Verifier la connexion
		 **/
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userRepository.getUserByUsername(auth.getName());
		List<Program> programs = new ArrayList<Program>();
		List<Level> levels = new ArrayList<Level>();
		if (user.isAdministrator()) {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../layout.jsp");
			programs = programRepository.findAll();
			levels = levelRepository.findAll();
		} else {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../professor_space/layout-prof.jsp");
			Professor prof = professorRepository.getProfessorByUser(user);
			programs = prof.getPrograms();
			for (Program program : programs) {
				levels.addAll(program.getLevels());
			}
		}

		AcademicYear academicYear = algorithmRepository.grabCurrentAcademicYear();
		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(programs);
		requirements.add(academicYear);
		List<Level> levelsNew = new ArrayList<Level>();
		levels.stream().forEach((Level e) -> levelsNew.add(new Level(e)));
		requirements.add(levelsNew);
		requirements.add(converter.convertLevel(levelsNew));
		return requirements;
	}

	@Override
	public void generateUltimatePv(Long idDeliberation, HttpServletResponse response)
			throws EntityNotFoundException, DocumentException, IOException {
		Deliberation deliberation = deliberationRepository.getOne(idDeliberation);
		PDFExport pdf = new PDFExport(response, "PV");
		pdf.generateUltimatePv(deliberation.getSemester(), moduleGradeRepository, deliberation);
		pdf.closeDocument();
	}

	@Override
	public void saveExtendsLayout(HttpServletRequest req) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userRepository.getUserByUsername(auth.getName());
		if (user.isAdministrator()) {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../layout.jsp");
		} else {
			req.setAttribute(ATTRIBUTE_PARENT_CLASS, "../professor_space/layout-prof.jsp");
		}
	}

	@Override
	public String getStudents(Long idElement, Long idAcademicYear) {
		try {
			if (idElement == null || idAcademicYear == null)
				return "[]";

			AcademicYear year = academicYearRepository.getOne(idAcademicYear);
			Element element = elementRepository.getOne(idElement);

			List<PedagogicalEnrollment> students = pedagogicalEnrollmentRepository
					.getEnrollmentPedagogicalByElementAndAcademicYear(element, year);
			return converter.convertPedagogicalEnrollments(students);
		} catch (EntityNotFoundException e) {
			return "[]";
		}
	}

	@Override
	public void generateExcelRetake(Long idDeliberation, HttpServletResponse response)
			throws EntityNotFoundException, IOException {
		Deliberation deliberation = deliberationRepository.getOne(idDeliberation);
		Element element = deliberation.getElement();
		AcademicYear year = deliberation.getAcademicYear();
		List<ElementGrade> students = elementGradeRepository.getElementGradeYear(element, year);
		students = students.stream().filter(x -> !x.isValid() && !x.isAbsent()).collect(Collectors.toList());
		generator_excel = new ExcelExport(convertToStudents(students));
		generator_excel.export(response, GradeType.EXAM_RETAKE);

	}

	private List<Student> convertToStudents(List<ElementGrade> grades) {
		ArrayList<Student> students = new ArrayList<Student>();
		for (ElementGrade grade : grades) {
			students.add(grade.getStudent());
		}
		return students;
	}

	@Override
	public Deliberation generatePvDeliberationElement(Long idDeliberation, HttpServletResponse response)
			throws EntityNotFoundException, DataNotFoundExceptions, MalformedURLException, IOException,
			DocumentException {
		Deliberation deliberation = deliberationRepository.getOne(idDeliberation);
		PDFExport pdf = new PDFExport(response, "PvElement");
		pdf.generatePvElement(deliberation.getElementGrades(), deliberation.getElement());
		pdf.closeDocument();
		return deliberation;
	}

}

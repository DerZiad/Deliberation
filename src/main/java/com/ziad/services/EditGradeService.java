package com.ziad.services;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ziad.enums.GradeType;
import com.ziad.exceptions.CSVReaderOException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.AcademicYear;
import com.ziad.models.Element;
import com.ziad.models.ElementType;
import com.ziad.models.Level;
import com.ziad.models.Student;
import com.ziad.models.CourseModule;
import com.ziad.models.Grade;
import com.ziad.models.ElementGrade;
import com.ziad.models.LevelGrade;
import com.ziad.models.ModuleGrade;
import com.ziad.models.GradeNorm;
import com.ziad.models.SemesterGrade;
import com.ziad.models.Semester;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;
import com.ziad.models.compositeid.ComposedLevelGrade;
import com.ziad.models.compositeid.ComposedModuleGrade;
import com.ziad.models.compositeid.ComposedSemesterGrade;
import com.ziad.repositories.AcademicYearRepository;
import com.ziad.repositories.ElementRepository;
import com.ziad.repositories.LevelRepository;
import com.ziad.repositories.StudentRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.PedagogicalEnrollmentRepository;
import com.ziad.repositories.ModuleRepository;
import com.ziad.repositories.ElementGradeRepository;
import com.ziad.repositories.LevelGradesRepository;
import com.ziad.repositories.ModuleGradesRepository;
import com.ziad.repositories.SemesterGradesRepository;
import com.ziad.repositories.SemesterRepository;
import com.ziad.services.interfaces.EditGradeInterface;
import com.ziad.utilities.Algorithms;
import com.ziad.utilities.ExcelExport;
import com.ziad.utilities.ExcelReader;
import com.ziad.utilities.JSONConverter;

@Service
@Primary
public class EditGradeService implements EditGradeInterface {

	private JSONConverter converter;
	@Autowired
	private ModuleRepository moduleRepository;
	@Autowired
	private SemesterRepository semesterRepository;
	@Autowired
	private LevelRepository levelRepository;
	@Autowired
	private ElementRepository elementRepository;
	@Autowired
	private AcademicYearRepository academicYearRepository;
	@Autowired
	private ProgramRepository programRepository;
	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private ElementGradeRepository elementGradeRepository;
	@Autowired
	private ModuleGradesRepository moduleGradeRepository;
	@Autowired
	private SemesterGradesRepository semesterGradeRepository;
	@Autowired
	private LevelGradesRepository levelGradeRepository;
	@Autowired
	private PedagogicalEnrollmentRepository pedagogicalEnrollmentRepository;
	@Autowired
	private ExcelReader reader;
	@Autowired
	private Algorithms algo;
	
	
	@Override
	public ArrayList<Object> grabRequirements() throws DataNotFoundExceptions {
		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(programRepository.findAll());
		requirements.add(academicYearRepository.findAll());
		converter = new JSONConverter();
		requirements.add(converter.convertElements(elementRepository.findAll()));
		requirements.add(converter.convertCourseModule(moduleRepository.findAll()));
		requirements.add(converter.convertSemester(semesterRepository.findAll()));
		requirements.add(converter.convertLevel(levelRepository.findAll()));
		return requirements;
	}

	@Override
	public ArrayList<Object> grabRequirementsByFilter(Long idAcademicYear, Long idLevel, Long idModule, Long idElement,
			Long idSemester, String action) throws EntityNotFoundException, DataNotFoundExceptions {
		AcademicYear year = academicYearRepository.getOne(idAcademicYear);

		List<GradeNorm> elementGrades = new ArrayList<GradeNorm>();

		if (idElement != null) {
			Element element = elementRepository.getOne(idElement);
			List<ElementGrade> grades = elementGradeRepository.getElementGradeYear(element, year);
			elementGrades.addAll(grades);

		} else if (idModule != null) {
			CourseModule module = moduleRepository.getOne(idModule);
			List<ModuleGrade> grades = moduleGradeRepository.getModuleGradeYear(module, year);
			elementGrades.addAll(grades);
		} else if (idSemester != null) {
			Semester semester = semesterRepository.getOne(idSemester);
			List<SemesterGrade> grades = semesterGradeRepository.getSemesterGradeYear(semester, year);
			elementGrades.addAll(grades);
		} else {
			Level level = levelRepository.getOne(idLevel);
			List<LevelGrade> grades = levelGradeRepository.getLevelGradeYear(level, year);
			elementGrades.addAll(grades);
		}
		if (elementGrades.size() == 0)
			throw new DataNotFoundExceptions();

		if (action != null) {
			elementGrades = elementGrades.stream()
					.filter(x -> x.getGrade() < x.getValidation() && x.getGrade() >= x.getValidation())
					.collect(Collectors.toList());
		}
		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(elementGrades);
		return requirements;
	}


	@Override
	public GradeNorm editGrade(Long idStudent, Long idElement, Double grade, String type) throws EntityNotFoundException {
		Student student = studentRepository.getOne(idStudent);
		if (type.equals(ElementType.ELEMENT.name())) {
			ComposedPedagogicalEnrollment id = new ComposedPedagogicalEnrollment(student,
					elementRepository.getOne(idElement),algo.grabCurrentAcademicYear());
			ElementGrade elementGrade = elementGradeRepository.getOne(id);
			elementGrade.setGrade(grade);
			elementGrade.calculateState();
			elementGradeRepository.save(elementGrade);
			return elementGrade;
		} else if (type.equals(ElementType.MODULE.name())) {
			ComposedModuleGrade idComposed = new ComposedModuleGrade(moduleRepository.getOne(idElement), student,algo.grabCurrentAcademicYear());
			ModuleGrade moduleGrade = moduleGradeRepository.getOne(idComposed);
			moduleGrade.setGrade(grade);
			moduleGrade.calculateState();
			moduleGradeRepository.save(moduleGrade);
			return moduleGrade;
		} else if (type.equals(ElementType.SEMESTER.name())) {
			ComposedSemesterGrade idComposed = new ComposedSemesterGrade(semesterRepository.getOne(idElement), student,algo.grabCurrentAcademicYear());
			SemesterGrade semesterGrade = semesterGradeRepository.getOne(idComposed);
			semesterGrade.setGrade(grade);
			semesterGrade.calculateState();
			semesterGradeRepository.save(semesterGrade);
			return semesterGrade;
		} else {
			ComposedLevelGrade idComposed = new ComposedLevelGrade(levelRepository.getOne(idElement), student,algo.grabCurrentAcademicYear());
			LevelGrade levelGrade = levelGradeRepository.getOne(idComposed);
			levelGrade.setGrade(grade);
			levelGrade.calculateState();
			levelGradeRepository.save(levelGrade);
			return levelGrade;
		}
	}

	@Override
	public void downloadExcel(HttpServletResponse resp, Long idElement, Long idAcademicYear)
			throws DataNotFoundExceptions, IOException {
		Element element = elementRepository.getOne(idElement);
		AcademicYear year = academicYearRepository.getOne(idAcademicYear);
		List<Student> student = pedagogicalEnrollmentRepository.getStudentByElementAndAcademicYear(element,
				year);
		ExcelExport excel = new ExcelExport(student);
		excel.export(resp,GradeType.EXAM_REGULAR);
	}

	@Override
	public void readExcel(MultipartFile file, String type, Double coefficient)
			throws DataNotFoundExceptions, EntityNotFoundException, IOException, CSVReaderOException {
		Iterator<Row> rows = reader.readAdministrativeEnrollment(file);
		Row second = rows.next();
		Long id_element = (long) second.getCell(2).getNumericCellValue();
		Element element = elementRepository.getOne(id_element);
		rows.next();
		while (rows.hasNext()) {
			try {
				Row row = rows.next();
				String massar = row.getCell(0).getStringCellValue();
				String name = row.getCell(1).getStringCellValue();
				String firstname = row.getCell(2).getStringCellValue();
				Double grade = row.getCell(3).getNumericCellValue();
				List<Student> student = studentRepository.listStudentByMassarNameFirstname(massar, name, firstname);
				if (student.size() != 1)
					throw new DataNotFoundExceptions();
				GradeType grade_type = null;
				for (GradeType type_object : GradeType.values()) {
					if (type_object.name().equals(type))
						grade_type = type_object;
				}
				ElementGrade elementGrade = elementGradeRepository
						.getOne(new ComposedPedagogicalEnrollment(student.get(0), element,algo.grabCurrentAcademicYear()));
				Grade gradeS = new Grade(grade, coefficient, grade_type, elementGrade);
				elementGrade.addGrade(gradeS);
				elementGradeRepository.save(elementGrade);
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	@Override
	public GradeNorm getElementGrade(Long idStudent, Long idElement, String type) throws EntityNotFoundException {
		Student student = studentRepository.getOne(idStudent);
		if (type.equals(ElementType.ELEMENT.name())) {
			ComposedPedagogicalEnrollment id = new ComposedPedagogicalEnrollment(student,
					elementRepository.getOne(idElement),algo.grabCurrentAcademicYear());
			ElementGrade elementGrade = elementGradeRepository.getOne(id);
			return elementGrade;
		} else if (type.equals(ElementType.MODULE.name())) {
			ComposedModuleGrade idComposed = new ComposedModuleGrade(moduleRepository.getOne(idElement), student,algo.grabCurrentAcademicYear());
			ModuleGrade moduleGrade = moduleGradeRepository.getOne(idComposed);
			return moduleGrade;
		} else if (type.equals(ElementType.SEMESTER.name())) {
			ComposedSemesterGrade idComposed = new ComposedSemesterGrade(semesterRepository.getOne(idElement), student,algo.grabCurrentAcademicYear());
			return semesterGradeRepository.getOne(idComposed);
		} else {
			ComposedLevelGrade idComposed = new ComposedLevelGrade(levelRepository.getOne(idElement), student,algo.grabCurrentAcademicYear());
			return levelGradeRepository.getOne(idComposed);
		}
	}

}

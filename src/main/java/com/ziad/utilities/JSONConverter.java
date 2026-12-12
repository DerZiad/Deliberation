package com.ziad.utilities;

import java.util.List;

import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ziad.models.AcademicYear;
import com.ziad.models.Element;
import com.ziad.models.Institution;
import com.ziad.models.Level;
import com.ziad.models.Student;
import com.ziad.models.Program;
import com.ziad.models.OnlineRegistration;
import com.ziad.models.PedagogicalEnrollment;
import com.ziad.models.CourseModule;
import com.ziad.models.ElementGrade;
import com.ziad.models.LevelGrade;
import com.ziad.models.ModuleGrade;
import com.ziad.models.GradeNorm;
import com.ziad.models.SemesterGrade;
import com.ziad.models.Semester;
import com.ziad.utilities.adapter.AcademicYearAdapter;
import com.ziad.utilities.adapter.InstitutionAdapter;
import com.ziad.utilities.adapter.LevelAdapter;
import com.ziad.utilities.adapter.StudentAdapter;
import com.ziad.utilities.adapter.ProgramAdapter;
import com.ziad.utilities.adapter.OnlineRegistrationAdapter;
import com.ziad.utilities.adapter.PedagogicalEnrollmentAdapter;
import com.ziad.utilities.adapter.ModuleAdapter;
import com.ziad.utilities.adapter.NormalAdapt;
import com.ziad.utilities.adapter.ElementGradeAdapter;
import com.ziad.utilities.adapter.LevelGradesAdapter;
import com.ziad.utilities.adapter.ModuleGradesAdapter;
import com.ziad.utilities.adapter.SemesterGradesAdapter;
import com.ziad.utilities.adapter.SemesterAdapter;

@Service
public class JSONConverter{
	
	private GsonBuilder gsonBuilder;
	public JSONConverter() {
		gsonBuilder = new GsonBuilder();
	}
	
	public String convertCourseModule(List<CourseModule> modules) {
	    Gson gson = gsonBuilder.registerTypeAdapter(CourseModule.class, new ModuleAdapter()).create();
	    return gson.toJson(modules);
	}
	
	public String convertSemester(List<Semester> semesters) {
		Gson gson = gsonBuilder.registerTypeAdapter(Semester.class, new SemesterAdapter()).create();
	    return gson.toJson(semesters);
	}
	
	public String convertElements(List<Element> elements) {
		Gson gson = gsonBuilder.registerTypeAdapter(Element.class, new ElementAdapter()).create();
		return gson.toJson(elements);
	}
	
	public String convertAcademicYears(List<AcademicYear> years) {
		Gson gson = gsonBuilder.registerTypeAdapter(AcademicYear.class, new AcademicYearAdapter()).create();
		return gson.toJson(years);
	}
	
	public String convertPedagogicalEnrollments(List<PedagogicalEnrollment> enrollment_pedagogical) {
		Gson gson = gsonBuilder.registerTypeAdapter(PedagogicalEnrollment.class,new PedagogicalEnrollmentAdapter()).create();
		return gson.toJson(enrollment_pedagogical);
	}
	
	public String convertProgram(Program program) {
		Gson gson = gsonBuilder.registerTypeAdapter(Program.class, new ProgramAdapter()).create();
		return gson.toJson(program);
	}
	
	public String convertPrograms(List<Program> programs) {
		Gson gson = gsonBuilder.registerTypeAdapter(Program.class, new ProgramAdapter()).create();
		return gson.toJson(programs);
	}
	
	public String convertLevel(Level level) {
		Gson gson = gsonBuilder.registerTypeAdapter(Level.class, new LevelAdapter()).create();
		return gson.toJson(level);
	}
	
	public String convertLevel(List<Level> levels) {
		 Gson gson = gsonBuilder.registerTypeAdapter(Level.class, new LevelAdapter()).create();
		 return gson.toJson(levels);
	}
	
	public String convertOnlineRegistrations(List<OnlineRegistration> enrollments) {
		Gson gson = gsonBuilder.registerTypeAdapter(OnlineRegistration.class,new OnlineRegistrationAdapter()).create();
	    return gson.toJson(enrollments);
	}
	
	public String convertOnlineRegistrations(OnlineRegistration enrollment) {
		Gson gson = gsonBuilder.registerTypeAdapter(OnlineRegistration.class,new OnlineRegistrationAdapter()).create();
	    return gson.toJson(enrollment);
	}
	
	public String convertModuleGrades(ModuleGrade grade) {
		Gson gson = gsonBuilder.registerTypeAdapter(ModuleGrade.class,new ModuleGradesAdapter()).create();
		return gson.toJson(grade);
	}
	
	public String convertModuleGrades(List<ModuleGrade> grades) {
		Gson gson = gsonBuilder.registerTypeAdapter(ModuleGrade.class,new ModuleGradesAdapter()).create();
		return gson.toJson(grades);
	}
	
	public String convertLevelGrades(LevelGrade grade) {
		Gson gson = gsonBuilder.registerTypeAdapter(LevelGrade.class,new LevelGradesAdapter()).create();
		return gson.toJson(grade);
	}
	
	public String convertLevelGrades(List<LevelGrade> grades) {
		Gson gson = gsonBuilder.registerTypeAdapter(LevelGrade.class,new LevelGradesAdapter()).create();
		return gson.toJson(grades);
	}
	
	public String convertSemesterGrades(SemesterGrade grade) {
		Gson gson = gsonBuilder.registerTypeAdapter(SemesterGrade.class,new SemesterGradesAdapter()).create();
		return gson.toJson(grade);
	}
	
	public String convertSemesterGrades(List<SemesterGrade> grades) {
		Gson gson = gsonBuilder.registerTypeAdapter(SemesterGrade.class,new SemesterGradesAdapter()).create();
		return gson.toJson(grades);
	}
	
	public String convertElementGrades(List<ElementGrade> grades) {
		Gson gson = gsonBuilder.registerTypeAdapter(ElementGrade.class,new ElementGradeAdapter()).create();
		return gson.toJson(grades);
	}
	
	public String convertGradesNormal(GradeNorm grade) {
		Gson gson = gsonBuilder.registerTypeAdapter(GradeNorm.class,new NormalAdapt()).create();
		return gson.toJson(grade);
	}
	
	public String convertGradesNormal(List<GradeNorm> grades) {
		GsonBuilder gsonBuilder = new GsonBuilder();
		Gson gson = gsonBuilder.registerTypeAdapter(GradeNorm.class,new NormalAdapt()).create();
		return gson.toJson(grades);
	}
	
	public String convertStudents(List<Student> students) {
		GsonBuilder gsonBuilder = new GsonBuilder();
		Gson gson = gsonBuilder.registerTypeAdapter(Student.class,new StudentAdapter()).create();
		return gson.toJson(students);
	}
	
	public String convertInstitution(List<Institution> institutions) {
		GsonBuilder gsonBuilder = new GsonBuilder();
		Gson gson = gsonBuilder.registerTypeAdapter(Institution.class, new InstitutionAdapter()).create();
		return gson.toJson(institutions);
	}
}

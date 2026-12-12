package com.ziad.models;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "deliberation")
public class Deliberation {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long idDeliberation;

	private boolean delibered = false;

	@OneToOne(cascade = { CascadeType.DETACH })
	private AcademicYear academicYear;
	@OneToOne(cascade = { CascadeType.DETACH })
	@JoinColumn(nullable = true)
	private CourseModule module = null;
	@OneToOne(cascade = CascadeType.DETACH)
	@JoinColumn(nullable = true)
	private Semester semester = null;
	@OneToOne(cascade = CascadeType.DETACH)
	@JoinColumn(nullable = true)
	private Level level = null;

	@OneToOne(cascade = CascadeType.DETACH)
	@JoinColumn(nullable = true)
	private Element element = null;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "deliberation")
	private List<SemesterGrade> semesterGrades = new ArrayList<SemesterGrade>();
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "deliberation")
	private List<ModuleGrade> moduleGrades = new ArrayList<ModuleGrade>();
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "deliberation")
	private List<LevelGrade> levelGrades = new ArrayList<LevelGrade>();

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "deliberation")
	private List<ElementGrade> elementGrades = new ArrayList<ElementGrade>();

	public Deliberation() {

	}

	public Deliberation(boolean delibered, AcademicYear academicYear, CourseModule module, Semester semester,
			Level level, Element element, List<SemesterGrade> semesterGrades, List<ModuleGrade> moduleGrades,
			List<LevelGrade> levelGrades, List<ElementGrade> elementGrades) {
		super();
		this.delibered = delibered;
		this.academicYear = academicYear;
		this.module = module;
		this.semester = semester;
		this.level = level;
		this.element = element;
		this.semesterGrades = semesterGrades;
		this.moduleGrades = moduleGrades;
		this.levelGrades = levelGrades;
		this.elementGrades = elementGrades;
	}

	public Deliberation(Long idDeliberation, boolean delibered, AcademicYear academicYear, CourseModule module,
			Semester semester, Level level, Element element, List<SemesterGrade> semesterGrades,
			List<ModuleGrade> moduleGrades, List<LevelGrade> levelGrades, List<ElementGrade> elementGrades) {
		super();
		this.idDeliberation = idDeliberation;
		this.delibered = delibered;
		this.academicYear = academicYear;
		this.module = module;
		this.semester = semester;
		this.level = level;
		this.element = element;
		this.semesterGrades = semesterGrades;
		this.moduleGrades = moduleGrades;
		this.levelGrades = levelGrades;
		this.elementGrades = elementGrades;
	}

	public Long getIdDeliberation() {
		return idDeliberation;
	}

	public void setIdDeliberation(Long idDeliberation) {
		this.idDeliberation = idDeliberation;
	}

	public AcademicYear getAcademicYear() {
		return academicYear;
	}

	public void setAcademicYear(AcademicYear academicYear) {
		this.academicYear = academicYear;
	}

	public List<SemesterGrade> getSemesterGrades() {
		return semesterGrades;
	}

	public void setSemesterGrades(ArrayList<SemesterGrade> semesterGrades) {
		this.semesterGrades = semesterGrades;
	}

	public List<ModuleGrade> getModuleGrades() {
		return moduleGrades;
	}

	public void setModuleGrades(ArrayList<ModuleGrade> moduleGrades) {
		this.moduleGrades = moduleGrades;
	}

	public List<LevelGrade> getLevelGrades() {
		return levelGrades;
	}

	public void setLevelGrades(ArrayList<LevelGrade> levelGrades) {
		this.levelGrades = levelGrades;
	}

	public void addModuleGrade(ModuleGrade grade) {
		moduleGrades.add(grade);
	}

	public void addSemesterGrade(SemesterGrade grade) {
		semesterGrades.add(grade);
	}

	public void addLevelGrade(LevelGrade grade) {
		levelGrades.add(grade);
	}

	public boolean isDelibered() {
		return delibered;
	}

	public void setDelibered(boolean delibered) {
		this.delibered = delibered;
	}

	public CourseModule getModule() {
		return module;
	}

	public void setModule(CourseModule module) {
		this.module = module;
	}

	public Semester getSemester() {
		return semester;
	}

	public void setSemester(Semester semester) {
		this.semester = semester;
	}

	public Level getLevel() {
		return level;
	}

	public void setLevel(Level level) {
		this.level = level;
	}

	public void setSemesterGrades(List<SemesterGrade> semesterGrades) {
		this.semesterGrades = semesterGrades;
	}

	public void setModuleGrades(List<ModuleGrade> moduleGrades) {
		this.moduleGrades = moduleGrades;
	}

	public void setLevelGrades(List<LevelGrade> levelGrades) {
		this.levelGrades = levelGrades;
	}

	public Element getElement() {
		return element;
	}

	public void setElement(Element element) {
		this.element = element;
	}

	public List<ElementGrade> getElementGrades() {
		return elementGrades;
	}

	public void setElementGrades(List<ElementGrade> elementGrades) {
		this.elementGrades = elementGrades;
	}

	@Override
	public String toString() {
		String ch = "";
		for (ModuleGrade moduleGrade : moduleGrades) {
			ch = ch + moduleGrade.getState() + " : " + moduleGrade.getGrade();
		}

		return "Deliberation [idDeliberation=" + idDeliberation + ", academicYear=" + academicYear + ", module="
				+ module + ", semester=" + semester + ", level=" + level + ch + "]";

	}

}

package com.ziad.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "academicYear")
public class AcademicYear implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id_academic_year;

	@Column(name = "academic_year")
	private int academic_year;
	
	
	
	/**
	 * Relations
	 * 
	 */
	@OneToMany(cascade = {CascadeType.ALL},mappedBy="academic_year")
	private List<ElementGrade> elementGrades = new ArrayList<ElementGrade>();
	
	@OneToMany(cascade = {CascadeType.ALL},mappedBy="academicYear")
	private List<ModuleGrade> moduleGrades = new ArrayList<ModuleGrade>();
	
	@OneToMany(cascade = {CascadeType.ALL},mappedBy="academicYear")
	private List<SemesterGrade> semesterGrades = new ArrayList<SemesterGrade>();
	
	@OneToMany(cascade = {CascadeType.ALL},mappedBy="academicYear")
	private List<LevelGrade> levelGrades = new ArrayList<LevelGrade>();
	
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "academic_year")
	private List<AdministrativeEnrollment> administrative_enrollment_list = new ArrayList<AdministrativeEnrollment>();

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "academic_year")
	private List<PedagogicalEnrollment> pedagogical_enrollment_list = new ArrayList<PedagogicalEnrollment>();

	public AcademicYear() {

	}

	public AcademicYear(int academic_year) {
		super();
		this.academic_year = academic_year;
	}

	public AcademicYear(Long id_academic_year, int academic_year) {
		super();
		this.id_academic_year = id_academic_year;
		this.academic_year = academic_year;
	}

	public Long getId_academic_year() {
		return id_academic_year;
	}

	public void setId_academic_year(Long id_academic_year) {
		this.id_academic_year = id_academic_year;
	}

	public int getAcademic_year() {
		return academic_year;
	}

	public void setAcademic_year(int academic_year) {
		this.academic_year = academic_year;
	}

	public List<AdministrativeEnrollment> getAdministrative_enrollment_list() {
		return administrative_enrollment_list;
	}

	public void setAdministrative_enrollment_list(List<AdministrativeEnrollment> administrative_enrollment_list) {
		this.administrative_enrollment_list = administrative_enrollment_list;
	}

	public List<PedagogicalEnrollment> getPedagogical_enrollment_list() {
		return pedagogical_enrollment_list;
	}

	public void setPedagogical_enrollment_list(List<PedagogicalEnrollment> pedagogical_enrollment_list) {
		this.pedagogical_enrollment_list = pedagogical_enrollment_list;
	}

	public List<ElementGrade> getElementGrades() {
		return elementGrades;
	}

	public void setElementGrades(List<ElementGrade> elementGrades) {
		this.elementGrades = elementGrades;
	}

	public List<ModuleGrade> getModuleGrades() {
		return moduleGrades;
	}

	public void setModuleGrades(List<ModuleGrade> moduleGrades) {
		this.moduleGrades = moduleGrades;
	}

	public List<SemesterGrade> getSemesterGrades() {
		return semesterGrades;
	}

	public void setSemesterGrades(List<SemesterGrade> semesterGrades) {
		this.semesterGrades = semesterGrades;
	}

	public List<LevelGrade> getLevelGrades() {
		return levelGrades;
	}

	public void setLevelGrades(List<LevelGrade> levelGrades) {
		this.levelGrades = levelGrades;
	}

	@Override
	public String toString() {
		return academic_year + "/" + (academic_year + 1);
	}	
	
	
}

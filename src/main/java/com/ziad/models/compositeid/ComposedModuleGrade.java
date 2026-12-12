package com.ziad.models.compositeid;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Embeddable;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import com.ziad.models.AcademicYear;
import com.ziad.models.Student;
import com.ziad.models.CourseModule;

import lombok.Data;

@Embeddable
@Data
public class ComposedModuleGrade implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	@JoinColumn(nullable = true)
	private CourseModule module;
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	@JoinColumn(nullable = true)
	private Student student;
	@OneToOne(fetch = FetchType.EAGER, targetEntity = AcademicYear.class, cascade = CascadeType.PERSIST)
	@JoinColumn(name = "key_academic_year_id")
	private AcademicYear academicYear;

	public ComposedModuleGrade() {

	}

	public ComposedModuleGrade(CourseModule module, Student student, AcademicYear academicYear) {
		super();
		this.module = module;
		this.student = student;
		this.academicYear = academicYear;
	}

	public AcademicYear getAcademicYear() {
		return academicYear;
	}

	public void setAcademicYear(AcademicYear academicYear) {
		this.academicYear = academicYear;
	}

	public CourseModule getModule() {
		return module;
	}

	public void setModule(CourseModule module) {
		this.module = module;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	@Override
	public String toString() {
		return "ComposedModuleGrade [module=" + module + ", student=" + student + "]";
	}

}

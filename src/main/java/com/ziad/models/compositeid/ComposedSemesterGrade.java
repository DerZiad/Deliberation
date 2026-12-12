package com.ziad.models.compositeid;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Embeddable;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import com.ziad.models.AcademicYear;
import com.ziad.models.Student;
import com.ziad.models.Semester;

import lombok.Data;

@Embeddable
@Data
public class ComposedSemesterGrade implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private Semester semester;
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private Student student;
	@OneToOne(fetch = FetchType.EAGER, targetEntity = AcademicYear.class, cascade = CascadeType.PERSIST)
	@JoinColumn(name = "key_academic_year_id")
	private AcademicYear academicYear;

	public ComposedSemesterGrade() {

	}

	public ComposedSemesterGrade(Semester semester, Student student, AcademicYear academicYear) {
		super();
		this.semester = semester;
		this.student = student;
		this.academicYear = academicYear;
	}

	public AcademicYear getAcademicYear() {
		return academicYear;
	}

	public void setAcademicYear(AcademicYear academicYear) {
		this.academicYear = academicYear;
	}

	public Semester getSemester() {
		return semester;
	}

	public void setSemester(Semester semester) {
		this.semester = semester;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	@Override
	public String toString() {
		return "ComposedSemesterGrade [semester=" + semester.getId_semester() + ", student=" + student.getId_student()
				+ "]";
	}

}

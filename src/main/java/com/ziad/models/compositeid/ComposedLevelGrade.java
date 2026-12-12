package com.ziad.models.compositeid;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Embeddable;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import com.ziad.models.AcademicYear;
import com.ziad.models.Level;
import com.ziad.models.Student;

import lombok.Data;

@Embeddable
@Data
public class ComposedLevelGrade implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private Level level;
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private Student student;
	@OneToOne(fetch = FetchType.EAGER, targetEntity = AcademicYear.class, cascade = CascadeType.PERSIST)
	@JoinColumn(name = "key_academic_year_id")
	private AcademicYear academicYear;

	public ComposedLevelGrade() {

	}

	public AcademicYear getAcademicYear() {
		return academicYear;
	}

	public void setAcademicYear(AcademicYear academicYear) {
		this.academicYear = academicYear;
	}

	public ComposedLevelGrade(Level level, Student student, AcademicYear academicYear) {
		super();
		this.level = level;
		this.student = student;
		this.academicYear = academicYear;
	}

	public Level getLevel() {
		return level;
	}

	public void setLevel(Level level) {
		this.level = level;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

}

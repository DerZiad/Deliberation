package com.ziad.models;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.ziad.enums.State;
import com.ziad.models.compositeid.ComposedLevelGrade;

@Entity
@Table(name = "levelGrades")
public class LevelGrade implements Serializable, GradeNorm {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private ComposedLevelGrade idComposed;

	private Double grade = 0d;

	private String state = "";

	private boolean isValid = false;

	@ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.DETACH })
	private AcademicYear academicYear;

	@ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.DETACH })
	private Deliberation deliberation;

	public LevelGrade() {

	}

	public LevelGrade(Double grade, Deliberation deliberation, AcademicYear year) {
		super();
		this.grade = round(grade);
		this.deliberation = deliberation;
		this.academicYear = year;
	}

	public LevelGrade(ComposedLevelGrade idComposed, Double grade, Deliberation deliberation, AcademicYear year) {
		this(grade, deliberation, year);
		this.idComposed = idComposed;
	}

	public ComposedLevelGrade getIdComposed() {
		return idComposed;
	}

	public void setIdComposed(ComposedLevelGrade idComposed) {
		this.idComposed = idComposed;
	}

	public Double getGrade() {
		return round(grade);
	}

	public void setGrade(Double grade) {
		this.grade = round(grade);
	}

	public boolean isValid() {
		return isValid;
	}

	public void setValid(boolean isValid) {
		this.isValid = isValid;
	}

	public Deliberation getDeliberation() {
		return deliberation;
	}

	public void setDeliberation(Deliberation deliberation) {
		this.deliberation = deliberation;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public void deliberateLevel() {
		if (grade >= idComposed.getLevel().getValidation()) {
			state = State.VALID.name();
			isValid = true;
		} else
			state = State.NONVALID.name();
	}

	public double round(Double grade) {
		return Math.round(grade * 100.0) / 100.0;
	}

	@Override
	public void calculateState() {
		if (grade >= idComposed.getLevel().getValidation()) {
			state = State.VALID.name();
			isValid = true;
		} else
			state = State.NONVALID.name();

	}

	@Override
	public ElementNorm getElement() {
		return idComposed.getLevel();
	}

	public AcademicYear getAcademicYear() {
		return academicYear;
	}

	public void setAcademicYear(AcademicYear academicYear) {
		this.academicYear = academicYear;
	}

	@Override
	public Student getStudent() {
		return idComposed.getStudent();
	}

	@Override
	public Long getIdStudent() {
		return idComposed.getStudent().getId_student();
	}

	@Override
	public Double getValidation() {
		return idComposed.getLevel().getValidation();
	}

}

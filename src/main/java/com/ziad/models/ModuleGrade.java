package com.ziad.models;

import javax.persistence.CascadeType;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.ziad.enums.DeliberationType;
import com.ziad.enums.State;
import com.ziad.models.compositeid.ComposedModuleGrade;

@Entity
@Table(name = "moduleGrades")
public class ModuleGrade implements GradeNorm {

	@EmbeddedId
	private ComposedModuleGrade idComposed;

	private Double grade = 0d;

	private boolean isValid = false;

	private String state = "";// compensated or failed

	@ManyToOne(cascade = { CascadeType.DETACH, CascadeType.PERSIST })
	private AcademicYear academicYear;

	@ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.DETACH })
	private Deliberation deliberation;

	public ModuleGrade() {

	}

	public ModuleGrade(ComposedModuleGrade idComposed, Double grade, Deliberation deliberation, AcademicYear year) {
		this(grade, deliberation, year);
		this.idComposed = idComposed;
	}

	public ModuleGrade(Double grade, Deliberation deliberation, AcademicYear year) {
		super();
		this.grade = round(grade);
		this.deliberation = deliberation;
		this.academicYear = year;
	}

	public ComposedModuleGrade getIdComposed() {
		return idComposed;
	}

	public void setIdComposed(ComposedModuleGrade idComposed) {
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

	public void deliberateModule() {
		if (grade >= idComposed.getModule().getValidation()) {
			isValid = true;
			state = State.VALID.name();
		} else {
			isValid = false;
			state = State.NONVALID.name();
		}
	}

	public AcademicYear getAcademicYear() {
		return academicYear;
	}

	public void setAcademicYear(AcademicYear academicYear) {
		this.academicYear = academicYear;
	}

	@Override
	public String toString() {
		return "ModuleGrade [idComposed=" + idComposed + ", grade=" + grade + ", isValid=" + isValid + ", state=" + state
				+ ", deliberation=" + deliberation + "]";
	}

	public double round(Double grade) {
		return Math.round(grade * 100.0) / 100.0;
	}

	@Override
	public void calculateState() {
		if (grade >= idComposed.getModule().getValidation()) {
			isValid = true;
			state = State.VALID.name();
		} else {
			if (grade >= idComposed.getModule().getEliminatory()) {
				state = State.COMPENSATED.name();
			} else {
				state = State.NONVALID.name();
			}
		}

	}

	@Override
	public ElementNorm getElement() {
		return idComposed.getModule();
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
		return idComposed.getModule().getValidation();
	}

}

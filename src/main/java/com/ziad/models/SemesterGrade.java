package com.ziad.models;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.ziad.enums.State;
import com.ziad.models.compositeid.ComposedSemesterGrade;

@Entity
@Table(name = "semesterGrades")
public class SemesterGrade implements Comparable<SemesterGrade>, GradeNorm {
	@EmbeddedId
	private ComposedSemesterGrade idComposed;

	private Double grade = 0d;
	private boolean isValid = false;

	private String state = "";// compensated or failed

	@ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.DETACH })
	private AcademicYear academicYear;

	@ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.DETACH })
	private Deliberation deliberation;

	public SemesterGrade() {

	}

	public SemesterGrade(ComposedSemesterGrade idComposed, Double grade, Deliberation deliberation, AcademicYear year) {
		this(grade, deliberation, year);
		this.idComposed = idComposed;

	}

	public SemesterGrade(Double grade, Deliberation deliberation, AcademicYear year) {
		super();
		this.grade = round(grade);
		this.deliberation = deliberation;
		this.academicYear = year;
	}

	public ComposedSemesterGrade getIdComposed() {
		return idComposed;
	}

	public void setIdComposed(ComposedSemesterGrade idComposed) {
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

	public void deliberateSemester(List<ModuleGrade> moduleGrades) {
		boolean moduleValid = true;
		for (ModuleGrade grade : moduleGrades) {
			moduleValid = moduleValid && grade.isValid();
		}

		if (grade >= idComposed.getSemester().getValidation() && moduleValid) {
			state = State.VALID.name();
			isValid = true;
		} else {
			boolean validByCompensation = true;
			for (ModuleGrade moduleGrade : moduleGrades) {
				CourseModule module = moduleGrade.getIdComposed().getModule();
				validByCompensation = validByCompensation && moduleGrade.getGrade() > module.getEliminatory();
			}
			if (validByCompensation) {
				state = State.COMPENSATED.name();
				isValid = true;
			} else {
				state = State.NONVALID.name();
				isValid = false;
			}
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
		return "SemesterGrade [idComposed=" + idComposed + ", grade=" + grade + ", isValid=" + isValid + ", state=" + state
				+ ", deliberation=" + deliberation + "]";
	}

	@Override
	public int compareTo(SemesterGrade o) {
		if (getGrade() > o.getGrade())
			return 1;
		else if (getGrade() < o.getGrade())
			return -1;
		else
			return 0;
	}

	public double round(Double grade) {
		return Math.round(grade * 100.0) / 100.0;
	}

	@Override
	public void calculateState() {
		if (grade >= idComposed.getSemester().getValidation()) {
			state = State.VALID.name();
		} else {
			state = State.NONVALID.name();
		}

	}

	@Override
	public ElementNorm getElement() {
		return idComposed.getSemester();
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
		return idComposed.getSemester().getValidation();
	}

}

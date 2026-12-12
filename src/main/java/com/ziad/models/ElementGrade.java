package com.ziad.models;

import static java.lang.Math.max;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.ziad.enums.State;
import com.ziad.enums.GradeType;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;

@Entity
@Table(name = "element_grade")
public class ElementGrade implements Serializable, GradeNorm {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private ComposedPedagogicalEnrollment idComposed;

	@Column(name = "element_grade")
	private Double element_grade = 0d;

	private Double regularGrade = 0d;

	private Double retakeGrade = 0d;

	@Column(name = "state")
	private String state = "";

	private boolean isValid = false;

	private boolean isAbsent = false;

	@ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.DETACH })
	private Deliberation deliberation;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "elementGrade")
	private List<Grade> grades = new ArrayList<Grade>();

	@ManyToOne(cascade = { CascadeType.DETACH, CascadeType.PERSIST })
	private AcademicYear academic_year;

	public ElementGrade() {

	}

	public ElementGrade(ComposedPedagogicalEnrollment idComposed, Double element_grade,
			AcademicYear academic_year) {
		super();
		this.element_grade = element_grade;
		this.academic_year = academic_year;
		this.idComposed = idComposed;
	}

	public ElementGrade(Double element_grade, Double regularGrade, Double retakeGrade, String state, boolean isValid,
			boolean isAbsent, Deliberation deliberation, List<Grade> grades, AcademicYear academic_year) {
		super();
		this.element_grade = element_grade;
		this.regularGrade = regularGrade;
		this.retakeGrade = retakeGrade;
		this.state = state;
		this.isValid = isValid;
		this.isAbsent = isAbsent;
		this.deliberation = deliberation;
		this.grades = grades;
		this.academic_year = academic_year;
	}

	public ElementGrade(ComposedPedagogicalEnrollment idComposed, Double element_grade, Double regularGrade,
			Double retakeGrade, String state, boolean isValid, boolean isAbsent, Deliberation deliberation,
			List<Grade> grades, AcademicYear academic_year) {
		super();
		this.idComposed = idComposed;
		this.element_grade = element_grade;
		this.regularGrade = regularGrade;
		this.retakeGrade = retakeGrade;
		this.state = state;
		this.isValid = isValid;
		this.isAbsent = isAbsent;
		this.deliberation = deliberation;
		this.grades = grades;
		this.academic_year = academic_year;
	}

	public ComposedPedagogicalEnrollment getIdComposed() {
		return idComposed;
	}

	public void setIdComposed(ComposedPedagogicalEnrollment idComposed) {
		this.idComposed = idComposed;
	}

	public Double getElement_grade() {
		return round(element_grade);
	}

	public void setElement_grade(Double element_grade) {
		this.element_grade = round(element_grade);
	}

	public boolean isValid() {
		return isValid;
	}

	public void setValid(boolean isValid) {
		this.isValid = isValid;
	}

	public List<Grade> getGrades() {
		return grades;
	}

	public void setGrades(List<Grade> grades) {
		this.grades = grades;
	}

	public AcademicYear getAcademic_year() {
		return academic_year;
	}

	public Element getElement() {
		return idComposed.getElement();
	}

	public Student getStudent() {
		return idComposed.getStudent();
	}

	public void addGrade(Grade grade) {
		grades.add(grade);
	}

	public void setAcademic_year(AcademicYear academic_year) {
		this.academic_year = academic_year;
	}

	public void deliberateElementRegular() {
		if (!isAbsent) {
			regularGrade = 0d;
			double coefficient = 0;
			for (Grade elementGradeA : grades) {
				if (elementGradeA.getType().equals(GradeType.EXAM_RETAKE))
					continue;
				regularGrade = regularGrade + elementGradeA.getCoefficient() * elementGradeA.getGrade();
				coefficient = coefficient + elementGradeA.getCoefficient();
			}
			regularGrade = regularGrade / coefficient;
			element_grade = regularGrade;

			if (element_grade >= getElement().getValidation()) {
				isValid = true;
				state = State.VALID.name();
			} else {
				isValid = false;
				state = State.RETAKE.name();
			}
		} else {
			state = State.NONVALID.name();
		}
	}

	public Double getRegularGrade() {
		return regularGrade;
	}

	public void setRegularGrade(Double regularGrade) {
		this.regularGrade = regularGrade;
	}

	public Double getRetakeGrade() {
		return retakeGrade;
	}

	public void setRetakeGrade(Double retakeGrade) {
		this.retakeGrade = retakeGrade;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public void deliberateElementRetake(Integer consideration) {
		if (!isAbsent) {
			double coefficient = 0;
			retakeGrade = 0d;
			if (consideration != null) {
				for (Grade elementGradeA : grades) {
					if (elementGradeA.getType().equals(GradeType.EXAM_REGULAR))
						continue;
					retakeGrade = retakeGrade + elementGradeA.getCoefficient() * elementGradeA.getGrade();
					coefficient = coefficient + elementGradeA.getCoefficient();
				}
				retakeGrade = retakeGrade / coefficient;
			} else {
				for (Grade elementGradeA : grades) {
					if (elementGradeA.getType().equals(GradeType.EXAM_RETAKE)) {
						retakeGrade = elementGradeA.getGrade();
						break;
					}
				}
			}
			element_grade = max(regularGrade, retakeGrade);
			if (element_grade >= getElement().getValidation()) {
				isValid = true;
				state = State.VALID.name();
			} else {
				isValid = false;
				state = State.NONVALID.name();
			}
		} else {
			state = State.NONVALID.name();
		}
	}

	public Deliberation getDeliberation() {
		return deliberation;
	}

	public void setDeliberation(Deliberation deliberation) {
		this.deliberation = deliberation;
	}

	@Override
	public String toString() {
		return "ElementGrade [idComposed=" + idComposed + ", element_grade=" + element_grade + ", isValid=" + isValid
				+ ", grades=" + grades + ", academic_year=" + academic_year + "]";
	}

	public double round(Double grade) {
		return Math.round(grade * 100.0) / 100.0;
	}

	@Override
	public Double getGrade() {
		return getElement_grade();
	}

	@Override
	public void setGrade(Double grade) {
		setElement_grade(grade);

	}

	@Override
	public void calculateState() {
		Element element = idComposed.getElement();
		if (element_grade >= element.getValidation()) {
			state = State.VALID.name();
		} else {
			state = State.COMPENSATED.name();
		}

	}

	@Override
	public Long getIdStudent() {
		return idComposed.getStudent().getId_student();
	}

	@Override
	public Double getValidation() {
		return idComposed.getElement().getValidation();
	}

	public boolean isAbsent() {
		return isAbsent;
	}

	public void setAbsent(boolean isAbsent) {
		this.isAbsent = isAbsent;
	}

}

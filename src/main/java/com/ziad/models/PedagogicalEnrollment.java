package com.ziad.models;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.ziad.enums.EnrollmentType;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;

/*
 * 
 * 
 * 
 * 
 *    Class associative entre student et module qui contient ses grades
 * 
 * 
 * 
 * 
 * ***/
@Entity
@Table(name = "PedagogicalEnrollment")
public class PedagogicalEnrollment implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private ComposedPedagogicalEnrollment id_pedagogical_enrollment;

	@ManyToOne(cascade = CascadeType.DETACH)
	private AcademicYear academic_year;

	@Column(name = "valid")
	private boolean isValid = false;

	@Column(name = "elementGrade")
	private Double elementGrade;

	@Column(name = "enrollment_type")
	@Enumerated(value = EnumType.STRING)
	private EnrollmentType enrollment_type;

	public PedagogicalEnrollment() {

	}

	public PedagogicalEnrollment(AcademicYear academic_year, boolean isValid, EnrollmentType enrollment_type) {
		super();
		this.academic_year = academic_year;
		this.isValid = isValid;
		this.enrollment_type = enrollment_type;
	}

	public PedagogicalEnrollment(ComposedPedagogicalEnrollment id_pedagogical_enrollment,
			AcademicYear academic_year, boolean isValid, EnrollmentType enrollment_type) {
		super();
		this.id_pedagogical_enrollment = id_pedagogical_enrollment;
		this.academic_year = academic_year;
		this.isValid = isValid;
		this.enrollment_type = enrollment_type;
	}

	public ComposedPedagogicalEnrollment getId_pedagogical_enrollment() {
		return id_pedagogical_enrollment;
	}

	public void setId_pedagogical_enrollment(ComposedPedagogicalEnrollment id_pedagogical_enrollment) {
		this.id_pedagogical_enrollment = id_pedagogical_enrollment;
	}

	public AcademicYear getAcademic_year() {
		return academic_year;
	}

	public void setAcademic_year(AcademicYear academic_year) {
		this.academic_year = academic_year;
	}

	public boolean isValid() {
		return isValid;
	}

	public void setValid(boolean isValid) {
		this.isValid = isValid;
	}

	public EnrollmentType getEnrollment_type() {
		return enrollment_type;
	}

	public void setEnrollment_type(EnrollmentType enrollment_type) {
		this.enrollment_type = enrollment_type;
	}

	public Element getElement() {
		return id_pedagogical_enrollment.getElement();
	}

	public Student getStudent() {
		return id_pedagogical_enrollment.getStudent();
	}

	public void setElement(Element element) {
		id_pedagogical_enrollment.setElement(element);
	}

	public void setStudent(Student student) {
		id_pedagogical_enrollment.setStudent(student);
	}

	public Double getElementGrade() {
		return elementGrade;
	}

	public void setElementGrade(Double elementGrade) {
		this.elementGrade = elementGrade;
	}
	/*
	public void deliberateElement(String type, Integer consideration) {
		elementGrade = 0d;
		double coefficient = 0;
		if (type.equals("regular")) {
			for (ElementGrade elementGradeA : grades) {
				if (elementGradeA.getType().equals(GradeType.EXAM_RETAKE))
					continue;
				elementGrade = elementGrade + elementGradeA.getCoefficient() * elementGradeA.getElement_grade();
				coefficient = elementGradeA.getCoefficient();
			}
			elementGrade = elementGrade / coefficient;
		} else if (type.equals("retake")) {
			if (consideration == 1) {
				for (ElementGrade elementGradeA : grades) {
					if (elementGradeA.getType().equals(GradeType.EXAM_REGULAR))
						continue;
					elementGrade = elementGrade + elementGradeA.getCoefficient() * elementGradeA.getElement_grade();
					coefficient = elementGradeA.getCoefficient();
				}
				elementGrade = elementGrade / coefficient;
			} else {
				for (ElementGrade elementGradeA : grades) {
					if (elementGradeA.getType().equals(GradeType.EXAM_RETAKE))
						elementGrade = elementGradeA.getElement_grade();
				}
				elementGrade = elementGrade / coefficient;
			}
		}
		if (elementGrade >= getElement().getValidation()) {
			isValid = true;
		}

	}*/

}
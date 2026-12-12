package com.ziad.models.compositeid;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Embeddable;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import com.ziad.models.AcademicYear;
import com.ziad.models.Element;
import com.ziad.models.Student;

import lombok.Data;

@Embeddable
@Data
public class ComposedPedagogicalEnrollment implements Serializable {

	/**
	 * Class identity key
	 */
	private static final long serialVersionUID = 1L;
	@OneToOne(fetch = FetchType.EAGER,targetEntity = Student.class,cascade = CascadeType.PERSIST)
	private Student student;
	@OneToOne(fetch = FetchType.EAGER,targetEntity = Element.class,cascade = CascadeType.PERSIST)
	private Element element;
	@OneToOne(fetch = FetchType.EAGER,targetEntity = AcademicYear.class,cascade = CascadeType.PERSIST)
	@JoinColumn(name = "key_academic_year_id")
	private AcademicYear academicYear;
	
	public ComposedPedagogicalEnrollment() {
		
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Element getElement() {
		return element;
	}

	public void setElement(Element element) {
		this.element = element;
	}

	public AcademicYear getAcademicYear() {
		return academicYear;
	}

	public void setAcademicYear(AcademicYear academicYear) {
		this.academicYear = academicYear;
	}

	public ComposedPedagogicalEnrollment(Student student, Element element, AcademicYear academicYear) {
		super();
		this.student = student;
		this.element = element;
		this.academicYear = academicYear;
	}
	
	
}

package com.ziad.models;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.ziad.enums.GradeType;

@Entity
@Table(name = "grades")
public class Grade {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long idGrade;

	@Column(name = "grade")
	private Double grade;

	@Column(name = "coefficient")
	private Double coefficient;

	@Column(name = "Grade_type")
	@Enumerated(EnumType.STRING)
	private GradeType type;

	@ManyToOne(cascade = {CascadeType.PERSIST,CascadeType.DETACH })
	private ElementGrade elementGrade;
	
	public Grade() {
		
	}
	
	public Grade(Double grade, Double coefficient, GradeType type, ElementGrade elementGrade) {
		super();
		this.grade = round(grade);
		this.coefficient = coefficient;
		this.type = type;
		this.elementGrade = elementGrade;
	}

	public Grade(Long idGrade, Double grade, Double coefficient, GradeType type, ElementGrade elementGrade) {
		super();
		this.idGrade = idGrade;
		this.grade = round(grade);
		this.coefficient = coefficient;
		this.type = type;
		this.elementGrade = elementGrade;
	}

	public Long getIdGrade() {
		return idGrade;
	}

	public void setIdGrade(Long idGrade) {
		this.idGrade = idGrade;
	}

	public Double getGrade() {
		return round(grade);
	}

	public void setGrade(Double grade) {
		this.grade = round(grade);
	}

	public Double getCoefficient() {
		return coefficient;
	}

	public void setCoefficient(Double coefficient) {
		this.coefficient = coefficient;
	}

	public GradeType getType() {
		return type;
	}

	public void setType(GradeType type) {
		this.type = type;
	}

	public ElementGrade getElementGrade() {
		return elementGrade;
	}

	public void setElementGrade(ElementGrade elementGrade) {
		this.elementGrade = elementGrade;
	}

	public double round(Double grade) {
		return Math.round(grade * 100.0)/100.0;
	}
}

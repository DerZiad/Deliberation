package com.ziad.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "Element")
public class Element implements Serializable,ElementNorm{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_element")
	private Long id_element;

	@Column(name = "element_label")
	private String element_label;

	@Column(name = "coefficient")
	private Double coefficient = 1d;

	@Column(name = "validation")
	private Double validation = 10d;

	/**
	 * Relations
	 * */
	@ManyToOne(fetch = FetchType.EAGER,targetEntity = CourseModule.class, cascade = {CascadeType.PERSIST,CascadeType.DETACH})
	private CourseModule module;

	@ManyToMany(fetch = FetchType.EAGER,targetEntity = Professor.class, cascade = {CascadeType.PERSIST,CascadeType.DETACH})
	private List<Professor> professors = new ArrayList<Professor>();

	public Element() {

	}

	public Element(String element_label, Double coefficient, Double validation, CourseModule module) {
		super();
		this.element_label = element_label;
		this.coefficient = coefficient;
		this.validation = validation;
		this.module = module;
	}

	public Element(Long id_element, String element_label, Double coefficient, Double validation, CourseModule module) {
		super();
		this.id_element = id_element;
		this.element_label = element_label;
		this.coefficient = coefficient;
		this.validation = validation;
		this.module = module;
	}

	public Long getId_element() {
		return id_element;
	}

	public void setId_element(Long id_element) {
		this.id_element = id_element;
	}

	public String getElement_label() {
		return element_label;
	}

	public void setElement_label(String element_label) {
		this.element_label = element_label;
	}

	public Double getCoefficient() {
		return coefficient;
	}

	public void setCoefficient(Double coefficient) {
		this.coefficient = coefficient;
	}

	public Double getValidation() {
		return validation;
	}

	public void setValidation(Double validation) {
		this.validation = validation;
	}

	public CourseModule getModule() {
		return module;
	}

	public void setModule(CourseModule module) {
		this.module = module;
	}

	public List<Professor> getProfessors() {
		return professors;
	}

	public void setProfessors(List<Professor> professors) {
		this.professors = professors;
	}
	
	public void addProfessor(Professor professor) {
		professors.add(professor);
	}

	@Override
	public String toString() {
		return "Element [id_element=" + id_element + ", element_label=" + element_label + ", coefficient="
				+ coefficient + ", validation=" + validation + ", module=" + module + ", professors=" + professors
				+ "]";
	}

	@Override
	public ElementNorm getElement() {
		return this;
	}

	@Override
	public String getType() {
		return ElementType.ELEMENT.name();
	}

	@Override
	public String getName() {
		return element_label;
	}

	@Override
	public Long getId() {
		return id_element;
	}
	
	
}
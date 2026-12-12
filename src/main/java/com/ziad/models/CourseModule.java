package com.ziad.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "Module")
public class CourseModule implements Serializable,ElementNorm {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_module")
	private Long id_module;

	@Column(name = "module_label")
	private String module_label;

	@Column(name = "coefficient")
	private Double coefficient = 1d;

	@Column(name = "validation")
	private Double validation = 10d;

	@Column(name = "eliminatory")
	private Double eliminatory = 4d;

	private boolean composite = false;

	/**
	 * Relations
	 */
	@OneToMany(targetEntity = Element.class, mappedBy = "module", cascade = CascadeType.ALL)
	private List<Element> elements = new ArrayList<Element>();

	@ManyToOne(targetEntity = Semester.class, cascade = {CascadeType.PERSIST,CascadeType.DETACH})
	@JoinColumn(name = "semester", foreignKey = @ForeignKey(name = "fk_semester"))
	private Semester semester;

	@ManyToOne(targetEntity = Professor.class, cascade = {CascadeType.PERSIST,CascadeType.DETACH})
	private Professor module_head;

	public CourseModule() {

	}

	public CourseModule(String module_label, Double coefficient, Double validation, Double eliminatory, boolean composite,
			Semester semester, Professor module_head) {
		super();
		this.module_label = module_label;
		this.coefficient = coefficient;
		this.validation = validation;
		this.eliminatory = eliminatory;
		this.composite = composite;
		this.semester = semester;
		this.module_head = module_head;
	}

	public CourseModule(Long id_module, String module_label, Double coefficient, Double validation, Double eliminatory,
			boolean composite, Semester semester, Professor module_head) {
		super();
		this.id_module = id_module;
		this.module_label = module_label;
		this.coefficient = coefficient;
		this.validation = validation;
		this.eliminatory = eliminatory;
		this.composite = composite;
		this.semester = semester;
		this.module_head = module_head;
	}

	public Long getId_module() {
		return id_module;
	}

	public void setId_module(Long id_module) {
		this.id_module = id_module;
	}

	public String getModule_label() {
		return module_label;
	}

	public void setModule_label(String module_label) {
		this.module_label = module_label;
	}

	public Double getCoefficient() {
		return coefficient;
	}

	public void setCoefficient(double coefficient) {
		this.coefficient = coefficient;
	}

	public Double getValidation() {
		return validation;
	}

	public void setValidation(Double validation) {
		this.validation = validation;
	}

	public Double getEliminatory() {
		return eliminatory;
	}

	public void setEliminatory(Double eliminatory) {
		this.eliminatory = eliminatory;
	}

	public boolean isComposite() {
		return composite;
	}

	public void setComposite(boolean composite,Professor professor) {
		this.composite = composite;
		if (!isComposed()) {
			elements = new ArrayList<Element>();
			Element element = new Element(module_label, coefficient, validation, this);
			element.getProfessors().add(professor);
			elements.add(element);
		}
	}

	public List<Element> getElements() {
		return elements;
	}

	public void setElements(List<Element> elements) {
		this.elements = elements;
	}

	public Semester getSemester() {
		return semester;
	}

	public void setSemester(Semester semester) {
		this.semester = semester;
	}

	public Professor getModule_head() {
		return module_head;
	}

	public void setModule_head(Professor module_head) {
		this.module_head = module_head;
	}

	public boolean isComposed() {
		return composite;
	}
	public void addElement(Element element) {
		elements.add(element);
	}

	@Override
	public ElementNorm getElement() {
		return this;
	}

	@Override
	public String getType() {
		return ElementType.MODULE.name();
	}

	@Override
	public String getName() {
		return module_label;
	}

	@Override
	public Long getId() {
		return id_module;
	}

}
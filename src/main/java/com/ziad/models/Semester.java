package com.ziad.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.ziad.enums.SemesterType;

@Entity
@Table(name = "Semester")
public class Semester implements Serializable,Comparable<Semester>,ElementNorm {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id_semester;
	
	@Column(name = "validation")
	private Double validation = 10d;
	
	@Column(name = "semester_label")
	private String semester_label;

	@Enumerated(value = EnumType.STRING)
	private SemesterType semester_type;

	/**
	 * Relations
	 */
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "level", foreignKey = @ForeignKey(name = "fk_level"))
	private Level level;

	@Column(name = "semester_order")
	private int order;

	@OneToMany(mappedBy = "semester", cascade = CascadeType.ALL)
	private List<CourseModule> modules = new ArrayList<CourseModule>();

	public Semester() {

	}

	public Semester(Double validation, String semester_label, Level level, SemesterType semester_type, int order) {
		super();
		this.validation = validation;
		this.semester_label = semester_label;
		this.level = level;
		this.semester_type = semester_type;
		this.order = order;
	}

	public Semester(Long id_semester, Double validation, String semester_label, Level level,
			SemesterType semester_type, int order) {
		super();
		this.id_semester = id_semester;
		this.validation = validation;
		this.semester_label = semester_label;
		this.level = level;
		this.semester_type = semester_type;
		this.order = order;
	}
	
	public Semester(Semester s) {
		super();
		this.id_semester = s.getId_semester();
		this.validation = s.getValidation();
		this.semester_label = s.getSemester_label();
		this.level = s.getLevel();
		this.semester_type = s.getSemester_type();
		this.order = s.getOrder();
	}

	public Long getId_semester() {
		return id_semester;
	}

	public void setId_semester(Long id_semester) {
		this.id_semester = id_semester;
	}

	public Double getValidation() {
		return validation;
	}

	public void setValidation(Double validation) {
		this.validation = validation;
	}

	public String getSemester_label() {
		return semester_label;
	}

	public void setSemester_label(String semester_label) {
		this.semester_label = semester_label;
	}

	public Level getLevel() {
		return level;
	}

	public void setLevel(Level level) {
		this.level = level;
	}

	public SemesterType getSemester_type() {
		return semester_type;
	}

	public void setSemester_type(SemesterType semester_type) {
		this.semester_type = semester_type;
	}

	public int getOrder() {
		return order;
	}

	public void setOrder(int order) {
		this.order = order;
	}

	public List<CourseModule> getModules() {
		return modules;
	}

	public void setModules(List<CourseModule> modules) {
		this.modules = modules;
	}
	public void addModule(CourseModule module) {
		modules.add(module);
	}

	@Override
	public int compareTo(Semester o) {
		return order - o.getOrder();
	}

	@Override
	public ElementNorm getElement() {
		return this;
	}

	@Override
	public String getType() {
		return ElementType.SEMESTER.name();
	}

	@Override
	public String getName() {
		return semester_label;
	}

	@Override
	public Long getId() {
		return id_semester;
	}

}
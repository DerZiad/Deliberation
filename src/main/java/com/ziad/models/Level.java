package com.ziad.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "Level")
public class Level implements Serializable,ElementNorm{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_level")
	private Long id_level;
	
	@Column(name = "level_label")
	private String level_label;
	
	@Column(name = "graduating")
	private boolean graduating;
	
	@Column(name = "validation")
	private Double validation = 10d;
	
	/**
	 * Relations
	 * */
	@ManyToOne(cascade = {CascadeType.DETACH,CascadeType.PERSIST,CascadeType.REFRESH,CascadeType.MERGE})
	private Program program;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "level")
	private List<Semester> semesters = new ArrayList<Semester>();

	public Level() {

	}

	public Level(String level_label, boolean graduating, Double validation, Program program) {
		super();
		this.level_label = level_label;
		this.graduating = graduating;
		this.validation = validation;
		this.program = program;
	}

	public Level(Long id_level, String level_label, boolean graduating, Double validation, Program program) {
		super();
		this.id_level = id_level;
		this.level_label = level_label;
		this.graduating = graduating;
		this.validation = validation;
		this.program = program;
	}
	
	public Level(Level e) {
		super();
		this.id_level = e.getId_level();
		this.level_label = e.getLevel_label();
		this.graduating = e.isGraduating();
		this.validation = e.getValidation();
		this.program = e.getProgram();
	}


	public Long getId_level() {
		return id_level;
	}

	public void setId_level(Long id_level) {
		this.id_level = id_level;
	}

	public String getLevel_label() {
		return level_label;
	}

	public void setLevel_label(String level_label) {
		this.level_label = level_label;
	}

	public boolean isGraduating() {
		return graduating;
	}

	public void setGraduating(boolean graduating) {
		this.graduating = graduating;
	}

	public Double getValidation() {
		return validation;
	}

	public void setValidation(Double validation) {
		this.validation = validation;
	}

	public Program getProgram() {
		return program;
	}

	public void setProgram(Program program) {
		this.program = program;
	}

	public List<Semester> getSemesters() {
		return semesters;
	}

	public void setSemesters(List<Semester> semesters) {
		this.semesters = semesters;
	}
	
	public void addSemester(Semester semester) {
		semesters.add(semester);
	}

	@Override
	public ElementNorm getElement() {
		return this;
	}

	@Override
	public String getType() {
		return ElementType.LEVEL.name();
	}

	@Override
	public String getName() {
		return level_label;
	}

	@Override
	public Long getId() {
		return id_level;
	}

}
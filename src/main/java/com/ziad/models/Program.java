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
@Table(name = "Program")
public class Program implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_program")
	private Long id_program;

	@Column(name = "program_name")
	private String program_name;

	/**
	 * Relations
	 */
	@OneToMany(targetEntity = Level.class, cascade = CascadeType.ALL, mappedBy = "program")
	private List<Level> levels = new ArrayList<Level>();

	@ManyToOne(targetEntity = Institution.class, cascade = {CascadeType.PERSIST,CascadeType.DETACH})
	private Institution institution;

	@ManyToOne(targetEntity = Professor.class, cascade = {CascadeType.PERSIST,CascadeType.DETACH})
	private Professor program_head;

	public Program() {

	}

	public Program(String program_name, Institution institutions, Professor program_head) {
		super();
		this.program_name = program_name;
		this.institution = institutions;
		this.program_head = program_head;
	}

	public Program(Long id_program, String program_name, Institution institution, Professor program_head) {
		super();
		this.id_program = id_program;
		this.program_name = program_name;
		this.institution = institution;
		this.program_head = program_head;
	}

	public Long getId_program() {
		return id_program;
	}

	public void setId_program(Long id_program) {
		this.id_program = id_program;
	}

	public String getProgram_name() {
		return program_name;
	}

	public void setProgram_name(String program_name) {
		this.program_name = program_name;
	}

	public List<Level> getLevels() {
		return levels;
	}

	public void setLevels(List<Level> levels) {
		this.levels = levels;
	}

	public Institution getInstitution() {
		return institution;
	}

	public void setInstitutions(Institution institution) {
		this.institution = institution;
	}

	public Professor getProgram_head() {
		return program_head;
	}

	public void setProgram_head(Professor program_head) {
		this.program_head = program_head;
	}

	public void setInstitution(Institution institution) {
		this.institution = institution;
	}
	
	public void addLevel(Level level) {
		levels.add(level);
	}
}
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
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.ziad.enums.AppRole;

@Entity
@Table(name = "Professor")
public class Professor implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_professor")
	private long id_professor;

	@Column(name = "professor_name")
	private String professor_name;

	@Column(name = "professor_firstname")
	private String professor_firstname;

	@Column(name = "email_professor")
	private String email_professor;
	
	
	/**
	 * Relations
	 * */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "user", foreignKey = @ForeignKey(name = "fk_user"))
	private User user;

	@OneToMany(targetEntity = CourseModule.class, mappedBy = "module_head", cascade = CascadeType.ALL)
	private List<CourseModule> modules = new ArrayList<CourseModule>();

	@ManyToMany(targetEntity = Element.class, mappedBy = "professors", cascade = CascadeType.ALL)
	private List<Element> elements = new ArrayList<Element>();

	@OneToMany(targetEntity = Program.class, mappedBy = "program_head", cascade = CascadeType.ALL)
	private List<Program> programs = new ArrayList<Program>();

	public Professor() {

	}

	public Professor(String professor_name, String professor_firstname, String email_professor, User user) {
		super();
		this.professor_name = professor_name;
		this.professor_firstname = professor_firstname;
		this.email_professor = email_professor;
		this.user = user;

	}

	public Professor(long id_professor, String professor_name, String professor_firstname, String email_professor,
			User user) {
		super();
		this.id_professor = id_professor;
		this.professor_name = professor_name;
		this.professor_firstname = professor_firstname;
		this.email_professor = email_professor;
		this.user = user;
	}

	public long getId_professor() {
		return id_professor;
	}

	public void setId_professor(long id_professor) {
		this.id_professor = id_professor;
	}

	public String getProfessor_name() {
		return professor_name;
	}

	public void setProfessor_name(String professor_name) {
		this.professor_name = professor_name;
	}

	public String getProfessor_firstname() {
		return professor_firstname;
	}

	public void setProfessor_firstname(String professor_firstname) {
		this.professor_firstname = professor_firstname;
	}

	public String getEmail_professor() {
		return email_professor;
	}

	public void setEmail_professor(String email_professor) {
		this.email_professor = email_professor;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<CourseModule> getModules() {
		return modules;
	}

	public void setModules(List<CourseModule> modules) {
		this.modules = modules;
	}

	public List<Element> getElements() {
		return elements;
	}

	public void setElements(List<Element> elements) {
		this.elements = elements;
	}

	public List<Program> getPrograms() {
		return programs;
	}

	public void setPrograms(List<Program> programs) {
		this.programs = programs;
	}

	public void addProgram(Program program) {
		programs.add(program);
	}

	public void addModule(CourseModule module) {
		modules.add(module);
	}

	public void addElement(Element element) {
		elements.add(element);
	}
	public boolean isProgramHead() {
		return user.getRoles().contains(AppRole.ROLE_PROGRAM_HEAD.getRole());
	}
	public boolean isModuleHead() {
		return user.getRoles().contains(AppRole.ROLE_MODULE_HEAD.getRole());
	}
}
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
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "Institution")
public class Institution implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private long id_institution;

	@Column(name = "name")
	private String institution_name;
	
	/**
	 * Relations
	 * */
	@OneToMany(targetEntity = Program.class, mappedBy = "institution", cascade = CascadeType.ALL)
	private List<Program> programs = new ArrayList<Program>();
	
	@OneToMany(mappedBy = "institution",cascade = CascadeType.ALL)
	private List<OnlineRegistration> online_registrations = new ArrayList<OnlineRegistration>();

	public Institution() {

	}

	public Institution(long id_institution, String institution_name) {
		super();
		this.id_institution = id_institution;
		this.institution_name = institution_name;
	}


	public Institution(String institution_name) {
		super();
		this.institution_name = institution_name;
	}

	public long getId_institution() {
		return id_institution;
	}

	public void setId_institution(long id_institution) {
		this.id_institution = id_institution;
	}

	public String getInstitution_name() {
		return institution_name;
	}

	public void setInstitution_name(String institution_name) {
		this.institution_name = institution_name;
	}

	public List<Program> getPrograms() {
		return programs;
	}

	public void setPrograms(List<Program> programs) {
		this.programs = programs;
	}

	public List<OnlineRegistration> getOnline_registrations() {
		return online_registrations;
	}

	public void setOnline_registrations(List<OnlineRegistration> online_registrations) {
		this.online_registrations = online_registrations;
	}
	
	public void addProgram(Program program) {
		programs.add(program);
	}

}

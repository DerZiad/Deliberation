package com.ziad.models;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "CountryDeliberation")
public class Country {

	@Id
	@Column(length = 2)
	private String keyCountry;

	private String valueCountry;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "nationality")
	private List<Student> students = new ArrayList<Student>();

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "nationality")
	private List<OnlineRegistration> onlineRegistrations = new ArrayList<OnlineRegistration>();

	public Country() {

	}

	public Country(String key, String value) {
		this(value);
		this.keyCountry = key;
	}

	public Country(String value) {
		super();
		this.valueCountry = value;
	}

	public String getKeyCountry() {
		return keyCountry;
	}

	public void setKeyCountry(String keyCountry) {
		this.keyCountry = keyCountry;
	}

	public String getValueCountry() {
		return valueCountry;
	}

	public void setValueCountry(String valueCountry) {
		this.valueCountry = valueCountry;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

	public List<OnlineRegistration> getOnlineRegistrations() {
		return onlineRegistrations;
	}

	public void setOnlineRegistrations(List<OnlineRegistration> onlineRegistrations) {
		this.onlineRegistrations = onlineRegistrations;
	}

}

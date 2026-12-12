package com.ziad.models;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.ziad.enums.Gender;

@Entity
@Table(name = "OnlineRegistration")
public class OnlineRegistration implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_online_registration")
	private Long id_online_registration;

	@Column(name = "email")
	private String email;

	@OneToOne(cascade = {CascadeType.DETACH,CascadeType.PERSIST})
	private Student student;
	@Column(name = "massar_edu", unique = true)
	private String massar_edu;

	/**
	 * first name
	 */
	@Column(name = "first_name_fr")
	private String first_name_fr;

	/**
	 * first name (Arabic)
	 */
	@Column(name = "first_name_ar")
	private String first_name_ar;

	/**
	 * last name
	 */
	@Column(name = "last_name_fr")
	private String last_name_fr;

	/**
	 * name en arabe
	 */
	@Column(name = "last_name_ar")
	private String last_name_ar;

	@Column(name = "cne", unique = true)
	private String cne;

	/**
	 * Nationality
	 */
	@OneToOne(cascade = {CascadeType.DETACH,CascadeType.PERSIST})
	private Country nationality;

	/**
	 * gender: MALE or FEMALE
	 */
	@Column(name = "gender")
	@Enumerated(EnumType.STRING)
	private Gender gender;

	/**
	 * date of birth
	 */
	@Column(name = "date")
	private Date birth_date;

	/**
	 * place of birth
	 */
	@Column(name = "birth_place")
	private String birth_place;

	/**
	 * city
	 */
	@Column(name = "city")
	private String city;

	@Column(name = "province")
	private String province;

	/**
	 * baccalaureate year
	 */
	@Column(name = "bac_year")
	private Integer bac_year;

	/**
	 * baccalaureate type: A or B for mathematics, PC or SVT for experimental sciences
	 */
	@Column(name = "bac_type")
	private String bac_type;

	@Column(name = "mention")
	private String mention;

	/**
	 * high school
	 */
	@Column(name = "high_school")
	private String high_school;

	/**
	 * place where the baccalaureate was obtained
	 */
	@Column(name = "bac_place")
	private String bac_place;

	@Column(name = "academy")
	private String academy;

	/**
	 * date d'enrollment
	 */
	@Column(name = "registration_date")
	private Date registration_date;
	/**
	 * whether the online registration was accepted
	 */
	@Column(name = "acceptedEmail")
	private int accepted;

	@Column(name = "acceptedAdmin")
	private int acceptedByAdmin = 0;
	/**
	 * Relations
	 */
	@ManyToOne(cascade = CascadeType.PERSIST)
	private Institution institution;

	public OnlineRegistration() {

	}

	public OnlineRegistration(String email, String massar_edu, String first_name_fr,
			String first_name_ar, String last_name_fr, String last_name_ar, String cne, Country nationality,
			Gender gender, Date birth_date, String birth_place, String city, String province, Integer bac_year,
			String bac_type, String mention, String high_school, String bac_place, String academy,
			Date registration_date, int accepted, int acceptedByAdmin, Institution institution) {
		super();
		this.email = email;
		this.massar_edu = massar_edu;
		this.first_name_fr = first_name_fr;
		this.first_name_ar = first_name_ar;
		this.last_name_fr = last_name_fr;
		this.last_name_ar = last_name_ar;
		this.cne = cne;
		this.nationality = nationality;
		this.gender = gender;
		this.birth_date = birth_date;
		this.birth_place = birth_place;
		this.city = city;
		this.province = province;
		this.bac_year = bac_year;
		this.bac_type = bac_type;
		this.mention = mention;
		this.high_school = high_school;
		this.bac_place = bac_place;
		this.academy = academy;
		this.registration_date = registration_date;
		this.accepted = accepted;
		this.acceptedByAdmin = acceptedByAdmin;
		this.institution = institution;
	}

	public OnlineRegistration(Long id_online_registration, String email, String massar_edu,
			String first_name_fr, String first_name_ar, String last_name_fr, String last_name_ar, String cne,
			Country nationality, Gender gender, Date birth_date, String birth_place, String city, String province,
			Integer bac_year, String bac_type, String mention, String high_school, String bac_place, String academy,
			Date registration_date, int accepted, int acceptedByAdmin, Institution institution) {
		this(email,massar_edu, first_name_fr, first_name_ar, last_name_fr, last_name_ar, cne, nationality,
				gender, birth_date, birth_place, city, province, bac_year, bac_type, mention, high_school, bac_place,
				academy, registration_date, accepted, acceptedByAdmin, institution);
		this.id_online_registration = id_online_registration;

	}

	public Long getId_online_registration() {
		return id_online_registration;
	}

	public void setId_online_registration(Long id_online_registration) {
		this.id_online_registration = id_online_registration;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public String getMassar_edu() {
		return massar_edu;
	}

	public void setMassar_edu(String massar_edu) {
		this.massar_edu = massar_edu;
	}

	public String getFirst_name_fr() {
		return first_name_fr;
	}

	public void setFirst_name_fr(String first_name_fr) {
		this.first_name_fr = first_name_fr;
	}

	public String getFirst_name_ar() {
		return first_name_ar;
	}

	public void setFirst_name_ar(String first_name_ar) {
		this.first_name_ar = first_name_ar;
	}

	public String getLast_name_fr() {
		return last_name_fr;
	}

	public void setLast_name_fr(String last_name_fr) {
		this.last_name_fr = last_name_fr;
	}

	public String getLast_name_ar() {
		return last_name_ar;
	}

	public void setLast_name_ar(String last_name_ar) {
		this.last_name_ar = last_name_ar;
	}

	public String getCne() {
		return cne;
	}

	public void setCne(String cne) {
		this.cne = cne;
	}

	public Country getNationality() {
		return nationality;
	}

	public void setNationality(Country nationality) {
		this.nationality = nationality;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public Date getBirth_date() {
		return birth_date;
	}

	public void setBirth_date(Date birth_date) {
		this.birth_date = birth_date;
	}

	public String getBirth_place() {
		return birth_place;
	}

	public void setBirth_place(String birth_place) {
		this.birth_place = birth_place;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
	}

	public Integer getBac_year() {
		return bac_year;
	}

	public void setBac_year(Integer bac_year) {
		this.bac_year = bac_year;
	}

	public String getBac_type() {
		return bac_type;
	}

	public void setBac_type(String bac_type) {
		this.bac_type = bac_type;
	}

	public String getMention() {
		return mention;
	}

	public void setMention(String mention) {
		this.mention = mention;
	}

	public String getHigh_school() {
		return high_school;
	}

	public void setHigh_school(String high_school) {
		this.high_school = high_school;
	}

	public String getBac_place() {
		return bac_place;
	}

	public void setBac_place(String bac_place) {
		this.bac_place = bac_place;
	}

	public String getAcademy() {
		return academy;
	}

	public void setAcademy(String academy) {
		this.academy = academy;
	}

	public Date getRegistration_date() {
		return registration_date;
	}

	public void setRegistration_date(Date registration_date) {
		this.registration_date = registration_date;
	}

	public int getAccepted() {
		return accepted;
	}

	public void setAccepted(int accepted) {
		this.accepted = accepted;
	}

	public int getAcceptedByAdmin() {
		return acceptedByAdmin;
	}

	public void setAcceptedByAdmin(int acceptedByAdmin) {
		this.acceptedByAdmin = acceptedByAdmin;
	}

	public Institution getInstitution() {
		return institution;
	}

	public void setInstitution(Institution institution) {
		this.institution = institution;
	}

}
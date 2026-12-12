package com.ziad.models;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "additional_document")
public class AdditionalDocument implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;

	@Lob
	private byte[] document;

	private String encoded_document;
	
	/**
	 * Relations
	 * **/
	@ManyToOne(cascade = CascadeType.DETACH)
	private AdministrativeEnrollment administrative_enrollment;
	
	public AdditionalDocument(int id, byte[] document, String encoded_document,
			AdministrativeEnrollment administrative_enrollment) {
		super();
		this.id = id;
		this.document = document;
		this.encoded_document = encoded_document;
		this.administrative_enrollment = administrative_enrollment;
	}

	public AdditionalDocument(byte[] document, String encoded_document,
			AdministrativeEnrollment administrative_enrollment) {
		super();
		this.document = document;
		this.encoded_document = encoded_document;
		this.administrative_enrollment = administrative_enrollment;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public byte[] getDocument() {
		return document;
	}

	public void setDocument(byte[] document) {
		this.document = document;
	}

	public String getEncoded_document() {
		return encoded_document;
	}

	public void setEncoded_document(String encoded_document) {
		this.encoded_document = encoded_document;
	}

	public AdministrativeEnrollment getAdministrative_enrollment() {
		return administrative_enrollment;
	}

	public void setAdministrative_enrollment(AdministrativeEnrollment administrative_enrollment) {
		this.administrative_enrollment = administrative_enrollment;
	}

}

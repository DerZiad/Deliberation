package com.ziad.models;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.apache.commons.codec.binary.Base64;

import com.ziad.models.compositeid.ComposedAdministrativeEnrollment;

@Entity
@Table(name = "AdministrativeEnrollment")
public class AdministrativeEnrollment implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private ComposedAdministrativeEnrollment composite_association_id;

	@ManyToOne(targetEntity = AcademicYear.class, cascade = CascadeType.ALL)
	private AcademicYear academic_year;

	@Column(name = "date_pre_enrollment")
	private Date date_pre_enrollment;

	@Column(name = "date_valid_enrollment")
	private Date date_valid_enrollment;

	@Column(name = "operator")
	private String operator;

	@Column(name = "scholarship")
	private boolean scholarship;

	@Lob
	private byte[] photo;

	@Lob
	private byte[] bac;

	@Lob
	private byte[] transcript;

	@Lob
	private byte[] birth_certificate;

	@Lob
	private byte[] cin;

	@Transient
	private String encodedPhoto;

	@Transient
	private String encodedBac;

	@Transient
	private String encodedRv;

	@Transient
	private String encodedAn;

	@Transient
	private String encodedCin;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "administrative_enrollment")
	private List<AdditionalDocument> documents;

	public AdministrativeEnrollment() {

	}

	public AdministrativeEnrollment(AcademicYear academic_year, Date date_pre_enrollment,
			Date date_valid_enrollment, String operator, boolean scholarship, byte[] photo, byte[] bac, byte[] transcript,
			byte[] birth_certificate, byte[] cin, String encodedPhoto, String encodedBac, String encodedRv,
			String encodedAn, String encodedCin, List<AdditionalDocument> documents) throws UnsupportedEncodingException {
		super();
		this.academic_year = academic_year;
		this.date_pre_enrollment = date_pre_enrollment;
		this.date_valid_enrollment = date_valid_enrollment;
		this.operator = operator;
		this.scholarship = scholarship;
		this.photo = photo;
		this.bac = bac;
		this.transcript = transcript;
		this.birth_certificate = birth_certificate;
		this.cin = cin;
		encodeAll();
	}

	public AdministrativeEnrollment(ComposedAdministrativeEnrollment composite_association_id,
			AcademicYear academic_year, Date date_pre_enrollment, Date date_valid_enrollment, String operator,
			boolean scholarship, byte[] photo, byte[] bac, byte[] transcript, byte[] birth_certificate, byte[] cin,
			String encodedPhoto, String encodedBac, String encodedRv, String encodedAn, String encodedCin,
			List<AdditionalDocument> documents) throws UnsupportedEncodingException {
		this(academic_year, date_pre_enrollment, date_valid_enrollment, operator, scholarship, photo, bac, transcript,
				birth_certificate, cin, encodedPhoto, encodedBac, encodedRv, encodedAn, encodedCin, documents);
		this.composite_association_id = composite_association_id;
	}

	public AcademicYear getAcademic_year() {
		return academic_year;
	}

	public void setAcademic_year(AcademicYear academic_year) {
		this.academic_year = academic_year;
	}

	public Date getDate_pre_enrollment() {
		return date_pre_enrollment;
	}

	public void setDate_pre_enrollment(Date date_pre_enrollment) {
		this.date_pre_enrollment = date_pre_enrollment;
	}

	public Date getDate_valid_enrollment() {
		return date_valid_enrollment;
	}

	public void setDate_valid_enrollment(Date date_valid_enrollment) {
		this.date_valid_enrollment = date_valid_enrollment;
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	public boolean isScholarship() {
		return scholarship;
	}

	public void setScholarship(boolean scholarship) {
		this.scholarship = scholarship;
	}

	public byte[] getPhoto() {
		return photo;
	}

	public void setPhoto(byte[] photo) {
		this.photo = photo;
	}

	public byte[] getBac() {
		return bac;
	}

	public void setBac(byte[] bac) {
		this.bac = bac;
	}

	public byte[] getTranscript() {
		return transcript;
	}

	public void setTranscript(byte[] transcript) {
		this.transcript = transcript;
	}

	public byte[] getBirth_certificate() {
		return birth_certificate;
	}

	public void setBirth_certificate(byte[] birth_certificate) {
		this.birth_certificate = birth_certificate;
	}

	public byte[] getCin() {
		return cin;
	}

	public void setCin(byte[] cin) {
		this.cin = cin;
	}

	public String getEncodedPhoto() throws UnsupportedEncodingException {
		return encodedPhoto;
	}

	public void setEncodedPhoto(String encodedPhoto) {
		this.encodedPhoto = encodedPhoto;
	}

	public String getEncodedBac() {
		return encodedBac;
	}

	public void setEncodedBac(String encodedBac) {
		this.encodedBac = encodedBac;
	}

	public String getEncodedRv() {
		return encodedRv;
	}

	public void setEncodedRv(String encodedRv) {
		this.encodedRv = encodedRv;
	}

	public String getEncodedAn() {
		return encodedAn;
	}

	public void setEncodedAn(String encodedAn) {
		this.encodedAn = encodedAn;
	}

	public String getEncodedCin() {
		return encodedCin;
	}

	public void setEncodedCin(String encodedCin) {
		this.encodedCin = encodedCin;
	}

	public List<AdditionalDocument> getDocuments() {
		return documents;
	}

	public void setDocuments(List<AdditionalDocument> documents) {
		this.documents = documents;
	}

	public Student getStudent() {
		return composite_association_id.getStudent();
	}

	public void setStudent(Student student) {
		composite_association_id.setStudent(student);
	}

	public Program getProgram() {
		return composite_association_id.getProgram();
	}

	public void setProgram(Program program) {
		composite_association_id.setProgram(program);
	}

	public ComposedAdministrativeEnrollment getComposite_association_id() {
		return composite_association_id;
	}

	public void setComposite_association_id(ComposedAdministrativeEnrollment composite_association_id) {
		this.composite_association_id = composite_association_id;
	}

	public void encodeAll() throws UnsupportedEncodingException {
		if (getPhoto() != null) {
			byte[] encodedphotobyte = Base64.encodeBase64(photo);
			String base64Encoded = new String(encodedphotobyte, "UTF-8");
			setEncodedPhoto(base64Encoded);
		}
		
		if (getBac() != null) {
			byte[] encodedbacbyte = Base64.encodeBase64(bac);
			String base64Encoded = new String(encodedbacbyte, "UTF-8");
			setEncodedBac(base64Encoded);
		}

		if (getTranscript() != null) {

			byte[] encodeBase64Document1 = Base64.encodeBase64(transcript);
			String base64Encoded = new String(encodeBase64Document1, "UTF-8");
			setEncodedRv(base64Encoded);
		}
		if (getBirth_certificate() != null) {
			byte[] encodeBase64Document1 = Base64.encodeBase64(birth_certificate);
			String base64Encoded = new String(encodeBase64Document1, "UTF-8");
			setEncodedAn(base64Encoded);
		}
		if (getCin() != null) {
			byte[] encodeBase64Document1 = Base64.encodeBase64(cin);
			String base64Encoded = new String(encodeBase64Document1, "UTF-8");
			setEncodedCin(base64Encoded);
		}
	}

}

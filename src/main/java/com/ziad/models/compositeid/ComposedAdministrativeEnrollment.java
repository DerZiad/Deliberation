package com.ziad.models.compositeid;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import com.ziad.models.Student;
import com.ziad.models.Program;

import lombok.Data;

@Embeddable
@Data
public class ComposedAdministrativeEnrollment implements Serializable {

	private static final long serialVersionUID = 1L;

	@OneToOne(cascade = CascadeType.DETACH)
	@JoinColumn(nullable = true)
	private Student student;

	@OneToOne(cascade = CascadeType.REFRESH)
	@JoinColumn(nullable = true)
	private Program program;

	public ComposedAdministrativeEnrollment() {

	}

	public ComposedAdministrativeEnrollment(Student student, Program program) {
		super();
		this.student = student;
		this.program = program;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Program getProgram() {
		return program;
	}

	public void setProgram(Program program) {
		this.program = program;
	}

}

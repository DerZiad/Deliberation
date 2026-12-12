package com.ziad.exceptions;

import com.ziad.models.Semester;

public class DeliberationLevelNotAllowed extends Exception {

	private static final long serialVersionUID = 1L;
	private Semester semester;
	private String msg;

	public DeliberationLevelNotAllowed(Semester semester, String msg) {
		super(msg);
		this.semester = semester;
	}

	public Semester getSemester() {
		return semester;
	}

	public void setSemester(Semester semester) {
		this.semester = semester;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

}

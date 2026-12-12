package com.ziad.exceptions;

import com.ziad.models.CourseModule;

public class DeliberationModuleNotAllowed extends Exception {

	private CourseModule module;
	private static final long serialVersionUID = 1L;

	public DeliberationModuleNotAllowed(CourseModule module, String msg) {
		super(msg);
		this.module = module;
	}

	public DeliberationModuleNotAllowed() {

	}

	public CourseModule getModule() {
		return module;
	}

	public void setModule(CourseModule module) {
		this.module = module;
	}

}

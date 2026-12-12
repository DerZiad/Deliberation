package com.ziad.enums;

public enum PedagogicalEnrollmentType {
	SEMESTER("Semester"),MODULE("Module"),ELEMENT("Element");
	private String type;
	private PedagogicalEnrollmentType(String type) {
		this.type  = type;
	}
	
	public String getType() {
		return type;
	}
}

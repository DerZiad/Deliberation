package com.ziad.enums;

/**
 * 
 * @author Ziad Bougrine
 *
 */
public enum AppRole {
	ROLE_ADMIN("ADMIN", "/admin"), ROLE_PROFESSOR("PROF", "/professor"),
	ROLE_PROGRAM_HEAD("PROGRAM_HEAD", "/professor"),
	ROLE_MODULE_HEAD("MODULE_HEAD", "/professor"), ROLE_STUDENT("STUDENT", "/student");

	private String role;
	private String space;

	private AppRole(String role, String space) {
		this.role = role;
		this.space = space;
	}

	public String getSpace() {
		return space;
	}

	public String getRole() {
		return role;
	}
}

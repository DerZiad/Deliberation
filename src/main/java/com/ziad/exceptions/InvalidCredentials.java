package com.ziad.exceptions;

import java.util.HashMap;

public class InvalidCredentials extends Exception {

	/**
	 * 
	 */

	private HashMap<String, String> errors = new HashMap<String, String>();
	private static final long serialVersionUID = 1L;

	public InvalidCredentials(String msg) {
		super(msg);
	}

	public InvalidCredentials() {

	}

	public HashMap<String, String> getErrors() {
		return errors;
	}

	public void setErrors(HashMap<String, String> errors) {
		this.errors = errors;
	}
	
	public String getError(String key) {
		return errors.get(key);
	}
	
	public void addError(String key,String value) {
		errors.put(key, value);
	}
	
	public boolean allow() {
		return errors.size() == 0;
	}
	
	public String toString() {
		String errors = "";
		for (String key : this.errors.keySet()) {
			errors = errors + key + " " + this.errors.get(key) + "\n";
		}
		return errors;
	}
	
}

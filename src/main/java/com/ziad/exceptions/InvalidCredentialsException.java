package com.ziad.exceptions;

/**
 * Thrown when a password change or an email confirmation does not match.
 */
public class InvalidCredentialsException extends Exception {

	private static final long serialVersionUID = 1L;

	public InvalidCredentialsException(String message) {
		super(message);
	}
}

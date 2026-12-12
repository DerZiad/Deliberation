package com.ziad.advices;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.exceptions.AnonymousException;
import com.ziad.exceptions.DataNotFoundExceptions;

/**
 * Turns the application's expected exceptions into the shared error page,
 * with the right HTTP status and a message the user can act on.
 */
@ControllerAdvice
public class ErrorPageAdvice {

	@ExceptionHandler(DataNotFoundExceptions.class)
	public ModelAndView dataNotFound(DataNotFoundExceptions exception, HttpServletResponse response) {
		return errorPage(response, HttpStatus.NOT_FOUND, exception.getMessage());
	}

	@ExceptionHandler(EntityNotFoundException.class)
	public ModelAndView entityNotFound(HttpServletResponse response) {
		return errorPage(response, HttpStatus.NOT_FOUND, "The requested record does not exist or was deleted.");
	}

	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ModelAndView missingParameter(HttpServletResponse response) {
		return errorPage(response, HttpStatus.BAD_REQUEST,
				"Some required information was missing. Go back and fill in every field of the form.");
	}

	@ExceptionHandler(AnonymousException.class)
	public ModelAndView anonymous() {
		return new ModelAndView("redirect:/login");
	}

	private ModelAndView errorPage(HttpServletResponse response, HttpStatus status, String message) {
		response.setStatus(status.value());
		ModelAndView model = new ModelAndView("error");
		model.addObject("status", status.value());
		model.addObject("error", status.getReasonPhrase());
		model.addObject("exception", message);
		return model;
	}
}

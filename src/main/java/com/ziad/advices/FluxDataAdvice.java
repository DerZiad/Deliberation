package com.ziad.advices;

import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
/*
@ControllerAdvice
public class FluxDataAdvice {
	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ModelAndView monitorInvalidDatas(MissingServletRequestParameterException exception) {
		ModelAndView model = new ModelAndView("403");
		model.addObject("exception", "The uploaded data has an unexpected type.");
		return model;
	}
}
*/
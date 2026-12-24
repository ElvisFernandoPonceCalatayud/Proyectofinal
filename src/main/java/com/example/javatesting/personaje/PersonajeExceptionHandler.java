package com.example.javatesting.personaje;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class PersonajeExceptionHandler {

	@ExceptionHandler(PersonajeNoEncontradoException.class)
	public ModelAndView handlePersonajeNoEncontrado(PersonajeNoEncontradoException ex) {
		ModelAndView modelAndView = new ModelAndView("error/404");
		modelAndView.setStatus(org.springframework.http.HttpStatus.NOT_FOUND);
		return modelAndView;
	}

}

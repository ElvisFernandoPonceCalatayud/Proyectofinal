package com.example.javatesting.personaje;

public class PersonajeNoEncontradoException extends RuntimeException {

	public PersonajeNoEncontradoException(String slug) {
		super("Personaje no encontrado: " + slug);
	}

}

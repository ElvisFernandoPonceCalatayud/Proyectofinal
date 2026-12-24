package com.example.javatesting.personaje;

import java.util.List;

public record ArcoArgumental(String titulo, String descripcion, int duracionMin, int capitulos,
		List<String> eventosClave, List<String> personajesPrincipales) {

	public ArcoArgumental {
		eventosClave = List.copyOf(eventosClave);
		personajesPrincipales = List.copyOf(personajesPrincipales);
	}

	public int totalLecciones() {
		return capitulos;
	}
}

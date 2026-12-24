package com.example.javatesting.personaje;

import java.util.List;

public record Personaje(String slug, String nombre, String alias, String descripcion, String universo,
		String afiliacion, int anioDebut, double popularidad, int apariciones, String imagenUrl,
		String estilo, String rareza, String creador, String rol, String biografia, String actualizado,
		List<String> poderes, List<String> habilidades, List<String> equipos, List<String> aliados,
		List<ArcoArgumental> arcos, String proyecto) {

	public Personaje {
		poderes = List.copyOf(poderes);
		habilidades = List.copyOf(habilidades);
		equipos = List.copyOf(equipos);
		aliados = List.copyOf(aliados);
		arcos = List.copyOf(arcos);
	}

	public int arcosCount() {
		return arcos.size();
	}

	public int totalCapitulos() {
		return arcos.stream().mapToInt(ArcoArgumental::capitulos).sum();
	}

}

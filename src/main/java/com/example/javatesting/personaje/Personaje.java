package com.example.javatesting.personaje;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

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

	/**
	 * Extrae el precio referencial en Soles desde {@code biografia}, donde se
	 * edita junto con el resto de datos del modelo.
	 */
	public String precioReferencial() {
		if (biografia == null || biografia.isBlank()) {
			return "Consultar precio";
		}
		String prefijo = "Precio referencial: ";
		String resto = biografia.startsWith(prefijo) ? biografia.substring(prefijo.length()) : biografia;
		return resto.split("\\.", 2)[0].trim();
	}

	/**
	 * Valor numérico del precio referencial en Soles, usado como criterio de
	 * ordenación en el catálogo sin añadir campos nuevos al registro.
	 */
	public int precioNumerico() {
		String digitos = precioReferencial().replaceAll("\\D", "");
		return digitos.isEmpty() ? 0 : Integer.parseInt(digitos);
	}

	/**
	 * Ficha técnica ordenada construida a partir de los campos existentes del
	 * registro, sin añadir campos nuevos ni modificar la firma del record.
	 */
	public Map<String, String> fichaTecnica() {
		Map<String, String> ficha = new LinkedHashMap<>();
		ficha.put("Precio referencial", precioReferencial());
		ficha.put("Año / edición", (rareza == null || rareza.isBlank())
				? String.valueOf(anioDebut)
				: anioDebut + " · " + rareza);
		ficha.put("Cilindrada", apariciones + " cc");
		ficha.put("Tipo de motor", poderes.isEmpty() ? afiliacion : poderes.get(0));

		String iluminacionFrenos = poderes.stream()
			.filter(p -> p.contains("LED") || p.contains("ABS") || p.toLowerCase(Locale.ROOT).contains("disco"))
			.collect(Collectors.joining(" · "));
		ficha.put("Iluminación y frenos",
				iluminacionFrenos.isEmpty() ? "Equipamiento estándar de la línea" : iluminacionFrenos);
		ficha.put("Categoría", universo);
		return ficha;
	}

}

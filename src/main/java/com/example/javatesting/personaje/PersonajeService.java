package com.example.javatesting.personaje;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.HashSet;

import org.springframework.stereotype.Service;

/**
 * Catálogo en memoria de modelos Bajaj Pulsar.
 *
 * Los precios referenciales en Soles (S/) se encuentran en el campo
 * {@code biografia} de cada registro y son fácilmente editables aquí mismo.
 * Las fotos locales se ubican en {@code src/main/resources/static/images/};
 * si un archivo PNG aún no existe, el atributo {@code onerror} de las vistas
 * carga automáticamente {@code /images/moto-default.svg} sin mostrar imagen rota.
 * Los nombres de clases, campos y métodos se conservan intactos para no romper
 * el resto de la aplicación.
 */
@Service
public class PersonajeService {

	private static final String IMAGEN_DEFAULT = "/images/moto-default.svg";
	private static final String IMAGEN_N160_FI = "/images/n160-fi.png";
	private static final String IMAGEN_NS200 = "/images/ns200.png";
	private static final String IMAGEN_NS400Z = "/images/ns400z.png";
	private static final String IMAGEN_N125 = "/images/n125.png";
	private static final String IMAGEN_LS125 = "/images/ls125.png";
	private static final String FABRICANTE = "Bajaj Auto";
	private static final String ACTUALIZADO = "Diciembre 2026";

	private final List<Personaje> personajes = List.of(
			// ===================== N-SERIES =====================
			new Personaje("pulsar-n160-fi-2027", "Bajaj Pulsar N160 FI 2027", "N160 FI 2027",
					"Diseño aerodinámico, foco LED y enfoque urbano para dominar la ciudad cada día.",
					"N-SERIES", "Bajaj Auto · Línea N", 2027, 9.8, 165,
					IMAGEN_N160_FI, "clasico", "NUEVO 2027",
					FABRICANTE, "Urbana · Deportiva ligera",
					"Precio referencial: S/ 10,545. Motor 164.82 cc con inyección electrónica FI, 15.5 HP, ABS doble canal, foco LED y diseño aerodinámico. Pensada para uso urbano con entrega lineal y bajo consumo.",
					ACTUALIZADO,
					List.of("Motor 165 cc FI", "Foco LED", "Diseño aerodinámico", "ABS doble canal", "Enfoque urbano"),
					List.of("Agilidad en tráfico", "Bajo consumo", "Confort de marcha", "Arranque eléctrico"),
					List.of("N-SERIES", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar N150", "Bajaj Pulsar NS160", "Bajaj Pulsar F125"),
					List.of(
							new ArcoArgumental("Diseño y aerodinámica", "Careta afilada, foco LED y líneas pensadas para cortar el viento.", 165, 3,
									List.of("Foco LED delantero", "Careta aerodinámica", "Tablero digital"),
									List.of("N160 FI 2027", "N150", "NS160")),
							new ArcoArgumental("Motor y rendimiento", "Inyección FI y entrega lineal para la ciudad y rutas cortas.", 165, 3,
									List.of("Motor 164.82 cc FI", "15.5 HP", "ABS doble canal"),
									List.of("N160 FI 2027", "N150")),
							new ArcoArgumental("Precio y disponibilidad", "Referencial Perú 2026 con garantía oficial Bajaj Auto.", 165, 2,
									List.of("S/ 10,545", "Garantía oficial", "Concesionarios autorizados"),
									List.of("Bajaj Auto", "N160 FI 2027"))
					),
					"Precio referencial S/ 10,545 · Editable en PersonajeService.java"),

			new Personaje("pulsar-n150", "Bajaj Pulsar N150", "N150",
					"Equilibrio entre economía, diseño moderno y respuesta ágil para el uso diario.",
					"N-SERIES", "Bajaj Auto · Línea N", 2025, 9.3, 150,
					IMAGEN_DEFAULT, "clasico", "URBANA",
					FABRICANTE, "Urbana · Economy",
					"Precio referencial: S/ 9,190. Motor 149.5 cc FI, 14 HP, foco LED y sillín cómodo. Una N-Series accesible con estética deportiva y mantenimiento económico.",
					ACTUALIZADO,
					List.of("Motor 150 cc FI", "Foco LED", "Sillín ergonómico", "Bajo consumo"),
					List.of("Manejo ligero", "Economía de combustible", "Mantenimiento sencillo"),
					List.of("N-SERIES", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar N160 FI 2027", "Bajaj Pulsar N125", "Bajaj Pulsar 150 FI"),
					List.of(
							new ArcoArgumental("Diseño N-Series", "Líneas limpias y faro LED de firma Pulsar.", 150, 3,
									List.of("Faro LED", "Tanque esculpido", "Tablero digital"),
									List.of("N150", "N160 FI 2027", "N125")),
							new ArcoArgumental("Motor y consumo", "149.5 cc con inyección para trayectos urbanos.", 150, 2,
									List.of("Motor 149.5 cc FI", "14 HP", "Consumo eficiente"),
									List.of("N150", "150 FI")),
							new ArcoArgumental("Precio referencial", "Posicionamiento accesible en el segmento 150 cc.", 150, 2,
									List.of("S/ 9,190", "Garantía oficial"),
									List.of("Bajaj Auto", "N150"))
					),
					"Precio referencial S/ 9,190 · Editable en PersonajeService.java"),

			new Personaje("pulsar-n125", "Bajaj Pulsar N125", "N125",
					"Compacta, ligera y económica: la puerta de entrada a la familia N-Series.",
					"N-SERIES", "Bajaj Auto · Línea N", 2025, 9.1, 125,
					IMAGEN_N125, "espionaje", "URBANA",
					FABRICANTE, "Urbana · Entry",
					"Precio referencial: S/ 8,490. Motor 125 cc FI, 12 HP, chasis ligero y foco LED. Ideal para desplazamientos cortos y tráfico denso.",
					ACTUALIZADO,
					List.of("Motor 125 cc FI", "Foco LED", "Chasis ligero", "Bajo consumo"),
					List.of("Agilidad urbana", "Fácil estacionamiento", "Mantenimiento económico"),
					List.of("N-SERIES", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar N150", "Bajaj Pulsar LS125", "Bajaj Pulsar 125"),
					List.of(
							new ArcoArgumental("Diseño compacto", "Proporciones ágiles con identidad N-Series.", 125, 3,
									List.of("Foco LED", "Peso reducido", "Tablero compacto"),
									List.of("N125", "N150")),
							new ArcoArgumental("Motor 125 cc", "Inyección electrónica y entrega suave.", 125, 2,
									List.of("Motor 125 cc FI", "12 HP", "Bajo consumo"),
									List.of("N125", "F125")),
							new ArcoArgumental("Precio referencial", "Una opción accesible para ingresar a Pulsar.", 125, 2,
									List.of("S/ 8,490", "Garantía oficial"),
									List.of("Bajaj Auto", "N125"))
					),
					"Precio referencial S/ 8,490 · Editable en PersonajeService.java"),

			// ===================== NS-SERIES =====================
			new Personaje("pulsar-ns400z", "Bajaj Pulsar NS400Z", "NS400Z",
					"La NS más potente: 373 cc, ADN pistero y tecnología para ir más allá.",
					"NS-SERIES", "Bajaj Auto · Línea NS", 2025, 9.7, 373,
					IMAGEN_NS400Z, "simbionte", "INSIGNIA",
					FABRICANTE, "Sport · Naked potente",
					"Precio referencial: S/ 15,490. Motor 373.3 cc DOHC, 40 HP, ABS doble canal, modos de ride y horquilla invertida. La referencia máxima de la NS-Series.",
					ACTUALIZADO,
					List.of("Motor 373 cc", "40 HP", "ABS doble canal", "Modos de conducción", "Horquilla invertida"),
					List.of("Aceleración contundente", "Estabilidad a alta velocidad", "Frenada segura"),
					List.of("NS-SERIES", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar NS200", "Bajaj Pulsar RS200", "Bajaj Pulsar F250"),
					List.of(
							new ArcoArgumental("Motor 373 cc", "El corazón más grande de la gama NS.", 373, 3,
									List.of("Motor 373.3 cc DOHC", "40 HP", "Modos de ride"),
									List.of("NS400Z", "NS200")),
							new ArcoArgumental("Chasis y frenos", "Horquilla invertida y ABS para domar la potencia.", 373, 3,
									List.of("Horquilla invertida", "ABS doble canal", "Disco delantero grande"),
									List.of("NS400Z", "RS200")),
							new ArcoArgumental("Precio referencial", "Referencial Perú para la NS insignia.", 373, 2,
									List.of("S/ 15,490", "Garantía oficial"),
									List.of("Bajaj Auto", "NS400Z"))
					),
					"Precio referencial S/ 15,490 · Editable en PersonajeService.java"),

			new Personaje("pulsar-ns200", "Bajaj Pulsar NS200", "NS200",
					"El clásico de la NS-Series: 200 cc, triple disco y carácter sport urbano.",
					"NS-SERIES", "Bajaj Auto · Línea NS", 2024, 9.6, 200,
					IMAGEN_NS200, "clasico", "CLÁSICO",
					FABRICANTE, "Sport · Naked urbana",
					"Precio referencial: S/ 11,990. Motor 199.5 cc DOHC, 24.5 HP, freno de triple disco con ABS y chasis tubular. Referente de la categoría 200 cc.",
					ACTUALIZADO,
					List.of("Motor 200 cc", "Triple disco ABS", "24.5 HP", "Chasis tubular", "Foco LED"),
					List.of("Manejo preciso", "Frenada confiable", "Versatilidad urbana"),
					List.of("NS-SERIES", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar NS400Z", "Bajaj Pulsar NS160", "Bajaj Pulsar RS200"),
					List.of(
							new ArcoArgumental("Herencia NS", "Diseño naked que definó una generación.", 200, 3,
									List.of("Careta NS", "Tanque anguloso", "Foco LED"),
									List.of("NS200", "NS160", "NS400Z")),
							new ArcoArgumental("Triple disco", "Seguridad y mordida en cada frenada.", 200, 2,
									List.of("Disco delantero + trasero", "ABS", "Motor 199.5 cc"),
									List.of("NS200", "RS200")),
							new ArcoArgumental("Precio referencial", "Referencial Perú del 200 cc más popular.", 200, 2,
									List.of("S/ 11,990", "Garantía oficial"),
									List.of("Bajaj Auto", "NS200"))
					),
					"Precio referencial S/ 11,990 · Editable en PersonajeService.java"),

			new Personaje("pulsar-ns160", "Bajaj Pulsar NS160", "NS160",
					"Agilidad NS con motor 160 cc: equilibrio entre deportividad y uso diario.",
					"NS-SERIES", "Bajaj Auto · Línea NS", 2024, 9.2, 160,
					IMAGEN_DEFAULT, "tecnologico", "SPORT",
					FABRICANTE, "Sport · Naked ligera",
					"Precio referencial: S/ 10,290. Motor 160.3 cc, 17.2 HP, ABS y geometría ágil inspirada en la NS200.",
					ACTUALIZADO,
					List.of("Motor 160 cc", "17.2 HP", "ABS", "Chasis perimetral"),
					List.of("Agilidad", "Confort urbano", "Bajo consumo"),
					List.of("NS-SERIES", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar NS200", "Bajaj Pulsar N160 FI 2027", "Bajaj Pulsar N150"),
					List.of(
							new ArcoArgumental("Diseño NS", "Estética deportiva de la familia NS en 160 cc.", 160, 2,
									List.of("Careta NS", "Foco LED", "Tanque esculpido"),
									List.of("NS160", "NS200")),
							new ArcoArgumental("Motor 160 cc", "Entrega equilibrada para ciudad y carretera.", 160, 2,
									List.of("Motor 160.3 cc", "17.2 HP", "ABS"),
									List.of("NS160", "N160 FI 2027")),
							new ArcoArgumental("Precio referencial", "Referencial Perú de la NS de entrada.", 160, 2,
									List.of("S/ 10,290", "Garantía oficial"),
									List.of("Bajaj Auto", "NS160"))
					),
					"Precio referencial S/ 10,290 · Editable en PersonajeService.java"),

			// ===================== FI / UG =====================
			new Personaje("pulsar-f125", "Bajaj Pulsar F125", "F125",
					"Tecnología FI y diseño futurista en un paquete 125 cc lleno de equipamiento.",
					"FI / UG", "Bajaj Auto · Serie FI", 2024, 9.1, 125,
					IMAGEN_DEFAULT, "tecnologico", "FI",
					FABRICANTE, "Urbana · Tecnológica",
					"Precio referencial: S/ 9,790. Motor 124.45 cc FI, 11 HP, faro LED, tablero digital y doble disco. La 125 cc más equipada de la línea FI.",
					ACTUALIZADO,
					List.of("Motor 125 cc FI", "Foco LED", "Tablero digital", "Doble disco"),
					List.of("Equipamiento completo", "Economía", "Confort diario"),
					List.of("FI / UG", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar 150 FI", "Bajaj Pulsar UG150", "Bajaj Pulsar N125"),
					List.of(
							new ArcoArgumental("Diseño F125", "Faro LED y careta de líneas futuristas.", 125, 3,
									List.of("Foco LED", "Tablero digital", "Doble disco"),
									List.of("F125", "150 FI")),
							new ArcoArgumental("Inyección FI", "Respuesta suave y consumo contenido.", 125, 2,
									List.of("Motor 124.45 cc FI", "11 HP", "Bajo consumo"),
									List.of("F125", "150 FI")),
							new ArcoArgumental("Precio referencial", "Referencial Perú de la serie FI 125.", 125, 2,
									List.of("S/ 9,790", "Garantía oficial"),
									List.of("Bajaj Auto", "F125"))
					),
					"Precio referencial S/ 9,790 · Editable en PersonajeService.java"),

			new Personaje("pulsar-150-fi", "Bajaj Pulsar 150 FI", "150 FI",
					"El ícono 150 cc con inyección electrónica: confiable, económico y siempre vigente.",
					"FI / UG", "Bajaj Auto · Serie FI", 2025, 9.4, 150,
					IMAGEN_DEFAULT, "clasico", "CLÁSICO",
					FABRICANTE, "Urbana · Clásica FI",
					"Precio referencial: S/ 8,790. Motor 149.5 cc FI, 14 HP, arranque eléctrico y diseño Pulsar clásico. Un referente de durabilidad en el segmento 150.",
					ACTUALIZADO,
					List.of("Motor 150 cc FI", "Arranque eléctrico", "Bajo consumo", "Diseño clásico"),
					List.of("Durabilidad", "Mantenimiento económico", "Manejo cómodo"),
					List.of("FI / UG", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar UG150", "Bajaj Pulsar F125", "Bajaj Pulsar N150"),
					List.of(
							new ArcoArgumental("Legado 150", "La silueta histórica de Pulsar con inyección.", 150, 3,
									List.of("Motor 149.5 cc FI", "Diseño clásico", "Arranque eléctrico"),
									List.of("150 FI", "UG150")),
							new ArcoArgumental("Uso diario", "Confiabilidad para trabajo y estudio.", 150, 2,
									List.of("Bajo consumo", "Uso diario", "14 HP"),
									List.of("150 FI", "N150")),
							new ArcoArgumental("Precio referencial", "Referencial Perú del 150 FI.", 150, 2,
									List.of("S/ 8,790", "Garantía oficial"),
									List.of("Bajaj Auto", "150 FI"))
					),
					"Precio referencial S/ 8,790 · Editable en PersonajeService.java"),

			new Personaje("pulsar-ug150", "Bajaj Pulsar UG150", "UG150",
					"Versión Ultimate Gear del 150: equipamiento extra y presencia renovada.",
					"FI / UG", "Bajaj Auto · Serie UG", 2024, 8.9, 150,
					IMAGEN_DEFAULT, "espionaje", "UG",
					FABRICANTE, "Urbana · Equipada",
					"Precio referencial: S/ 9,290. Motor 149.5 cc FI, 14 HP, grafos UG, foco LED y tablero digital. Una variante más completa del 150 clásico.",
					ACTUALIZADO,
					List.of("Motor 150 cc FI", "Foco LED", "Tablero digital", "Gráficos UG"),
					List.of("Presencia urbana", "Equipamiento extra", "Economía"),
					List.of("FI / UG", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar 150 FI", "Bajaj Pulsar F125", "Bajaj Pulsar LS125"),
					List.of(
							new ArcoArgumental("Acabado UG", "Gráficos exclusivos y detalles renovados.", 150, 3,
									List.of("Gráficos UG", "Foco LED", "Tablero digital"),
									List.of("UG150", "150 FI")),
							new ArcoArgumental("Motor y uso", "El confiable 149.5 cc FI para todos los días.", 150, 2,
									List.of("Motor 149.5 cc FI", "14 HP", "Bajo consumo"),
									List.of("UG150", "150 FI")),
							new ArcoArgumental("Precio referencial", "Referencial Perú de la serie UG.", 150, 2,
									List.of("S/ 9,290", "Garantía oficial"),
									List.of("Bajaj Auto", "UG150"))
					),
					"Precio referencial S/ 9,290 · Editable en PersonajeService.java"),

			// ===================== SPORT =====================
			new Personaje("pulsar-rs200", "Bajaj Pulsar RS200", "RS200",
					"Carenado completo, 200 cc y espíritu de pista para quienes buscan más.",
					"SPORT", "Bajaj Auto · Línea RS", 2024, 9.5, 200,
					IMAGEN_DEFAULT, "simbionte", "PISTERA",
					FABRICANTE, "Sport · Carenada",
					"Precio referencial: S/ 14,290. Motor 199.5 cc DOHC, 24.5 HP, carenado aerodinámico, ABS y faro LED. La Pulsar de enfoque más pistero.",
					ACTUALIZADO,
					List.of("Motor 200 cc", "Carenado aerodinámico", "24.5 HP", "ABS", "Foco LED"),
					List.of("Aerodinámica", "Estabilidad en curva", "Estilo sport"),
					List.of("SPORT", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar NS200", "Bajaj Pulsar NS400Z", "Bajaj Pulsar F250"),
					List.of(
							new ArcoArgumental("Carenado RS", "Diseño cerrado para cortar el aire.", 200, 3,
									List.of("Carenado completo", "Foco LED", "Alerón trasero"),
									List.of("RS200", "NS200")),
							new ArcoArgumental("Rendimiento 200 cc", "Motor DOHC con entrega deportiva.", 200, 3,
									List.of("Motor 199.5 cc", "24.5 HP", "ABS"),
									List.of("RS200", "NS200")),
							new ArcoArgumental("Precio referencial", "Referencial Perú de la RS200.", 200, 2,
									List.of("S/ 14,290", "Garantía oficial"),
									List.of("Bajaj Auto", "RS200"))
					),
					"Precio referencial S/ 14,290 · Editable en PersonajeService.java"),

			new Personaje("pulsar-f250", "Bajaj Pulsar F250", "F250",
					"Floating Pulsar: 250 cc, foco LED y estética moderna entre urbana y sport.",
					"SPORT", "Bajaj Auto · Serie F", 2024, 9.5, 250,
					IMAGEN_DEFAULT, "tecnologico", "SPORT",
					FABRICANTE, "Sport · Naked moderna",
					"Precio referencial: S/ 12,790. Motor 249.4 cc FI, 24.5 HP, faro LED exclusivo, doble disco y suspensión invertida. Una naked moderna con alma Pulsar.",
					ACTUALIZADO,
					List.of("Motor 250 cc FI", "Foco LED", "24.5 HP", "Suspensión invertida"),
					List.of("Manejo equilibrado", "Estilo moderno", "Confort en ruta"),
					List.of("SPORT", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar RS200", "Bajaj Pulsar NS400Z", "Bajaj Pulsar F125"),
					List.of(
							new ArcoArgumental("Identidad F250", "Faro LED flotante y líneas contemporáneas.", 250, 3,
									List.of("Foco LED", "Tanque escultórico", "Tablero digital"),
									List.of("F250", "F125")),
							new ArcoArgumental("Motor 250 cc", "Potencia y suavidad para uso mixto.", 250, 3,
									List.of("Motor 249.4 cc FI", "24.5 HP", "Suspensión invertida"),
									List.of("F250", "NS200")),
							new ArcoArgumental("Precio referencial", "Referencial Perú de la F250.", 250, 2,
									List.of("S/ 12,790", "Garantía oficial"),
									List.of("Bajaj Auto", "F250"))
					),
					"Precio referencial S/ 12,790 · Editable en PersonajeService.java"),

			// ===================== URBANAS =====================
			new Personaje("pulsar-ls125", "Bajaj Pulsar LS125", "LS125",
					"Altura de asiento reducida y manejo amable: urbana, práctica y accesible.",
					"URBANAS", "Bajaj Auto · Serie LS", 2026, 9.0, 125,
					IMAGEN_LS125, "espionaje", "URBANA",
					FABRICANTE, "Urbana · Low Seat",
					"Precio referencial: S/ 7,690. Motor 125 cc FI, 12 HP, asiento bajo y peso contenido. Pensada para pilotos que buscan confianza y facilidad en la ciudad.",
					ACTUALIZADO,
					List.of("Motor 125 cc FI", "Asiento bajo", "Peso ligero", "Bajo consumo"),
					List.of("Fácil manejo", "Acceso cómodo", "Economía urbana"),
					List.of("URBANAS", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar 125", "Bajaj Pulsar N125", "Bajaj Pulsar UG150"),
					List.of(
							new ArcoArgumental("Concepto Low Seat", "Altura reducida para mayor confianza.", 125, 3,
									List.of("Asiento bajo", "Peso contenido", "Cabina ergonómica"),
									List.of("LS125", "Pulsar 125")),
							new ArcoArgumental("Motor 125 cc", "Entrega suave y consumo mínimo.", 125, 2,
									List.of("Motor 125 cc FI", "12 HP", "Bajo consumo"),
									List.of("LS125", "N125")),
							new ArcoArgumental("Precio referencial", "Referencial Perú de la LS125.", 125, 2,
									List.of("S/ 7,690", "Garantía oficial"),
									List.of("Bajaj Auto", "LS125"))
					),
					"Precio referencial S/ 7,690 · Editable en PersonajeService.java"),

			new Personaje("pulsar-125", "Bajaj Pulsar 125", "125",
					"La Pulsar urbana por excelencia: simplicidad, economía y diseño reconocible.",
					"URBANAS", "Bajaj Auto · Serie 125", 2024, 8.8, 125,
					IMAGEN_DEFAULT, "clasico", "URBANA",
					FABRICANTE, "Urbana · Clásica",
					"Precio referencial: S/ 7,490. Motor 124.4 cc, 11.8 HP, asiento dividido y mantenimiento económico. Una opción práctica para el día a día.",
					ACTUALIZADO,
					List.of("Motor 125 cc", "Asiento dividido", "Bajo consumo", "Diseño Pulsar"),
					List.of("Practicidad", "Economía", "Manejo sencillo"),
					List.of("URBANAS", "Bajaj Pulsar"),
					List.of("Bajaj Pulsar LS125", "Bajaj Pulsar N125", "Bajaj Pulsar 150 FI"),
					List.of(
							new ArcoArgumental("Diseño urbano", "Líneas clásicas y asiento dividido.", 125, 3,
									List.of("Asiento dividido", "Foco Pulsar", "Peso ligero"),
									List.of("125", "LS125")),
							new ArcoArgumental("Motor 125 cc", "Confiabilidad para trayectos diarios.", 125, 2,
									List.of("Motor 124.4 cc", "11.8 HP", "Bajo consumo"),
									List.of("125", "150 FI")),
							new ArcoArgumental("Precio referencial", "Referencial Perú de la Pulsar 125.", 125, 2,
									List.of("S/ 7,490", "Garantía oficial"),
									List.of("Bajaj Auto", "125"))
					),
					"Precio referencial S/ 7,490 · Editable en PersonajeService.java")
	);

	public List<Personaje> listar() {
		return personajes;
	}

	public List<Personaje> buscar(String universo, String texto) {
		String universoBuscado = (universo == null) ? "" : universo.trim();
		String textoBuscado = normalizar((texto == null) ? "" : texto.trim());
		return personajes.stream()
			.filter(p -> universoBuscado.isEmpty() || p.universo().equalsIgnoreCase(universoBuscado))
			.filter(p -> textoBuscado.isEmpty() || normalizar(contenido(p)).contains(textoBuscado))
			.toList();
	}

	public List<Personaje> listarPorUniverso(String universo) {
		return buscar(universo, null);
	}

	public Personaje buscarPorSlug(String slug) {
		return personajes.stream()
			.filter(p -> p.slug().equals(slug))
			.findFirst()
			.orElseThrow(() -> new PersonajeNoEncontradoException(slug));
	}

	public List<String> universos() {
		return personajes.stream().map(Personaje::universo).distinct().toList();
	}

	public List<Personaje> destacados() {
		return personajes.stream().limit(3).toList();
	}

	public Estadisticas estadisticas() {
		int cilindradaTotal = personajes.stream().mapToInt(Personaje::apariciones).sum();
		double popularidad = personajes.stream().mapToDouble(Personaje::popularidad).average().orElse(0);
		return new Estadisticas(personajes.size(), cilindradaTotal, popularidad);
	}

	private String contenido(Personaje p) {
		String arcos = String.join(" ", p.arcos().stream().map(ArcoArgumental::titulo).toList());
		return String.join(" ", p.nombre(), p.alias(), p.descripcion(), p.universo(), p.afiliacion(),
				String.valueOf(p.apariciones()), String.join(" ", p.poderes()), String.join(" ", p.habilidades()),
				String.join(" ", p.equipos()), String.join(" ", p.aliados()), arcos);
	}

	private String normalizar(String valor) {
		String sinAcentos = Normalizer.normalize(valor, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
		return sinAcentos.toLowerCase(Locale.ROOT);
	}

	/**
	 * Obtiene modelos relacionados basándose en aliados y categorías en común.
	 * Prioriza: 1) Aliados en común, 2) Categorías en común.
	 */
	public List<Personaje> obtenerRelacionados(String slug, int limite) {
		Personaje actual = buscarPorSlug(slug);
		Set<String> aliadosActual = new HashSet<>(actual.aliados());
		Set<String> equiposActual = new HashSet<>(actual.equipos());

		return personajes.stream()
			.filter(p -> !p.slug().equals(slug))
			.sorted((a, b) -> {
				Set<String> aliadosA = new HashSet<>(a.aliados());
				Set<String> aliadosB = new HashSet<>(b.aliados());
				int comunesA = (int) aliadosA.stream().filter(aliadosActual::contains).count();
				int comunesB = (int) aliadosB.stream().filter(aliadosActual::contains).count();
				if (comunesA != comunesB) return Integer.compare(comunesB, comunesA);

				Set<String> equiposA = new HashSet<>(a.equipos());
				Set<String> equiposB = new HashSet<>(b.equipos());
				int equiposComunesA = (int) equiposA.stream().filter(equiposActual::contains).count();
				int equiposComunesB = (int) equiposB.stream().filter(equiposActual::contains).count();
				if (equiposComunesA != equiposComunesB) return Integer.compare(equiposComunesB, equiposComunesA);

				return 0;
			})
			.limit(limite)
			.toList();
	}

}

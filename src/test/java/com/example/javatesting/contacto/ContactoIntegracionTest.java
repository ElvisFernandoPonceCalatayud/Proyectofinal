package com.example.javatesting.contacto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.CookieManager;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ContactoIntegracionTest {

	@LocalServerPort
	private int puerto;

	@Autowired
	private ContactoService servicio;

	private final HttpClient cliente = HttpClient.newBuilder()
		.cookieHandler(new CookieManager())
		.followRedirects(HttpClient.Redirect.NEVER)
		.build();

	@BeforeEach
	void limpiarMensajes() {
		servicio.limpiar();
	}

	@Test
	void muestraElFormularioDeContacto() throws Exception {
		HttpResponse<String> respuesta = obtener("/contacto");
		String html = respuesta.body();

		assertEquals(200, respuesta.statusCode());
		assertTrue(html.contains("id=\"form-contacto\""));
		assertTrue(html.contains("id=\"nombre\""));
		assertTrue(html.contains("id=\"email\""));
		assertTrue(html.contains("id=\"mensaje\""));
		assertTrue(html.contains("Envíanos un mensaje"));
	}

	@Test
	void unEnvioValidoRedirigeGuardaYConfirma() throws Exception {
		Map<String, String> datos = new LinkedHashMap<>();
		datos.put("nombre", "Ana Pérez");
		datos.put("email", "ana@example.com");
		datos.put("mensaje", "Quiero aprender Java desde cero.");

		HttpResponse<String> respuesta = enviar(datos);

		assertEquals(302, respuesta.statusCode());
		assertTrue(respuesta.headers().firstValue("Location").orElse("").endsWith("/contacto"));
		assertEquals(1, servicio.listar().size());
		assertEquals("Ana Pérez", servicio.listar().get(0).nombre());

		String html = obtener("/contacto").body();
		assertTrue(html.contains("Mensaje enviado correctamente."));
		assertTrue(html.contains("id=\"mensaje-exito\""));
	}

	@Test
	void unEnvioInvalidoMuestraErroresYNoGuarda() throws Exception {
		Map<String, String> datos = new LinkedHashMap<>();
		datos.put("nombre", "");
		datos.put("email", "correo-malo");
		datos.put("mensaje", "Corto");

		HttpResponse<String> respuesta = enviar(datos);
		String html = respuesta.body();

		assertEquals(200, respuesta.statusCode());
		assertTrue(html.contains("id=\"mensaje-error\""));
		assertTrue(html.contains("El nombre es obligatorio."));
		assertTrue(html.contains("El correo no es válido."));
		assertTrue(html.contains("El mensaje debe tener al menos 10 caracteres."));
		assertTrue(servicio.listar().isEmpty());
	}

	@Test
	void conservaLosValoresCuandoElFormularioTieneErrores() throws Exception {
		Map<String, String> datos = new LinkedHashMap<>();
		datos.put("nombre", "Ana");
		datos.put("email", "correo-malo");
		datos.put("mensaje", "Hola mundo!");

		String html = enviar(datos).body();

		assertTrue(html.contains("value=\"Ana\""));
		assertTrue(html.contains("value=\"correo-malo\""));
		assertTrue(html.contains("Hola mundo!"));
	}

	@Test
	void rechazaUnMensajeDemasiadoLargo() throws Exception {
		Map<String, String> datos = new LinkedHashMap<>();
		datos.put("nombre", "Ana");
		datos.put("email", "ana@example.com");
		datos.put("mensaje", "a".repeat(ContactoService.MENSAJE_MAX + 1));

		String html = enviar(datos).body();

		assertTrue(html.contains("El mensaje no puede superar los 1000 caracteres."));
		assertTrue(servicio.listar().isEmpty());
	}

	@Test
	void normalizaElNombreYElCorreoAlGuardar() throws Exception {
		Map<String, String> datos = new LinkedHashMap<>();
		datos.put("nombre", "  José Pérez  ");
		datos.put("email", " JOSE@EXAMPLE.COM ");
		datos.put("mensaje", "  Quiero aprender programación.  ");

		enviar(datos);

		MensajeContacto mensaje = servicio.listar().get(0);
		assertEquals("José Pérez", mensaje.nombre());
		assertEquals("jose@example.com", mensaje.email());
		assertEquals("Quiero aprender programación.", mensaje.mensaje());
	}

	private HttpResponse<String> obtener(String ruta) throws Exception {
		HttpRequest peticion = HttpRequest.newBuilder(URI.create(url(ruta))).GET().build();
		return cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
	}

	private HttpResponse<String> enviar(Map<String, String> datos) throws Exception {
		String cuerpo = datos.entrySet()
			.stream()
			.map(entrada -> URLEncoder.encode(entrada.getKey(), StandardCharsets.UTF_8) + "="
					+ URLEncoder.encode(entrada.getValue(), StandardCharsets.UTF_8))
			.collect(Collectors.joining("&"));
		HttpRequest peticion = HttpRequest.newBuilder(URI.create(url("/contacto")))
			.header("Content-Type", "application/x-www-form-urlencoded")
			.POST(HttpRequest.BodyPublishers.ofString(cuerpo))
			.build();
		return cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
	}

	private String url(String ruta) {
		return "http://localhost:" + puerto + ruta;
	}

}

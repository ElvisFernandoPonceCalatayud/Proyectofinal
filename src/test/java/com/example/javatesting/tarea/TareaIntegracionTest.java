package com.example.javatesting.tarea;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.CookieManager;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TareaIntegracionTest {

	@LocalServerPort
	private int puerto;

	@Autowired
	private TareaRepository repositorio;

	private final HttpClient cliente = HttpClient.newBuilder()
		.cookieHandler(new CookieManager())
		.followRedirects(HttpClient.Redirect.NEVER)
		.build();

	@BeforeEach
	void limpiarRepositorio() {
		repositorio.deleteAll();
	}

	@Test
	void laPaginaPrincipalMuestraElLaboratorioYElFormulario() throws Exception {
		String html = obtener("/").body();

		assertTrue(html.contains("Marvel Catalog"));
		assertTrue(html.contains("Personajes del Universo Marvel"));
		assertTrue(html.contains("id=\"form-tarea\""));
		assertTrue(html.contains("Gestor de tareas"));
	}

	@Test
	void creaUnaTareaYApareceEnLaLista() throws Exception {
		HttpResponse<String> respuesta = enviarFormulario("/tareas", "titulo=Comprar+pan");

		assertEquals(302, respuesta.statusCode());
		String html = obtener("/").body();
		assertTrue(html.contains("Comprar pan"));
		assertTrue(html.contains("Pendiente"));
		assertTrue(html.contains("Tarea creada correctamente."));
	}

	@Test
	void rechazaUnaTareaConTituloVacio() throws Exception {
		enviarFormulario("/tareas", "titulo=");

		String html = obtener("/").body();

		assertTrue(html.contains("El título es obligatorio"));
		assertTrue(html.contains("id=\"lista-vacia\""));
		assertFalse(html.contains("data-id="));
	}

	@Test
	void completaUnaTareaYCambiaSuEstado() throws Exception {
		enviarFormulario("/tareas", "titulo=Estudiar+Selenium");
		obtener("/");
		Long id = repositorio.findAll().get(0).getId();

		enviarFormulario("/tareas/" + id + "/completar", "");

		String html = obtener("/").body();
		assertTrue(html.contains("tarea completada"));
		assertTrue(html.contains("Completada"));
	}

	@Test
	void eliminaUnaTareaDeLaLista() throws Exception {
		enviarFormulario("/tareas", "titulo=Tarea+efímera");
		obtener("/");
		Long id = repositorio.findAll().get(0).getId();

		enviarFormulario("/tareas/" + id + "/eliminar", "");

		String html = obtener("/").body();
		assertFalse(html.contains("Tarea efímera"));
		assertTrue(html.contains("Tarea eliminada."));
	}

	private HttpResponse<String> obtener(String ruta) throws Exception {
		HttpRequest peticion = HttpRequest.newBuilder(URI.create(url(ruta))).GET().build();
		return cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
	}

	private HttpResponse<String> enviarFormulario(String ruta, String cuerpo) throws Exception {
		HttpRequest peticion = HttpRequest.newBuilder(URI.create(url(ruta)))
			.header("Content-Type", "application/x-www-form-urlencoded")
			.POST(HttpRequest.BodyPublishers.ofString(cuerpo))
			.build();
		return cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
	}

	private String url(String ruta) {
		return "http://localhost:" + puerto + ruta;
	}

}

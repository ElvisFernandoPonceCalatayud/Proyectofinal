package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import com.example.javatesting.e2e.pages.CatalogoPage;
import com.example.javatesting.e2e.pages.ContactoPage;
import com.example.javatesting.e2e.pages.InicioPage;
import com.example.javatesting.e2e.pages.PersonajeDetallePage;

/**
 * Pruebas E2E que se ejecutan con Chrome, Edge y Firefox. Cada navegador usa su
 * driver de la carpeta {@code driver/} y se omite si no está instalado.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CrossBrowserE2EIT {

	@LocalServerPort
	private int puerto;

	@ParameterizedTest(name = "{0}")
	@MethodSource("navegadores")
	void navegaPorElCatalogoYAbraUnPersonaje(String navegador) {
		Assumptions.assumeTrue(DriverFactory.disponible(navegador), navegador + " no está instalado");
		WebDriver driver = DriverFactory.crear(navegador);
		try {
			String baseUrl = baseUrl();
			InicioPage inicio = new InicioPage(driver, baseUrl).abrir();
			assertTrue(inicio.tituloDocumento().contains("Pulsar Catalog"));

			CatalogoPage catalogo = inicio.irACursos();
			assertEquals("Modelos Bajaj Pulsar", catalogo.titulo());

			PersonajeDetallePage detalle = catalogo.abrirPersonaje("pulsar-n160-fi-2027");
			assertEquals("Bajaj Pulsar N160 FI 2027 / N160 FI 2027", detalle.titulo());
			assertTrue(detalle.fuente().contains("Secciones de la ficha"));
		}
		finally {
			driver.quit();
		}
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("navegadores")
	void enviaElFormularioDeContacto(String navegador) {
		Assumptions.assumeTrue(DriverFactory.disponible(navegador), navegador + " no está instalado");
		WebDriver driver = DriverFactory.crear(navegador);
		try {
			ContactoPage contacto = new ContactoPage(driver, baseUrl()).abrir();
			assertEquals("Hablemos", contacto.titulo());

			contacto.completar("Prueba " + navegador, navegador + ".e2e@example.com",
					"Mensaje de prueba desde " + navegador + ".").enviar();

			assertTrue(contacto.mensajeExito().contains("Mensaje enviado correctamente."));
		}
		finally {
			driver.quit();
		}
	}

	static Stream<String> navegadores() {
		return DriverFactory.NAVEGADORES.stream();
	}

	private String baseUrl() {
		return "http://localhost:" + puerto;
	}

}

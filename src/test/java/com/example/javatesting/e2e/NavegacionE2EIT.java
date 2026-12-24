package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.javatesting.e2e.pages.AcercaPage;
import com.example.javatesting.e2e.pages.CatalogoPage;
import com.example.javatesting.e2e.pages.ContactoPage;
import com.example.javatesting.e2e.pages.Pagina404Page;
import com.example.javatesting.e2e.pages.RutaPage;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class NavegacionE2EIT extends E2EBase {

	@Test
	void validaElFormularioDeContactoMostrandoErrores() {
		try {
			ContactoPage contacto = new ContactoPage(driver, baseUrl()).abrir();
			contacto.completar("Ana", "ana@example.com", "Corto").enviar();

			assertTrue(contacto.mensajeError().contains("El mensaje debe tener al menos 10 caracteres."));
			assertTrue(contacto.urlActual().endsWith("/contacto"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("contacto-errores");
			throw ex;
		}
	}

	@Test
	void muestraUnaPagina404Amigable() {
		try {
			Pagina404Page pagina = new Pagina404Page(driver, baseUrl()).abrir("/personajes/modelo-que-no-existe");

			assertEquals("Moto no encontrada", pagina.titulo());
			assertEquals("404", pagina.codigo());
			assertTrue(pagina.ofreceVolverAlInicio());
			assertTrue(pagina.fuente().contains("Categorías y modelos"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("pagina-404");
			throw ex;
		}
	}

	@Test
	void elPieDePaginaNavegaAlCatalogoYAlContacto() {
		try {
			CatalogoPage catalogo = new CatalogoPage(driver, baseUrl()).abrir();
			catalogo.clickEnPie("Contacto");
			espera.until(ExpectedConditions.urlContains("/contacto"));

			ContactoPage contacto = new ContactoPage(driver, baseUrl());
			assertEquals("Hablemos", contacto.titulo());

			contacto.clickEnPie("Todas las motos");
			espera.until(ExpectedConditions.urlContains("/personajes"));
			assertEquals("Modelos Bajaj Pulsar", new CatalogoPage(driver, baseUrl()).titulo());
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("pie-pagina");
			throw ex;
		}
	}

	@Test
	void abreElMenuDeNavegacionEnPantallasPequenas() {
		try {
			CatalogoPage catalogo = new CatalogoPage(driver, baseUrl()).abrir();
			catalogo.redimensionar(900, 800);

			catalogo.abrirMenu();
			assertTrue(catalogo.menuAbierto());
			assertEquals("true", catalogo.ariaMenu());

			catalogo.clickEnMenu("Categorías");
			espera.until(ExpectedConditions.urlContains("/ruta"));
			assertEquals("Categorías y líneas Pulsar", new RutaPage(driver, baseUrl()).titulo());
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("menu-movil");
			throw ex;
		}
	}

	@Test
	void marcaLaSeccionActivaEnLaNavegacion() {
		try {
			CatalogoPage catalogo = new CatalogoPage(driver, baseUrl()).abrir();
			assertTrue(catalogo.navegacionActiva("nav-personajes"));

			RutaPage ruta = new RutaPage(driver, baseUrl()).abrir();
			assertTrue(ruta.navegacionActiva("nav-ruta"));

			AcercaPage acerca = new AcercaPage(driver, baseUrl()).abrir();
			assertTrue(acerca.navegacionActiva("nav-acerca"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("nav-activa");
			throw ex;
		}
	}

}

package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.javatesting.e2e.pages.AcercaPage;
import com.example.javatesting.e2e.pages.CatalogoPage;
import com.example.javatesting.e2e.pages.ContactoPage;
import com.example.javatesting.e2e.pages.InicioPage;
import com.example.javatesting.e2e.pages.PersonajeDetallePage;
import com.example.javatesting.e2e.pages.RutaPage;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CatalogoE2EIT extends E2EBase {

	@Test
	void navegaPorElCatalogoFiltraYAbreUnModelo() {
		try {
			InicioPage inicio = new InicioPage(driver, baseUrl()).abrir();
			assertTrue(inicio.tituloDocumento().contains("Pulsar Catalog"));

			CatalogoPage catalogo = inicio.irACursos();
			assertEquals("Modelos Bajaj Pulsar", catalogo.titulo());

			catalogo.filtrarPorUniverso("N-SERIES");
			assertTrue(catalogo.contieneCurso("N160 FI 2027"));
			assertTrue(catalogo.contieneCurso("N125"));
			assertFalse(catalogo.contieneCurso("NS400Z"));

			PersonajeDetallePage detalle = catalogo.abrirPersonaje("pulsar-n160-fi-2027");
			assertEquals("Bajaj Pulsar N160 FI 2027 / N160 FI 2027", detalle.titulo());
			assertTrue(detalle.fuente().contains("Secciones de la ficha"));
			assertTrue(detalle.fuente().contains("Características principales"));
			assertTrue(detalle.fuente().contains("Categorías principales"));
			assertTrue(detalle.fuente().contains("Modelos relacionados"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("catalogo");
			throw ex;
		}
	}

	@Test
	void buscaModelosPorTextoYCombinaConLaCategoria() {
		try {
			CatalogoPage catalogo = new CatalogoPage(driver, baseUrl()).abrir();

			catalogo.buscar("n160");
			// "n160" coincide con N160 FI 2027 y con modelos que lo mencionan como aliado
			assertEquals(3, catalogo.cantidadCursos());
			assertTrue(catalogo.contieneCurso("N160 FI 2027"));
			assertFalse(catalogo.contieneCurso("NS400Z"));

			catalogo.limpiarFiltros();
			catalogo.filtrarPorUniverso("NS-SERIES");
			catalogo.buscar("400");
			assertEquals(2, catalogo.cantidadCursos());
			assertTrue(catalogo.contieneCurso("NS400Z"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("catalogo-busqueda");
			throw ex;
		}
	}

	@Test
	void despliegaLasSeccionesYCaracteristicasDelModelo() {
		try {
			PersonajeDetallePage detalle = new PersonajeDetallePage(driver, baseUrl()).abrir("pulsar-n160-fi-2027");

			assertTrue(detalle.cantidadArcos() > 1);
			assertFalse(detalle.arcoAbierto(1));

			detalle.abrirArco(1);
			assertTrue(detalle.arcoAbierto(1));
			// Verificar que la sección tiene contenido (no está vacía)
			String contenido = detalle.contenidoArco(1);
			assertTrue(contenido.length() > 50, "La sección debería tener contenido sustancial: " + contenido);

			detalle.compartir();
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("detalle-modelo");
			throw ex;
		}
	}

	@Test
	void navegaPorLasCategoriasYLaPaginaAcerca() {
		try {
			InicioPage inicio = new InicioPage(driver, baseUrl()).abrir();

			RutaPage ruta = inicio.irARuta();
			assertEquals("Categorías y líneas Pulsar", ruta.titulo());
			assertTrue(ruta.fuente().contains("N-SERIES"));

			AcercaPage acerca = new InicioPage(driver, baseUrl()).abrir().irAAcerca();
			assertEquals("Acerca de Pulsar Catalog", acerca.titulo());
			assertTrue(acerca.fuente().contains("El dominio perfecto para aprender testing"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("paginas");
			throw ex;
		}
	}

	@Test
	void enviaElFormularioDeContacto() {
		try {
			ContactoPage contacto = new ContactoPage(driver, baseUrl()).abrir();
			assertEquals("Hablemos", contacto.titulo());

			contacto.completar("Fan E2E", "fan.e2e@example.com",
					"Quiero sugerir la Bajaj Pulsar RS200 para el catálogo.").enviar();

			assertTrue(contacto.mensajeExito().contains("Mensaje enviado correctamente."));
			assertTrue(contacto.urlActual().endsWith("/contacto"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("contacto");
			throw ex;
		}
	}

}

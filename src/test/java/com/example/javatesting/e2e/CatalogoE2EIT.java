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
	void navegaPorElCatalogoFiltraYAbreUnPersonaje() {
		try {
			InicioPage inicio = new InicioPage(driver, baseUrl()).abrir();
			assertTrue(inicio.tituloDocumento().contains("Marvel Catalog"));

			CatalogoPage catalogo = inicio.irACursos();
			assertEquals("Personajes de Marvel", catalogo.titulo());

			catalogo.filtrarPorUniverso("Marvel 616");
			assertTrue(catalogo.contieneCurso("Spider-Man"));
			assertTrue(catalogo.contieneCurso("Capitán América"));
			assertFalse(catalogo.contieneCurso("Gamora"));

			PersonajeDetallePage detalle = catalogo.abrirPersonaje("spider-man");
			assertEquals("Peter Parker / Spider-Man", detalle.titulo());
			assertTrue(detalle.fuente().contains("Arcos argumentales"));
			assertTrue(detalle.fuente().contains("Poderes principales"));
			assertTrue(detalle.fuente().contains("Equipos principales"));
			assertTrue(detalle.fuente().contains("Aliados"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("catalogo");
			throw ex;
		}
	}

	@Test
	void buscaPersonajesPorTextoYCombinaConElUniverso() {
		try {
			CatalogoPage catalogo = new CatalogoPage(driver, baseUrl()).abrir();

			catalogo.buscar("spider");
			// "spider" coincide con Spider-Man, Miles Morales, Venom, Daredevil, Punisher, Luke Cage, Ms. Marvel, Sentry, Captain Marvel
			assertEquals(9, catalogo.cantidadCursos());
			assertTrue(catalogo.contieneCurso("Spider-Man"));
			assertFalse(catalogo.contieneCurso("Iron Man"));

			catalogo.limpiarFiltros();
			catalogo.filtrarPorUniverso("Cosmico");
			catalogo.buscar("gamora");
			// "gamora" en universo Cosmico coincide con Gamora, Rocket, Groot, Silver Surfer (mencionan a Gamora en arcos/aliados)
			assertEquals(4, catalogo.cantidadCursos());
			assertTrue(catalogo.contieneCurso("Gamora"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("catalogo-busqueda");
			throw ex;
		}
	}

	@Test
	void despliegaLosArcosYPoderesDelPersonaje() {
		try {
			PersonajeDetallePage detalle = new PersonajeDetallePage(driver, baseUrl()).abrir("spider-man");

			assertTrue(detalle.cantidadArcos() > 1);
			assertFalse(detalle.arcoAbierto(1));

			detalle.abrirArco(1);
			assertTrue(detalle.arcoAbierto(1));
			// Verificar que el arco tiene contenido (no está vacío)
			String contenido = detalle.contenidoArco(1);
			assertTrue(contenido.length() > 50, "El arco debería tener contenido sustancial: " + contenido);

			detalle.compartir();
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("detalle-personaje");
			throw ex;
		}
	}

	@Test
	void navegaPorLosUniversosYLaPaginaAcerca() {
		try {
			InicioPage inicio = new InicioPage(driver, baseUrl()).abrir();

			RutaPage ruta = inicio.irARuta();
			assertEquals("Universos y sagas épicas", ruta.titulo());
			assertTrue(ruta.fuente().contains("Marvel 616"));

			AcercaPage acerca = new InicioPage(driver, baseUrl()).abrir().irAAcerca();
			assertEquals("Acerca de Marvel Catalog", acerca.titulo());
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
					"Quiero sugerir a Deadpool para el catálogo.").enviar();

			assertTrue(contacto.mensajeExito().contains("Mensaje enviado correctamente."));
			assertTrue(contacto.urlActual().endsWith("/contacto"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("contacto");
			throw ex;
		}
	}

}

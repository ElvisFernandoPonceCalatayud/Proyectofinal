package com.example.javatesting.personaje;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;

class PersonajeServiceTest {

	private final PersonajeService service = new PersonajeService();

	@Test
	void listaTreceModelos() {
		assertEquals(13, service.listar().size());
	}

	@Test
	void buscaUnModeloPorSuSlug() {
		Personaje personaje = service.buscarPorSlug("pulsar-n160-fi-2027");

		assertEquals("Bajaj Pulsar N160 FI 2027", personaje.nombre());
		assertEquals("N160 FI 2027", personaje.alias());
		assertEquals("N-SERIES", personaje.universo());
		assertEquals("Bajaj Auto", personaje.creador());
		assertTrue(personaje.biografia().contains("S/ 10,545"));
	}

	@Test
	void fallaAlBuscarUnSlugInexistente() {
		assertThrows(PersonajeNoEncontradoException.class, () -> service.buscarPorSlug("modelo-fantasma"));
	}

	@Test
	void filtraPorCategoriaSinImportarMayusculasNiEspacios() {
		List<Personaje> personajes = service.listarPorUniverso("  n-series ");

		assertEquals(3, personajes.size());
		assertTrue(personajes.stream().allMatch(p -> p.universo().equals("N-SERIES")));
	}

	@Test
	void devuelveTodosLosModelosCuandoLaCategoriaEstaVacia() {
		assertEquals(13, service.listarPorUniverso(null).size());
		assertEquals(13, service.listarPorUniverso("   ").size());
	}

	@Test
	void devuelveUnaListaVaciaParaUnaCategoriaDesconocida() {
		assertTrue(service.listarPorUniverso("Desconocido").isEmpty());
	}

	@Test
	void listaLasCategoriasSinRepetir() {
		List<String> universos = service.universos();
		assertEquals(5, universos.size());
		assertTrue(universos.contains("N-SERIES"));
		assertTrue(universos.contains("NS-SERIES"));
		assertTrue(universos.contains("FI / UG"));
		assertTrue(universos.contains("SPORT"));
		assertTrue(universos.contains("URBANAS"));
	}

	@Test
	void devuelveTresModelosDestacados() {
		List<Personaje> destacados = service.destacados();

		assertEquals(3, destacados.size());
		assertEquals("pulsar-n160-fi-2027", destacados.get(0).slug());
	}

	@Test
	void losSlugsSonUnicos() {
		Set<String> slugs = service.listar().stream().map(Personaje::slug).collect(Collectors.toSet());

		assertEquals(service.listar().size(), slugs.size());
	}

	@Test
	void todosLosModelosTienenCaracteristicasPrestacionesYCategorias() {
		assertTrue(service.listar()
			.stream()
			.allMatch(p -> !p.poderes().isEmpty() && !p.habilidades().isEmpty()
					&& !p.equipos().isEmpty() && !p.aliados().isEmpty()
					&& !p.arcos().isEmpty()));
	}

	@Test
	void buscaPorCaracteristicasSinImportarAcentosNiMayusculas() {
		List<Personaje> personajes = service.buscar(null, "AERODINAMICO");

		assertFalse(personajes.isEmpty());
		assertTrue(personajes.stream().anyMatch(p -> p.slug().equals("pulsar-n160-fi-2027")));
	}

	@Test
	void buscaPorCategoriaYCilindrada() {
		// "actualizado" no está en el contenido buscable
		assertEquals(0, service.buscar(null, "actualizado").size());
		// "bajaj pulsar" está en equipos de todos los modelos
		assertEquals(13, service.buscar(null, "bajaj pulsar").size());
		// "n-series" está en la categoría/equipos de los modelos N-SERIES
		assertEquals(3, service.buscar(null, "n-series").size());
		// "373" coincide con la cilindrada de la NS400Z
		assertEquals(1, service.buscar(null, "373").size());
	}

	@Test
	void combinaCategoriaYTextoDeBusqueda() {
		// NS400Z coincide por alias y NS200 la menciona como aliada
		List<Personaje> personajes = service.buscar("NS-SERIES", "400");

		assertEquals(2, personajes.size());
		assertTrue(personajes.stream().allMatch(p -> p.universo().equals("NS-SERIES")));
	}

	@Test
	void calculaLasEstadisticasDelCatalogo() {
		Estadisticas estadisticas = service.estadisticas();

		assertEquals(13, estadisticas.totalPersonajes());
		assertEquals(service.listar().stream().mapToInt(Personaje::apariciones).sum(), estadisticas.totalApariciones());
		assertTrue(estadisticas.popularidadMedia() >= 9.0 && estadisticas.popularidadMedia() <= 10.0);
	}

	@Test
	void losArcosSonCoherentesConCapitulosYEventos() {
		assertTrue(service.listar().stream().allMatch(p -> p.arcosCount() == p.arcos().size()
				&& p.totalCapitulos() == p.arcos().stream().mapToInt(ArcoArgumental::capitulos).sum()
				&& p.totalCapitulos() >= p.arcosCount()));
	}

	@Test
	void losModelosApuntanAImagenesLocalesSinEspacios() {
		assertEquals("/images/n160-fi.png", service.buscarPorSlug("pulsar-n160-fi-2027").imagenUrl());
		assertEquals("/images/ns200.png", service.buscarPorSlug("pulsar-ns200").imagenUrl());
		assertEquals("/images/ns400z.png", service.buscarPorSlug("pulsar-ns400z").imagenUrl());
		assertEquals("/images/n125.png", service.buscarPorSlug("pulsar-n125").imagenUrl());
		assertEquals("/images/ls125.png", service.buscarPorSlug("pulsar-ls125").imagenUrl());
		assertTrue(service.listar().stream().allMatch(p -> p.imagenUrl().startsWith("/images/")
				&& !p.imagenUrl().contains(" ")));
	}

	@Test
	void laFichaTecnicaResumeLosCamposExistentes() {
		Personaje n160 = service.buscarPorSlug("pulsar-n160-fi-2027");

		assertEquals("S/ 10,545", n160.precioReferencial());
		assertEquals(10545, n160.precioNumerico());
		assertEquals(15490, service.buscarPorSlug("pulsar-ns400z").precioNumerico());
		assertEquals(7490, service.buscarPorSlug("pulsar-125").precioNumerico());
		assertEquals("S/ 10,545", n160.fichaTecnica().get("Precio referencial"));
		assertEquals("2027 · NUEVO 2027", n160.fichaTecnica().get("Año / edición"));
		assertEquals("165 cc", n160.fichaTecnica().get("Cilindrada"));
		assertEquals("Motor 165 cc FI", n160.fichaTecnica().get("Tipo de motor"));
		assertEquals("Foco LED · ABS doble canal", n160.fichaTecnica().get("Iluminación y frenos"));
		assertEquals("N-SERIES", n160.fichaTecnica().get("Categoría"));
		assertTrue(service.listar().stream().allMatch(p -> p.fichaTecnica().size() == 6));
	}

}

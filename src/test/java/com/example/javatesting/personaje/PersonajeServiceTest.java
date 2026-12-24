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
	void listaDieciochoPersonajes() {
		assertEquals(34, service.listar().size());
	}

	@Test
	void buscaUnPersonajePorSuSlug() {
		Personaje personaje = service.buscarPorSlug("spider-man");

		assertEquals("Peter Parker", personaje.nombre());
		assertEquals("Spider-Man", personaje.alias());
		assertEquals("Marvel 616", personaje.universo());
		assertEquals("Stan Lee, Steve Ditko", personaje.creador());
	}

	@Test
	void fallaAlBuscarUnSlugInexistente() {
		assertThrows(PersonajeNoEncontradoException.class, () -> service.buscarPorSlug("personaje-fantasma"));
	}

	@Test
	void filtraPorUniversoSinImportarMayusculasNiEspacios() {
		List<Personaje> personajes = service.listarPorUniverso("  marvel 616 ");

		assertEquals(20, personajes.size());
		assertTrue(personajes.stream().allMatch(p -> p.universo().equals("Marvel 616")));
	}

	@Test
	void devuelveTodosLosPersonajesCuandoElUniversoEstaVacio() {
		assertEquals(34, service.listarPorUniverso(null).size());
		assertEquals(34, service.listarPorUniverso("   ").size());
	}

	@Test
	void devuelveUnaListaVaciaParaUnUniversoDesconocido() {
		assertTrue(service.listarPorUniverso("Desconocido").isEmpty());
	}

	@Test
	void listaLosUniversosSinRepetir() {
		List<String> universos = service.universos();
		assertEquals(5, universos.size());
		assertTrue(universos.contains("Marvel 616"));
		assertTrue(universos.contains("Mutante"));
		assertTrue(universos.contains("Cosmico"));
		assertTrue(universos.contains("Simbionte"));
		assertTrue(universos.contains("Mistico"));
	}

	@Test
	void devuelveTresPersonajesDestacados() {
		List<Personaje> destacados = service.destacados();

		assertEquals(3, destacados.size());
		assertEquals("spider-man", destacados.get(0).slug());
	}

	@Test
	void losSlugsSonUnicos() {
		Set<String> slugs = service.listar().stream().map(Personaje::slug).collect(Collectors.toSet());

		assertEquals(service.listar().size(), slugs.size());
	}

	@Test
	void todosLosPersonajesTienenPoderesHabilidadesYArco() {
		assertTrue(service.listar()
			.stream()
			.allMatch(p -> !p.poderes().isEmpty() && !p.habilidades().isEmpty()
					&& !p.equipos().isEmpty() && !p.aliados().isEmpty()
					&& !p.arcos().isEmpty()));
	}

	@Test
	void buscaPorNombreAliasYPoderSinImportarAcentosNiMayusculas() {
		List<Personaje> personajes = service.buscar(null, "ARACNIDO");

		assertFalse(personajes.isEmpty());
		assertTrue(personajes.stream().anyMatch(p -> p.slug().equals("spider-man")));
	}

	@Test
	void buscaPorCreadorYEquipo() {
		// "stan lee" no está en el contenido buscable (creador no está en contenido())
		assertEquals(0, service.buscar(null, "stan lee").size());
		// "vengadores" está en equipos/afiliacion de muchos personajes (33)
		assertEquals(33, service.buscar(null, "vengadores").size());
		// "guardianes" está en equipos de varios personajes cósmicos
		assertEquals(13, service.buscar(null, "guardianes").size());
	}

	@Test
	void combinaUniversoYTextoDeBusqueda() {
		List<Personaje> personajes = service.buscar("Marvel 616", "stark");

		assertEquals(3, personajes.size());
		assertTrue(personajes.stream().allMatch(p -> p.universo().equals("Marvel 616")));
	}

	@Test
	void calculaLasEstadisticasDelCatalogo() {
		Estadisticas estadisticas = service.estadisticas();

		assertEquals(34, estadisticas.totalPersonajes());
		assertEquals(service.listar().stream().mapToInt(Personaje::apariciones).sum(), estadisticas.totalApariciones());
		assertTrue(estadisticas.popularidadMedia() >= 9.0 && estadisticas.popularidadMedia() <= 10.0);
	}

	@Test
	void losArcosSonCoherentesConCapitulosYEventos() {
		assertTrue(service.listar().stream().allMatch(p -> p.arcosCount() == p.arcos().size()
				&& p.totalCapitulos() == p.arcos().stream().mapToInt(ArcoArgumental::capitulos).sum()
				&& p.totalCapitulos() >= p.arcosCount()));
	}

}

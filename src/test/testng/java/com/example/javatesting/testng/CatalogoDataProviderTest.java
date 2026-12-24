package com.example.javatesting.testng;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.List;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.example.javatesting.personaje.Personaje;
import com.example.javatesting.personaje.PersonajeService;

/**
 * Demostración de TestNG con DataProvider: el mismo caso se ejecuta con varios
 * conjuntos de datos sin duplicar el código de la prueba.
 */
public class CatalogoDataProviderTest {

	private PersonajeService servicio;

	@BeforeClass
	public void prepararServicio() {
		servicio = new PersonajeService();
	}

	@DataProvider(name = "personajes")
	public Object[][] personajes() {
		return new Object[][] {
				{ "spider-man", "Peter Parker", "Spider-Man", "Marvel 616" },
				{ "iron-man", "Tony Stark", "Iron Man", "Marvel 616" },
				{ "captain-america", "Steve Rogers", "Capitán América", "Marvel 616" },
				{ "thor", "Thor Odinson", "Thor", "Marvel 616" },
				{ "hulk", "Bruce Banner", "Hulk", "Marvel 616" },
				{ "black-widow", "Natasha Romanoff", "Viuda Negra", "Marvel 616" },
				{ "wolverine", "James Howlett / Logan", "Lobezno", "Mutante" },
				{ "scarlet-witch", "Wanda Maximoff", "Bruja Escarlata", "Mutante" } };
	}

	@Test(dataProvider = "personajes", description = "Cada personaje se recupera por su slug")
	public void recuperaCadaPersonaje(String slug, String nombre, String alias, String universo) {
		Personaje personaje = servicio.buscarPorSlug(slug);
		assertEquals(personaje.nombre(), nombre);
		assertEquals(personaje.alias(), alias);
		assertEquals(personaje.universo(), universo);
		assertFalse(personaje.arcos().isEmpty());
	}

	@DataProvider(name = "busquedas")
	public Object[][] busquedas() {
		return new Object[][] {
				{ "spider", null, 9 },
				{ "tony stark", null, 3 },
				{ "steve rogers", null, 1 },
				{ "thor odinson", null, 1 },
				{ "bruce banner", null, 1 },
				{ "marvel 616", "Marvel 616", 20 },
				{ "cosmico", "Cosmico", 6 },
				{ "mutante", "Mutante", 4 },
				{ "noexiste", null, 0 } };
	}

	@Test(dataProvider = "busquedas", description = "La búsqueda combina texto y universo")
	public void buscaPorTextoYUniverso(String texto, String universo, int esperados) {
		List<Personaje> resultados = servicio.buscar(universo, texto);
		assertEquals(resultados.size(), esperados);
	}

	@Test(description = "Las estadísticas resumen el catálogo")
	public void calculaEstadisticas() {
		var estadisticas = servicio.estadisticas();
		assertEquals(estadisticas.totalPersonajes(), 34);
		assertTrue(estadisticas.totalApariciones() > 0);
		assertTrue(estadisticas.popularidadMedia() >= 9.0);
	}

}

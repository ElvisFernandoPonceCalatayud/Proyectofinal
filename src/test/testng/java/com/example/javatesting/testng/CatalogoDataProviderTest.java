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
				{ "pulsar-n160-fi-2027", "Bajaj Pulsar N160 FI 2027", "N160 FI 2027", "N-SERIES" },
				{ "pulsar-ns400z", "Bajaj Pulsar NS400Z", "NS400Z", "NS-SERIES" },
				{ "pulsar-ns200", "Bajaj Pulsar NS200", "NS200", "NS-SERIES" },
				{ "pulsar-n125", "Bajaj Pulsar N125", "N125", "N-SERIES" },
				{ "pulsar-ls125", "Bajaj Pulsar LS125", "LS125", "URBANAS" },
				{ "pulsar-rs200", "Bajaj Pulsar RS200", "RS200", "SPORT" },
				{ "pulsar-f125", "Bajaj Pulsar F125", "F125", "FI / UG" },
				{ "pulsar-150-fi", "Bajaj Pulsar 150 FI", "150 FI", "FI / UG" } };
	}

	@Test(dataProvider = "personajes", description = "Cada modelo se recupera por su slug")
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
				{ "n160", null, 3 },
				{ "ns400z", null, 4 },
				{ "bajaj pulsar", null, 13 },
				{ "373", null, 1 },
				{ null, "N-SERIES", 3 },
				{ null, "NS-SERIES", 3 },
				{ null, "FI / UG", 3 },
				{ null, "SPORT", 2 },
				{ null, "URBANAS", 2 },
				{ "noexiste", null, 0 } };
	}

	@Test(dataProvider = "busquedas", description = "La búsqueda combina texto y categoría")
	public void buscaPorTextoYUniverso(String texto, String universo, int esperados) {
		List<Personaje> resultados = servicio.buscar(universo, texto);
		assertEquals(resultados.size(), esperados);
	}

	@Test(description = "Las estadísticas resumen el catálogo")
	public void calculaEstadisticas() {
		var estadisticas = servicio.estadisticas();
		assertEquals(estadisticas.totalPersonajes(), 13);
		assertTrue(estadisticas.totalApariciones() > 0);
		assertTrue(estadisticas.popularidadMedia() >= 9.0);
	}

}

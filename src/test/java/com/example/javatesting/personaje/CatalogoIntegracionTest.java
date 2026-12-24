package com.example.javatesting.personaje;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CatalogoIntegracionTest {

	@LocalServerPort
	private int puerto;

	@Autowired
	private WebApplicationContext context;

	private MockMvc mockMvc;

	@org.junit.jupiter.api.BeforeEach
	void setup() {
		mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
	}

	@Test
	void laPaginaPrincipalMuestraLosPersonajesDestacados() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("Personajes del Universo Marvel"));
		assertTrue(html.contains("id=\"personaje-spider-man\""));
		assertTrue(html.contains("id=\"personaje-iron-man\""));
		assertTrue(html.contains("id=\"personaje-captain-america\""));
		assertTrue(html.contains("Ver catálogo completo"));
		assertTrue(html.contains("Explorar personajes"));
		assertTrue(html.contains("popularidad media"));
	}

	@Test
	void elCatalogoListaTodosLosPersonajes() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertEquals(200, result.getResponse().getStatus());
		assertEquals(34, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Spider-Man"));
		assertTrue(html.contains("Iron Man"));
		assertTrue(html.contains("Capitán América"));
		assertTrue(html.contains("Thor"));
		assertTrue(html.contains("Hulk"));
		assertTrue(html.contains("Viuda Negra"));
		assertTrue(html.contains("personajes encontrados"));
		assertTrue(html.contains("id=\"busqueda-catalogo\""));
	}

	@Test
	void filtraLosPersonajesPorUniverso() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("universo", "Marvel 616"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertEquals(20, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Spider-Man"));
		assertTrue(html.contains("Iron Man"));
		assertTrue(html.contains("Capitán América"));
		assertTrue(html.contains("Thor"));
		assertTrue(html.contains("Hulk"));
		assertTrue(html.contains("Viuda Negra"));
		assertTrue(html.contains("Universo: Marvel 616"));
		assertTrue(html.contains("Limpiar filtros"));
	}

	@Test
	void buscaPersonajesPorTextoEnNombreAliasOPoder() throws Exception {
		MvcResult resultSpider = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("q", "spider"))
			.andReturn();
		String htmlSpider = resultSpider.getResponse().getContentAsString();
		// "spider" coincide con Spider-Man, Miles Morales, Venom, etc.
		assertTrue(contar(htmlSpider, "class=\"curso-card\"") >= 4);
		assertTrue(htmlSpider.contains("Spider-Man"));
		assertTrue(htmlSpider.contains("Búsqueda: “spider”"));

		MvcResult resultVengadores = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("q", "vengadores"))
			.andReturn();
		String htmlVengadores = resultVengadores.getResponse().getContentAsString();
		assertTrue(contar(htmlVengadores, "class=\"curso-card\"") >= 25);
		assertTrue(htmlVengadores.contains("Spider-Man"));
		assertTrue(htmlVengadores.contains("Iron Man"));
	}

	@Test
	void combinaLaBusquedaConElFiltroDeUniverso() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("universo", "Marvel 616")
			.param("q", "stark"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertEquals(3, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Iron Man"));
		assertTrue(html.contains("Universo: Marvel 616"));
		assertTrue(html.contains("Búsqueda: “stark”"));
	}

	@Test
	void muestraUnMensajeCuandoNoHayPersonajesParaElUniverso() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("universo", "Experto"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("No hay personajes para este universo."));
		assertTrue(html.contains("id=\"sin-resultados\""));
	}

	@Test
	void muestraUnMensajeCuandoLaBusquedaNoTieneResultados() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("q", "no-existe"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("No encontramos ese personaje"));
		assertTrue(html.contains("No hay resultados para"));
		assertTrue(html.contains("id=\"sin-resultados\""));
	}

	@Test
	void elDetalleMuestraArcosPoderesEquiposYAliados() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes/spider-man"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("Peter Parker / Spider-Man"));
		assertTrue(html.contains("Poderes principales"));
		assertTrue(html.contains("Habilidades destacadas"));
		assertTrue(html.contains("Equipos principales"));
		assertTrue(html.contains("Aliados y conexiones"));
		assertTrue(html.contains("Arcos argumentales principales"));
		assertTrue(html.contains("Stan Lee, Steve Ditko"));
		assertTrue(html.contains("Sentido arácnido"));
		assertTrue(html.contains("Acróbata experto"));
		assertTrue(html.contains("Vengadores"));
		assertTrue(html.contains("El origen"));
		assertTrue(html.contains("Kraven la caza"));
		assertTrue(html.contains("id=\"btn-compartir\""));
		assertTrue(html.contains("id=\"titulo-relacionados\""));
		assertTrue(html.contains("id=\"personaje-iron-man\""));
	}

	@Test
	void unPersonajeInexistenteDevuelve404() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes/personaje-fantasma"))
			.andReturn();

		assertEquals(404, result.getResponse().getStatus());
		assertTrue(result.getResponse().getContentAsString().contains("Personaje no encontrado"));
	}

	@Test
	void losUniversosMuestraLasContinuidadesPrincipales() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/ruta"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("Universos y sagas épicas"));
		assertTrue(html.contains("Marvel 616"));
		assertTrue(html.contains("Cósmico"));
		assertTrue(html.contains("Mutante"));
		assertTrue(html.contains("Tecnológico y Místico"));
		assertTrue(html.contains("What If..."));
		assertTrue(html.contains("Eventos crossover"));
	}

	@Test
	void laPaginaAcercaMuestraLaMisionElStackYLosPatrones() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/acerca"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("Acerca de Marvel Catalog"));
		assertTrue(html.contains("El dominio perfecto para aprender testing"));
		assertTrue(html.contains("Tres pilares"));
		assertTrue(html.contains("Stack técnico"));
		assertTrue(html.contains("Patrones de arquitectura"));
		assertTrue(html.contains("Aggregate Root"));
		assertTrue(html.contains("Page Object Model"));
	}

	@Test
	void laNavegacionIncluyeTodasLasSecciones() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("id=\"nav-personajes\""));
		assertTrue(html.contains("id=\"nav-ruta\""));
		assertTrue(html.contains("id=\"nav-proyecto\""));
		assertTrue(html.contains("id=\"nav-contacto\""));
		assertTrue(html.contains("id=\"nav-acerca\""));
	}

	@Test
	void lasPaginasIncluyenMetadatosYRecursosCompartidos() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes/spider-man"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("name=\"description\""));
		assertTrue(html.contains("property=\"og:title\""));
		assertTrue(html.contains("href=\"/favicon.svg\""));
		assertTrue(html.contains("src=\"/js/app.js\""));
	}

	private long contar(String texto, String buscado) {
		return (texto.length() - texto.replace(buscado, "").length()) / buscado.length();
	}

}
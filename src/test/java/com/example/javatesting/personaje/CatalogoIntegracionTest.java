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
	void laPaginaPrincipalMuestraLosModelosDestacados() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("Modelos Bajaj Pulsar"));
		assertTrue(html.contains("PULSAR CATALOG"));
		assertTrue(html.contains("id=\"personaje-pulsar-n160-fi-2027\""));
		assertTrue(html.contains("id=\"personaje-pulsar-n150\""));
		assertTrue(html.contains("id=\"personaje-pulsar-n125\""));
		assertTrue(html.contains("Ver catálogo completo"));
		assertTrue(html.contains("Explorar motos"));
		assertTrue(html.contains("popularidad media"));
	}

	@Test
	void elCatalogoListaTodosLosModelos() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertEquals(200, result.getResponse().getStatus());
		assertEquals(13, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Modelos Bajaj Pulsar"));
		assertTrue(html.contains("N160 FI 2027"));
		assertTrue(html.contains("NS200"));
		assertTrue(html.contains("NS400Z"));
		assertTrue(html.contains("N125"));
		assertTrue(html.contains("LS125"));
		assertTrue(html.contains("motos encontradas"));
		assertTrue(html.contains("id=\"busqueda-catalogo\""));
		assertTrue(html.contains("placeholder=\"Buscar modelo, cilindrada o categoría...\""));
		assertTrue(html.contains("id=\"ordenar-catalogo\""));
		assertTrue(html.contains("value=\"relevancia\""));
		assertTrue(html.contains("value=\"menor-precio\""));
		assertTrue(html.contains("value=\"mayor-precio\""));
		assertTrue(html.contains("value=\"mayor-cilindrada\""));
		assertTrue(html.contains("id=\"grid-catalogo\""));
		assertTrue(html.contains("data-precio=\"10545\""));
		assertTrue(html.contains("data-cilindrada=\"165\""));
		assertTrue(html.contains("curso-insignia-destacada"));
		assertTrue(html.contains(">NUEVO 2027</span>"));
	}

	@Test
	void filtraLosModelosPorCategoria() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("universo", "N-SERIES"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertEquals(3, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("N160 FI 2027"));
		assertTrue(html.contains("N150"));
		assertTrue(html.contains("N125"));
		assertTrue(html.contains("Categoría: N-SERIES"));
		assertTrue(html.contains("Limpiar filtros"));
	}

	@Test
	void buscaModelosPorTextoEnNombreAliasOCaracteristica() throws Exception {
		MvcResult resultN160 = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("q", "n160"))
			.andReturn();
		String htmlN160 = resultN160.getResponse().getContentAsString();
		assertTrue(contar(htmlN160, "class=\"curso-card\"") >= 3);
		assertTrue(htmlN160.contains("N160 FI 2027"));
		assertTrue(htmlN160.contains("Búsqueda: “n160”"));

		MvcResult resultPulsar = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("q", "bajaj pulsar"))
			.andReturn();
		String htmlPulsar = resultPulsar.getResponse().getContentAsString();
		assertEquals(13, contar(htmlPulsar, "class=\"curso-card\""));
		assertTrue(htmlPulsar.contains("N160 FI 2027"));
		assertTrue(htmlPulsar.contains("NS400Z"));
	}

	@Test
	void combinaLaBusquedaConElFiltroDeCategoria() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("universo", "NS-SERIES")
			.param("q", "400"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		// NS400Z coincide directamente y NS200 la menciona como modelo relacionado
		assertEquals(2, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("NS400Z"));
		assertTrue(html.contains("Categoría: NS-SERIES"));
		assertTrue(html.contains("Búsqueda: “400”"));
	}

	@Test
	void muestraUnMensajeCuandoNoHayModelosParaLaCategoria() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("universo", "Desconocido"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("No hay motos para esta categoría."));
		assertTrue(html.contains("id=\"sin-resultados\""));
	}

	@Test
	void muestraUnMensajeCuandoLaBusquedaNoTieneResultados() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes")
			.param("q", "no-existe"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("No encontramos ese modelo"));
		assertTrue(html.contains("No hay resultados para"));
		assertTrue(html.contains("id=\"sin-resultados\""));
	}

	@Test
	void elDetalleMuestraSeccionesCaracteristicasCategoriasYRelacionados() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes/pulsar-n160-fi-2027"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("Bajaj Pulsar N160 FI 2027 / N160 FI 2027"));
		assertTrue(html.contains("Características principales"));
		assertTrue(html.contains("Habilidades destacadas"));
		assertTrue(html.contains("Categorías principales"));
		assertTrue(html.contains("Modelos relacionados"));
		assertTrue(html.contains("Secciones de la ficha"));
		assertTrue(html.contains("Bajaj Auto"));
		assertTrue(html.contains("Foco LED"));
		assertTrue(html.contains("Agilidad en tráfico"));
		assertTrue(html.contains("N-SERIES"));
		assertTrue(html.contains("Diseño y aerodinámica"));
		assertTrue(html.contains("Motor y rendimiento"));
		assertTrue(html.contains("Precio y disponibilidad"));
		assertTrue(html.contains("S/ 10,545"));
		assertTrue(html.contains("Ficha técnica"));
		assertTrue(html.contains("Año / edición"));
		assertTrue(html.contains("Tipo de motor"));
		assertTrue(html.contains("Iluminación y frenos"));
		assertTrue(html.contains("/images/n160-fi.png"));
		assertTrue(html.contains("this.src='/images/moto-default.svg'"));
		assertTrue(html.contains("id=\"btn-compartir\""));
		assertTrue(html.contains("id=\"btn-cotizar-whatsapp\""));
		assertTrue(html.contains("Cotizar por WhatsApp"));
		assertTrue(html.contains("https://wa.me/51999999999?text="));
		assertTrue(html.contains("Bajaj+Pulsar+N160+FI+2027"));
		assertTrue(html.contains("10%2C545"));
		assertTrue(html.contains("id=\"titulo-relacionados\""));
		assertTrue(html.contains("id=\"personaje-pulsar-150-fi\""));
		assertTrue(html.contains("id=\"personaje-pulsar-n125\""));
	}

	@Test
	void unModeloInexistenteDevuelve404() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes/modelo-fantasma"))
			.andReturn();

		assertEquals(404, result.getResponse().getStatus());
		assertTrue(result.getResponse().getContentAsString().contains("Moto no encontrada"));
	}

	@Test
	void lasCategoriasMuestranLasLineasPulsar() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/ruta"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("Categorías y líneas Pulsar"));
		assertTrue(html.contains("N-SERIES"));
		assertTrue(html.contains("NS-SERIES"));
		assertTrue(html.contains("FI / UG"));
		assertTrue(html.contains("SPORT"));
		assertTrue(html.contains("URBANAS"));
		assertTrue(html.contains("N160 FI 2027"));
	}

	@Test
	void laPaginaAcercaMuestraLosDatosDeHenviDelSur() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/acerca"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("Acerca de Henvi del Sur E.I.R.L."));
		assertTrue(html.contains("Venta de motocicletas en Juliaca"));
		assertTrue(html.contains("Jr. Enrique Meiggs 105, Juliaca"));
		assertTrue(html.contains("Tres pilares de Henvi del Sur"));
		assertTrue(html.contains("Visítanos en Juliaca"));
		assertTrue(html.contains("Modelos Bajaj Pulsar en catálogo"));
		assertFalse(html.toLowerCase().contains("repuesto"));
		assertFalse(html.toLowerCase().contains("servicio técnico"));
	}

	@Test
	void laPaginaContactoMuestraLaTiendaYElFormulario() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/contacto"))
			.andReturn();
		String html = result.getResponse().getContentAsString();

		assertTrue(html.contains("Henvi del Sur E.I.R.L."));
		assertTrue(html.contains("Jr. Enrique Meiggs 105, Juliaca"));
		assertTrue(html.contains("Venta de motocicletas"));
		assertTrue(html.contains("id=\"form-contacto\""));
		assertFalse(html.toLowerCase().contains("repuesto"));
		assertFalse(html.toLowerCase().contains("servicio técnico"));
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
		assertTrue(html.contains(">Motos</a>"));
		assertTrue(html.contains(">Categorías</a>"));
	}

	@Test
	void lasPaginasIncluyenMetadatosYRecursosCompartidos() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/personajes/pulsar-n160-fi-2027"))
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

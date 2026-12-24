package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.javatesting.e2e.pages.CatalogoPage;
import com.example.javatesting.e2e.pages.ContactoPage;
import com.example.javatesting.e2e.pages.InicioPage;
import com.example.javatesting.e2e.pages.PersonajeDetallePage;
import com.example.javatesting.e2e.pages.TareasPage;

/**
 * Prueba de aceptación del proyecto final: un motero busca un modelo, lo
 * consulta, envía una sugerencia y usa el gestor de tareas.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProyectoFinalE2EIT extends E2EBase {

	@Test
	void recorridoCompletoDeUnFan() {
		try {
			InicioPage inicio = new InicioPage(driver, baseUrl()).abrir();
			assertTrue(inicio.tituloDocumento().contains("Pulsar Catalog"));

			CatalogoPage catalogo = inicio.buscar("n160");
			assertEquals("Modelos Bajaj Pulsar", catalogo.titulo());
			assertEquals(3, catalogo.cantidadCursos());
			assertTrue(catalogo.contieneCurso("N160 FI 2027"));

			PersonajeDetallePage detalle = catalogo.abrirPersonaje("pulsar-n160-fi-2027");
			assertEquals("Bajaj Pulsar N160 FI 2027 / N160 FI 2027", detalle.titulo());
			detalle.abrirArco(0);
			assertTrue(detalle.arcoAbierto(0));
			assertTrue(detalle.contenidoArco(0).contains("Foco LED delantero"));

			ContactoPage contacto = new ContactoPage(driver, baseUrl()).abrir();
			contacto.completar("Fan Final", "final@example.com",
					"Quiero sugerir la NS400Z para el catálogo.").enviar();
			assertTrue(contacto.mensajeExito().contains("Mensaje enviado correctamente."));

			TareasPage tareas = new TareasPage(driver, baseUrl()).abrir();
			String titulo = "Proyecto final " + System.currentTimeMillis();
			tareas.crear(titulo);
			assertTrue(tareas.existe(titulo));

			tareas.completar(titulo);
			assertTrue(tareas.estado(titulo).equalsIgnoreCase("Completada"));

			tareas.eliminar(titulo);
			assertTrue(tareas.listaVacia());
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("proyecto-final");
			throw ex;
		}
	}

}

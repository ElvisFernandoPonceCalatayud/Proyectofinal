package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.javatesting.e2e.pages.TareasPage;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TareasE2EIT extends E2EBase {

	@Test
	void flujoCompletoCrearCompletarYEliminar() {
		try {
			TareasPage tareas = new TareasPage(driver, baseUrl()).abrir();
			assertTrue(tareas.tituloDocumento().contains("Marvel Catalog"));

			String titulo = "Tarea E2E " + System.currentTimeMillis();
			tareas.crear(titulo);

			assertTrue(tareas.existe(titulo));
			assertTrue(tareas.estado(titulo).equalsIgnoreCase("Pendiente"));

			tareas.completar(titulo);
			assertTrue(tareas.estado(titulo).equalsIgnoreCase("Completada"));

			tareas.eliminar(titulo);
			assertTrue(tareas.listaVacia());
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("tareas");
			throw ex;
		}
	}

	@Test
	void muestraUnErrorAlCrearUnaTareaSinTitulo() {
		try {
			TareasPage tareas = new TareasPage(driver, baseUrl()).abrir().crearSinTitulo();

			assertTrue(tareas.mensajeError().contains("El título es obligatorio"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("tareas-error");
			throw ex;
		}
	}

}

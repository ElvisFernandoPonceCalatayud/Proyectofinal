package com.example.javatesting.bd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

/**
 * Pruebas automatizadas contra una base de datos H2 en memoria: esquema,
 * inserciones, actualizaciones, borrados, restricciones y consultas.
 */
class BaseDatosTest {

	private static final String URL = "jdbc:h2:mem:codelab_bd;DB_CLOSE_DELAY=-1";

	private JdbcTemplate jdbc;

	@BeforeEach
	void prepararBaseDeDatos() {
		DriverManagerDataSource dataSource = new DriverManagerDataSource(URL, "sa", "");
		jdbc = new JdbcTemplate(dataSource);
		jdbc.execute("DROP TABLE IF EXISTS tareas");
		jdbc.execute("""
				CREATE TABLE tareas (
					id BIGINT AUTO_INCREMENT PRIMARY KEY,
					titulo VARCHAR(100) NOT NULL,
					completada BOOLEAN NOT NULL DEFAULT FALSE
				)
				""");
	}

	@Test
	void insertaYConsultaUnaTarea() {
		jdbc.update("INSERT INTO tareas (titulo, completada) VALUES (?, ?)", "Estudiar SQL", false);

		String titulo = jdbc.queryForObject("SELECT titulo FROM tareas WHERE id = 1", String.class);
		Boolean completada = jdbc.queryForObject("SELECT completada FROM tareas WHERE id = 1", Boolean.class);

		assertEquals("Estudiar SQL", titulo);
		assertFalse(completada);
	}

	@Test
	void actualizaElEstadoDeUnaTarea() {
		jdbc.update("INSERT INTO tareas (titulo, completada) VALUES (?, ?)", "Escribir pruebas", false);

		int filas = jdbc.update("UPDATE tareas SET completada = TRUE WHERE titulo = ?", "Escribir pruebas");

		assertEquals(1, filas);
		assertTrue(jdbc.queryForObject("SELECT completada FROM tareas WHERE titulo = ?", Boolean.class,
				"Escribir pruebas"));
	}

	@Test
	void eliminaUnaTarea() {
		jdbc.update("INSERT INTO tareas (titulo, completada) VALUES (?, ?)", "Tarea temporal", false);

		jdbc.update("DELETE FROM tareas WHERE titulo = ?", "Tarea temporal");

		assertEquals(0, jdbc.queryForObject("SELECT COUNT(*) FROM tareas", Integer.class));
	}

	@Test
	void rechazaUnTituloNulo() {
		assertThrows(DataIntegrityViolationException.class,
				() -> jdbc.update("INSERT INTO tareas (titulo, completada) VALUES (?, ?)", null, false));
	}

	@Test
	void cuentaLasTareasCompletadas() {
		jdbc.update("INSERT INTO tareas (titulo, completada) VALUES (?, ?)", "Una", true);
		jdbc.update("INSERT INTO tareas (titulo, completada) VALUES (?, ?)", "Dos", false);
		jdbc.update("INSERT INTO tareas (titulo, completada) VALUES (?, ?)", "Tres", true);

		int completadas = jdbc.queryForObject("SELECT COUNT(*) FROM tareas WHERE completada = TRUE", Integer.class);

		assertEquals(2, completadas);
	}

	@Test
	void consultaTareasConFiltroYOrden() {
		jdbc.update("INSERT INTO tareas (titulo, completada) VALUES (?, ?)", "Zeta", false);
		jdbc.update("INSERT INTO tareas (titulo, completada) VALUES (?, ?)", "Alfa", false);
		jdbc.update("INSERT INTO tareas (titulo, completada) VALUES (?, ?)", "Beta", true);

		List<String> pendientes = jdbc.queryForList(
				"SELECT titulo FROM tareas WHERE completada = FALSE ORDER BY titulo", String.class);

		assertEquals(List.of("Alfa", "Zeta"), pendientes);
	}

}

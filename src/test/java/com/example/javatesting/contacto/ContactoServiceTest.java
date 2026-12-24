package com.example.javatesting.contacto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class ContactoServiceTest {

	private final ContactoService service = new ContactoService();

	@Test
	void aceptaDatosValidos() {
		assertTrue(service.validar("Ana Pérez", "ana@example.com", "Quiero aprender Java.").isEmpty());
	}

	@Test
	void exigeElNombre() {
		List<String> errores = service.validar("", "ana@example.com", "Quiero aprender Java.");

		assertTrue(errores.contains("El nombre es obligatorio."));
	}

	@Test
	void exigeUnNombreMinimo() {
		List<String> errores = service.validar("A", "ana@example.com", "Quiero aprender Java.");

		assertTrue(errores.contains("El nombre debe tener al menos 2 caracteres."));
	}

	@Test
	void exigeUnCorreoValido() {
		assertTrue(service.validar("Ana", "", "Quiero aprender Java.")
			.contains("El correo es obligatorio."));
		assertTrue(service.validar("Ana", "correo-malo", "Quiero aprender Java.")
			.contains("El correo no es válido."));
	}

	@Test
	void exigeUnMensajeMinimo() {
		List<String> errores = service.validar("Ana", "ana@example.com", "Corto");

		assertTrue(errores.contains("El mensaje debe tener al menos 10 caracteres."));
	}

	@Test
	void rechazaUnMensajeDemasiadoLargo() {
		List<String> errores = service.validar("Ana", "ana@example.com",
				"a".repeat(ContactoService.MENSAJE_MAX + 1));

		assertTrue(errores.contains("El mensaje no puede superar los 1000 caracteres."));
	}

	@Test
	void registraUnMensajeNormalizandoLosDatos() {
		MensajeContacto mensaje = service.registrar("  Ana  ", " ANA@EXAMPLE.COM ",
				"  Quiero aprender Java.  ");

		assertEquals(1, service.listar().size());
		assertEquals("Ana", mensaje.nombre());
		assertEquals("ana@example.com", mensaje.email());
		assertEquals("Quiero aprender Java.", mensaje.mensaje());
		assertNotNull(mensaje.fecha());
	}

	@Test
	void noRegistraMensajesInvalidos() {
		assertThrows(IllegalArgumentException.class,
				() -> service.registrar("A", "correo-malo", "Corto"));

		assertTrue(service.listar().isEmpty());
	}

	@Test
	void asignaIdentificadoresIncrementales() {
		MensajeContacto primero = service.registrar("Ana", "ana@example.com", "Primer mensaje válido.");
		MensajeContacto segundo = service.registrar("Luis", "luis@example.com", "Segundo mensaje válido.");

		assertEquals(1L, primero.id());
		assertEquals(2L, segundo.id());
	}

	@Test
	void limpiarEliminaTodosLosMensajes() {
		service.registrar("Ana", "ana@example.com", "Quiero aprender Java.");

		service.limpiar();

		assertTrue(service.listar().isEmpty());
	}

}

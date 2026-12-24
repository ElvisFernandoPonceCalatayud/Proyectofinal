package com.example.javatesting.tarea;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TareaServiceTest {

	@Mock
	private TareaRepository repository;

	@InjectMocks
	private TareaService service;

	@Test
	void creaUnaTareaNormalizandoElTitulo() {
		when(repository.save(any(Tarea.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Tarea tarea = service.crear("  Aprender JUnit  ");

		assertEquals("Aprender JUnit", tarea.getTitulo());
		assertFalse(tarea.isCompletada());
		verify(repository).save(any(Tarea.class));
	}

	@Test
	void rechazaUnTituloVacio() {
		IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
				() -> service.crear("   "));

		assertEquals("El título es obligatorio", error.getMessage());
		verifyNoInteractions(repository);
	}

	@Test
	void rechazaUnTituloDemasiadoLargo() {
		String titulo = "a".repeat(TareaService.TITULO_MAX + 1);

		assertThrows(IllegalArgumentException.class, () -> service.crear(titulo));
		verifyNoInteractions(repository);
	}

	@Test
	void alternaElEstadoDeUnaTarea() {
		Tarea tarea = new Tarea("Repasar Mockito");
		when(repository.findById(7L)).thenReturn(Optional.of(tarea));
		when(repository.save(tarea)).thenReturn(tarea);

		Tarea actualizada = service.alternarCompletada(7L);

		assertTrue(actualizada.isCompletada());
		verify(repository).save(tarea);
	}

	@Test
	void eliminaUnaTareaExistente() {
		Tarea tarea = new Tarea("Borrar esta tarea");
		when(repository.findById(3L)).thenReturn(Optional.of(tarea));

		service.eliminar(3L);

		verify(repository).deleteById(3L);
	}

	@Test
	void fallaAlBuscarUnaTareaInexistente() {
		when(repository.findById(99L)).thenReturn(Optional.empty());

		assertThrows(TareaNoEncontradaException.class, () -> service.buscar(99L));
	}

}

package com.example.javatesting.tarea;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TareaService {

	public static final int TITULO_MAX = 100;

	private final TareaRepository repository;

	public TareaService(TareaRepository repository) {
		this.repository = repository;
	}

	public Tarea crear(String titulo) {
		String limpio = (titulo == null) ? "" : titulo.trim();
		if (limpio.isEmpty()) {
			throw new IllegalArgumentException("El título es obligatorio");
		}
		if (limpio.length() > TITULO_MAX) {
			throw new IllegalArgumentException("El título no puede superar los " + TITULO_MAX + " caracteres");
		}
		return repository.save(new Tarea(limpio));
	}

	public List<Tarea> listar() {
		return repository.findAll();
	}

	public Tarea buscar(Long id) {
		return repository.findById(id)
			.orElseThrow(() -> new TareaNoEncontradaException(id));
	}

	public Tarea alternarCompletada(Long id) {
		Tarea tarea = buscar(id);
		tarea.setCompletada(!tarea.isCompletada());
		return repository.save(tarea);
	}

	public void eliminar(Long id) {
		buscar(id);
		repository.deleteById(id);
	}

}

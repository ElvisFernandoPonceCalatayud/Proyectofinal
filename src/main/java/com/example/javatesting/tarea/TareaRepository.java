package com.example.javatesting.tarea;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class TareaRepository {

	private final AtomicLong secuencia = new AtomicLong();
	private final Map<Long, Tarea> tareas = new ConcurrentHashMap<>();

	public Tarea save(Tarea tarea) {
		if (tarea.getId() == null) {
			tarea.setId(secuencia.incrementAndGet());
		}
		tareas.put(tarea.getId(), tarea);
		return tarea;
	}

	public List<Tarea> findAll() {
		return tareas.values().stream()
			.sorted(Comparator.comparing(Tarea::getId))
			.toList();
	}

	public Optional<Tarea> findById(Long id) {
		return Optional.ofNullable(tareas.get(id));
	}

	public void deleteById(Long id) {
		tareas.remove(id);
	}

	public void deleteAll() {
		tareas.clear();
	}

}

package com.example.javatesting.tarea;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TareaController {

	private final TareaService service;

	public TareaController(TareaService service) {
		this.service = service;
	}

	@PostMapping("/tareas")
	public String crear(@RequestParam(name = "titulo", required = false) String titulo,
			RedirectAttributes redirect) {
		try {
			service.crear(titulo);
			redirect.addFlashAttribute("mensaje", "Tarea creada correctamente.");
		}
		catch (IllegalArgumentException ex) {
			redirect.addFlashAttribute("error", ex.getMessage());
		}
		return "redirect:/";
	}

	@PostMapping("/tareas/{id}/completar")
	public String completar(@PathVariable Long id, RedirectAttributes redirect) {
		try {
			Tarea tarea = service.alternarCompletada(id);
			redirect.addFlashAttribute("mensaje",
					tarea.isCompletada() ? "Tarea completada." : "Tarea reabierta.");
		}
		catch (TareaNoEncontradaException ex) {
			redirect.addFlashAttribute("error", ex.getMessage());
		}
		return "redirect:/";
	}

	@PostMapping("/tareas/{id}/eliminar")
	public String eliminar(@PathVariable Long id, RedirectAttributes redirect) {
		try {
			service.eliminar(id);
			redirect.addFlashAttribute("mensaje", "Tarea eliminada.");
		}
		catch (TareaNoEncontradaException ex) {
			redirect.addFlashAttribute("error", ex.getMessage());
		}
		return "redirect:/";
	}

}

package com.example.javatesting;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.javatesting.personaje.PersonajeService;
import com.example.javatesting.tarea.TareaService;

@Controller
public class PaginaController {

	private final TareaService tareaService;

	private final PersonajeService personajeService;

	public PaginaController(TareaService tareaService, PersonajeService personajeService) {
		this.tareaService = tareaService;
		this.personajeService = personajeService;
	}

	@GetMapping("/")
	public String inicio(Model model) {
		model.addAttribute("tareas", tareaService.listar());
		model.addAttribute("personajes", personajeService.destacados());
		model.addAttribute("estadisticas", personajeService.estadisticas());
		return "index";
	}

	@GetMapping("/ruta")
	public String ruta(Model model) {
		model.addAttribute("estadisticas", personajeService.estadisticas());
		model.addAttribute("servicio", personajeService);
		return "ruta";
	}

	@GetMapping("/acerca")
	public String acerca(Model model) {
		model.addAttribute("estadisticas", personajeService.estadisticas());
		return "acerca";
	}

}

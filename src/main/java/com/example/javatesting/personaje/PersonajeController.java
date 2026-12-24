package com.example.javatesting.personaje;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/personajes")
public class PersonajeController {

	private final PersonajeService service;

	public PersonajeController(PersonajeService service) {
		this.service = service;
	}

	@GetMapping
	public String catalogo(@RequestParam(name = "universo", required = false) String universo,
			@RequestParam(name = "q", required = false) String q, Model model) {
		String universoActivo = (universo == null) ? "" : universo.trim();
		String busqueda = (q == null || q.isBlank()) ? null : q.trim();
		model.addAttribute("personajes", service.buscar(universoActivo, busqueda));
		model.addAttribute("universos", service.universos());
		model.addAttribute("universoActivo", universoActivo);
		model.addAttribute("busqueda", busqueda);
		model.addAttribute("hayFiltros", busqueda != null || !universoActivo.isEmpty());
		model.addAttribute("estadisticas", service.estadisticas());
		return "personajes";
	}

	@GetMapping("/{slug}")
	public String detalle(@PathVariable String slug, Model model) {
		Personaje personaje = service.buscarPorSlug(slug);
		model.addAttribute("personaje", personaje);
		model.addAttribute("relacionados", service.obtenerRelacionados(slug, 2));
		return "personaje-detalle";
	}

}

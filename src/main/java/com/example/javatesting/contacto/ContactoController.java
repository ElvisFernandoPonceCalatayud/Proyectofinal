package com.example.javatesting.contacto;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ContactoController {

	private final ContactoService service;

	public ContactoController(ContactoService service) {
		this.service = service;
	}

	@GetMapping("/contacto")
	public String formulario(Model model) {
		model.addAttribute("errores", List.of());
		return "contacto";
	}

	@PostMapping("/contacto")
	public String enviar(@RequestParam(name = "nombre", required = false) String nombre,
			@RequestParam(name = "email", required = false) String email,
			@RequestParam(name = "mensaje", required = false) String mensaje, Model model,
			RedirectAttributes redirect) {
		List<String> errores = service.validar(nombre, email, mensaje);
		if (!errores.isEmpty()) {
			model.addAttribute("errores", errores);
			model.addAttribute("nombre", nombre);
			model.addAttribute("email", email);
			model.addAttribute("mensaje", mensaje);
			return "contacto";
		}
		service.registrar(nombre, email, mensaje);
		redirect.addFlashAttribute("exito", "Mensaje enviado correctamente.");
		return "redirect:/contacto";
	}

}

package com.example.javatesting.contacto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

@Service
public class ContactoService {

	public static final int NOMBRE_MIN = 2;
	public static final int NOMBRE_MAX = 80;
	public static final int EMAIL_MAX = 120;
	public static final int MENSAJE_MIN = 10;
	public static final int MENSAJE_MAX = 1000;

	private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

	private final List<MensajeContacto> mensajes = new CopyOnWriteArrayList<>();

	private final AtomicLong secuencia = new AtomicLong();

	public List<String> validar(String nombre, String email, String mensaje) {
		List<String> errores = new ArrayList<>();
		validarNombre(nombre, errores);
		validarEmail(email, errores);
		validarMensaje(mensaje, errores);
		return List.copyOf(errores);
	}

	public MensajeContacto registrar(String nombre, String email, String mensaje) {
		List<String> errores = validar(nombre, email, mensaje);
		if (!errores.isEmpty()) {
			throw new IllegalArgumentException(String.join(" ", errores));
		}
		MensajeContacto registro = new MensajeContacto(secuencia.incrementAndGet(), nombre.trim(),
				email.trim().toLowerCase(Locale.ROOT), mensaje.trim(), LocalDateTime.now());
		mensajes.add(registro);
		return registro;
	}

	public List<MensajeContacto> listar() {
		return List.copyOf(mensajes);
	}

	public void limpiar() {
		mensajes.clear();
	}

	private void validarNombre(String nombre, List<String> errores) {
		String limpio = (nombre == null) ? "" : nombre.trim();
		if (limpio.isEmpty()) {
			errores.add("El nombre es obligatorio.");
		}
		else if (limpio.length() < NOMBRE_MIN) {
			errores.add("El nombre debe tener al menos " + NOMBRE_MIN + " caracteres.");
		}
		else if (limpio.length() > NOMBRE_MAX) {
			errores.add("El nombre no puede superar los " + NOMBRE_MAX + " caracteres.");
		}
	}

	private void validarEmail(String email, List<String> errores) {
		String limpio = (email == null) ? "" : email.trim();
		if (limpio.isEmpty()) {
			errores.add("El correo es obligatorio.");
		}
		else if (limpio.length() > EMAIL_MAX || !EMAIL.matcher(limpio).matches()) {
			errores.add("El correo no es válido.");
		}
	}

	private void validarMensaje(String mensaje, List<String> errores) {
		String limpio = (mensaje == null) ? "" : mensaje.trim();
		if (limpio.isEmpty()) {
			errores.add("El mensaje es obligatorio.");
		}
		else if (limpio.length() < MENSAJE_MIN) {
			errores.add("El mensaje debe tener al menos " + MENSAJE_MIN + " caracteres.");
		}
		else if (limpio.length() > MENSAJE_MAX) {
			errores.add("El mensaje no puede superar los " + MENSAJE_MAX + " caracteres.");
		}
	}

}

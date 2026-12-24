package com.example.javatesting.configuracion;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Único punto de configuración del número de WhatsApp usado para cotizar modelos.
 * El número se edita en la propiedad {@code whatsapp.numero} de application.properties.
 */
@Component
public class WhatsappConfiguracion {

	private final String numero;

	public WhatsappConfiguracion(@Value("${whatsapp.numero}") String numero) {
		this.numero = numero == null ? "" : numero.replaceAll("[^0-9]", "");
	}

	public String numero() {
		return numero;
	}

	/**
	 * Construye el enlace wa.me con un mensaje prellenado que incluye modelo y precio referencial.
	 */
	public String enlaceCotizacion(String nombreModelo, String precioReferencial) {
		String mensaje = "Hola, quiero cotizar la " + nombreModelo
				+ " (precio referencial: " + precioReferencial + "). ¿Me comparten disponibilidad y precio final?";
		return "https://wa.me/" + numero + "?text=" + URLEncoder.encode(mensaje, StandardCharsets.UTF_8);
	}

}

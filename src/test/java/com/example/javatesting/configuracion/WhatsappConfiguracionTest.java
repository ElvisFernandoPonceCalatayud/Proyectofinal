package com.example.javatesting.configuracion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

class WhatsappConfiguracionTest {

	private final WhatsappConfiguracion config = new WhatsappConfiguracion("51 999 999 999");

	@Test
	void construyeElEnlaceConElNumeroConfiguradoYElMensajePrellenado() {
		String enlace = config.enlaceCotizacion("Bajaj Pulsar N160 FI 2027", "S/ 10,545");

		assertEquals("51999999999", config.numero());
		assertTrue(enlace.startsWith("https://wa.me/51999999999?text="));

		String mensaje = URLDecoder.decode(enlace.substring(enlace.indexOf("?text=") + 6), StandardCharsets.UTF_8);
		assertTrue(mensaje.contains("Bajaj Pulsar N160 FI 2027"));
		assertTrue(mensaje.contains("S/ 10,545"));
		assertTrue(mensaje.toLowerCase().contains("cotizar"));
	}

}

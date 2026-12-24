package com.example.javatesting.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Página de error 404 con su código y el enlace de regreso.
 */
public class Pagina404Page extends PaginaBase {

	public Pagina404Page(WebDriver driver, String baseUrl) {
		super(driver, baseUrl);
	}

	public Pagina404Page abrir(String rutaInexistente) {
		driver.get(baseUrl + rutaInexistente);
		return this;
	}

	public String codigo() {
		return texto(By.className("error-codigo"));
	}

	public boolean ofreceVolverAlInicio() {
		return fuente().contains("Volver al inicio");
	}

}

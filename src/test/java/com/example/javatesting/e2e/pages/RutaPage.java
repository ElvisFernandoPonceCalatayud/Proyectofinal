package com.example.javatesting.e2e.pages;

import org.openqa.selenium.WebDriver;

/**
 * Página de categorías y líneas del catálogo.
 */
public class RutaPage extends PaginaBase {

	public RutaPage(WebDriver driver, String baseUrl) {
		super(driver, baseUrl);
	}

	public RutaPage abrir() {
		driver.get(baseUrl + "/ruta");
		return this;
	}

}

package com.example.javatesting.e2e.pages;

import org.openqa.selenium.WebDriver;

/**
 * Página institucional de la academia.
 */
public class AcercaPage extends PaginaBase {

	public AcercaPage(WebDriver driver, String baseUrl) {
		super(driver, baseUrl);
	}

	public AcercaPage abrir() {
		driver.get(baseUrl + "/acerca");
		return this;
	}

}

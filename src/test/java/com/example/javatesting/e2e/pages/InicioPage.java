package com.example.javatesting.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Página de inicio: punto de entrada, navegación principal y búsqueda global.
 */
public class InicioPage extends PaginaBase {

	public InicioPage(WebDriver driver, String baseUrl) {
		super(driver, baseUrl);
	}

	public InicioPage abrir() {
		driver.get(baseUrl + "/");
		return this;
	}

	public CatalogoPage irACursos() {
		click(By.id("nav-personajes"));
		espera.until(ExpectedConditions.urlContains("/personajes"));
		return new CatalogoPage(driver, baseUrl);
	}

	public RutaPage irARuta() {
		click(By.id("nav-ruta"));
		espera.until(ExpectedConditions.urlContains("/ruta"));
		return new RutaPage(driver, baseUrl);
	}

	public AcercaPage irAAcerca() {
		click(By.id("nav-acerca"));
		espera.until(ExpectedConditions.urlContains("/acerca"));
		return new AcercaPage(driver, baseUrl);
	}

	public CatalogoPage buscar(String texto) {
		escribir(By.id("buscador-global"), texto);
		click(By.cssSelector(".buscador-btn"));
		espera.until(ExpectedConditions.urlContains("/personajes"));
		return new CatalogoPage(driver, baseUrl);
	}

}

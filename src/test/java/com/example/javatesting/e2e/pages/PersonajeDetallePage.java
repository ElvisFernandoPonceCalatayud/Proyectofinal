package com.example.javatesting.e2e.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Detalle de un modelo: secciones de la ficha, características y acciones de compartir.
 */
public class PersonajeDetallePage extends PaginaBase {

	private static final By ARCOS = By.cssSelector(".modulo");

	public PersonajeDetallePage(WebDriver driver, String baseUrl) {
		super(driver, baseUrl);
	}

	public PersonajeDetallePage abrir(String slug) {
		driver.get(baseUrl + "/personajes/" + slug);
		return this;
	}

	public int cantidadArcos() {
		return arcos().size();
	}

	public PersonajeDetallePage abrirArco(int indice) {
		WebElement arco = arcos().get(indice);
		if (arco.getAttribute("open") == null) {
			click(arco.findElement(By.tagName("summary")));
			espera.until(d -> arco.getAttribute("open") != null);
		}
		return this;
	}

	public boolean arcoAbierto(int indice) {
		return arcos().get(indice).getAttribute("open") != null;
	}

	public String contenidoArco(int indice) {
		WebElement arco = arcos().get(indice);
		// Usar JavaScript para obtener todo el contenido de texto del arco
		return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].textContent;", arco);
	}

	public void compartir() {
		click(By.id("btn-compartir"));
	}

	public String enlaceWhatsapp() {
		return espera.until(ExpectedConditions.presenceOfElementLocated(By.id("btn-cotizar-whatsapp")))
			.getAttribute("href");
	}

	private List<WebElement> arcos() {
		return espera.until(ExpectedConditions.presenceOfAllElementsLocatedBy(ARCOS));
	}

}

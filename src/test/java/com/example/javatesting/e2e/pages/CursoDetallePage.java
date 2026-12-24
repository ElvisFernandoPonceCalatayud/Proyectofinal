package com.example.javatesting.e2e.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Detalle de un curso: temario desplegable, requisitos y acciones de
 * inscripción.
 */
public class CursoDetallePage extends PaginaBase {

	private static final By MODULOS = By.cssSelector(".modulo");

	public CursoDetallePage(WebDriver driver, String baseUrl) {
		super(driver, baseUrl);
	}

	public CursoDetallePage abrir(String slug) {
		driver.get(baseUrl + "/cursos/" + slug);
		return this;
	}

	public int cantidadModulos() {
		return modulos().size();
	}

	public CursoDetallePage abrirModulo(int indice) {
		WebElement modulo = modulos().get(indice);
		click(modulo.findElement(By.tagName("summary")));
		espera.until(d -> modulo.getAttribute("open") != null);
		return this;
	}

	public boolean moduloAbierto(int indice) {
		return modulos().get(indice).getAttribute("open") != null;
	}

	public String contenidoModulo(int indice) {
		WebElement modulo = modulos().get(indice);
		// Usar JavaScript para obtener todo el contenido de texto del módulo
		return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].textContent;", modulo);
	}

	public void compartir() {
		click(By.id("btn-compartir"));
	}

	private List<WebElement> modulos() {
		return espera.until(ExpectedConditions.presenceOfAllElementsLocatedBy(MODULOS));
	}

}

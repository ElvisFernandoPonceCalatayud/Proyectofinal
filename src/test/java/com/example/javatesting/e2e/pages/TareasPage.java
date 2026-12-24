package com.example.javatesting.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Gestor de tareas de la página de inicio: creación, cambio de estado y
 * eliminación.
 */
public class TareasPage extends PaginaBase {

	public TareasPage(WebDriver driver, String baseUrl) {
		super(driver, baseUrl);
	}

	public TareasPage abrir() {
		driver.get(baseUrl + "/");
		return this;
	}

	public TareasPage crear(String titulo) {
		escribir(By.id("titulo"), titulo);
		click(By.id("btn-crear"));
		return this;
	}

	public TareasPage crearSinTitulo() {
		click(By.id("btn-crear"));
		return this;
	}

	public boolean existe(String titulo) {
		return espera.until(ExpectedConditions.visibilityOfElementLocated(fila(titulo))) != null;
	}

	public String estado(String titulo) {
		return driver.findElement(fila(titulo)).findElement(By.className("estado")).getText();
	}

	public TareasPage completar(String titulo) {
		WebElement btn = driver.findElement(fila(titulo)).findElement(By.className("btn-completar"));
		click(btn);
		espera.until(d -> {
			try {
				return d.findElement(fila(titulo)).getAttribute("class").contains("completada");
			}
			catch (StaleElementReferenceException ex) {
				return false;
			}
		});
		return this;
	}

	public TareasPage eliminar(String titulo) {
		WebElement btn = driver.findElement(fila(titulo)).findElement(By.className("btn-eliminar"));
		click(btn);
		espera.until(ExpectedConditions.invisibilityOfElementLocated(fila(titulo)));
		return this;
	}

	public String mensajeError() {
		return texto(By.id("mensaje-error"));
	}

	public boolean listaVacia() {
		return espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("lista-vacia"))).isDisplayed();
	}

	private By fila(String titulo) {
		return By.xpath("//li[contains(@class,'tarea')][.//span[normalize-space(text())='" + titulo + "']]");
	}

}

package com.example.javatesting.e2e.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Base de los Page Objects: centraliza el navegador, las esperas explícitas y
 * las acciones comunes para que las pruebas describan intención, no detalles
 * del DOM.
 */
public abstract class PaginaBase {

	protected final WebDriver driver;

	protected final WebDriverWait espera;

	protected final String baseUrl;

	protected PaginaBase(WebDriver driver, String baseUrl) {
		this.driver = driver;
		this.baseUrl = baseUrl;
		this.espera = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	protected void click(By localizador) {
		WebElement elemento = espera.until(ExpectedConditions.presenceOfElementLocated(localizador));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", elemento);
		// Usar click directo por JavaScript para evitar problemas de interceptación
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
	}

	protected void click(WebElement elemento) {
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
	}

	protected void escribir(By localizador, String texto) {
		WebElement elemento = espera.until(ExpectedConditions.presenceOfElementLocated(localizador));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", elemento);
		espera.until(ExpectedConditions.visibilityOf(elemento));
		elemento.clear();
		elemento.sendKeys(texto);
	}

	protected String texto(By localizador) {
		return espera.until(ExpectedConditions.visibilityOfElementLocated(localizador)).getText();
	}

	public String titulo() {
		return texto(By.tagName("h1"));
	}

	public String tituloDocumento() {
		return driver.getTitle();
	}

	public String urlActual() {
		return driver.getCurrentUrl();
	}

	public String fuente() {
		return driver.getPageSource();
	}

	public void clickEnPie(String texto) {
		click(By.xpath("//footer//a[normalize-space(text())='" + texto + "']"));
	}

	public void clickEnMenu(String texto) {
		click(By.xpath("//nav[@id='nav-principal']//a[normalize-space(text())='" + texto + "']"));
	}

	public boolean navegacionActiva(String id) {
		return driver.findElement(By.id(id)).getAttribute("class").contains("activo");
	}

	public void redimensionar(int ancho, int alto) {
		driver.manage().window().setSize(new Dimension(ancho, alto));
	}

	public void abrirMenu() {
		click(By.id("btn-menu"));
		espera.until(ExpectedConditions.attributeContains(By.id("nav-principal"), "class", "nav-abierta"));
	}

	public boolean menuAbierto() {
		return driver.findElement(By.id("nav-principal")).getAttribute("class").contains("nav-abierta");
	}

	public String ariaMenu() {
		return driver.findElement(By.id("btn-menu")).getAttribute("aria-expanded");
	}

}

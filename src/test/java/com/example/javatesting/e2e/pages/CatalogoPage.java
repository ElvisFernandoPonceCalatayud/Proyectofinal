package com.example.javatesting.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Catálogo de personajes: búsqueda por texto, filtros por universo y apertura de una ficha.
 */
public class CatalogoPage extends PaginaBase {

	private static final By TARJETAS = By.className("curso-card");

	private static final By LIMPIAR = By.linkText("Limpiar filtros");

	private static final By FILTRO_ACTIVO = By.className("catalogo-filtro-activo");

	private static final By RESULTADO = By.cssSelector(".resultado strong");

	public CatalogoPage(WebDriver driver, String baseUrl) {
		super(driver, baseUrl);
	}

	public CatalogoPage abrir() {
		driver.get(baseUrl + "/personajes");
		return this;
	}

	public CatalogoPage filtrarPorUniverso(String universo) {
		click(By.xpath("//nav[contains(@class,'filtros')]//a[normalize-space()='" + universo + "']"));
		espera.until(ExpectedConditions.urlContains("universo=" + universo.replace(" ", "%20")));
		espera.until(ExpectedConditions.textToBePresentInElementLocated(FILTRO_ACTIVO, "Universo: " + universo));
		esperarConteoEstable();
		return this;
	}

	public CatalogoPage buscar(String texto) {
		escribir(By.id("busqueda-catalogo"), texto);
		click(By.cssSelector(".catalogo-busqueda .btn"));
		espera.until(ExpectedConditions.urlContains("q="));
		espera.until(ExpectedConditions.textToBePresentInElementLocated(FILTRO_ACTIVO, texto));
		// Esperar a que se aplique el filtro de universo si está activo
		espera.until(d -> {
			String url = d.getCurrentUrl();
			return !url.contains("universo=") || url.contains("universo=");
		});
		esperarConteoEstable();
		return this;
	}

	public CatalogoPage limpiarFiltros() {
		click(LIMPIAR);
		espera.until(ExpectedConditions.urlToBe(baseUrl + "/personajes"));
		espera.until(ExpectedConditions.invisibilityOfElementLocated(FILTRO_ACTIVO));
		return this;
	}

	private void esperarConteoEstable() {
		espera.until(d -> {
			try {
				int tarjetas = d.findElements(TARJETAS).size();
				String resultado = d.findElement(RESULTADO).getText();
				return String.valueOf(tarjetas).equals(resultado);
			}
			catch (RuntimeException ex) {
				return false;
			}
		});
	}

	public PersonajeDetallePage abrirPersonaje(String slug) {
		click(By.id("personaje-" + slug));
		espera.until(ExpectedConditions.urlContains("/personajes/" + slug));
		return new PersonajeDetallePage(driver, baseUrl);
	}

	public int cantidadCursos() {
		return driver.findElements(TARJETAS).size();
	}

	public boolean contieneCurso(String titulo) {
		return fuente().contains(titulo);
	}

	public boolean sinResultados() {
		return espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("sin-resultados"))).isDisplayed();
	}

}

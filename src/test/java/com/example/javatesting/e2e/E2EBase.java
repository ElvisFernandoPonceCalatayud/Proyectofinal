package com.example.javatesting.e2e;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.web.server.LocalServerPort;

/**
 * Base común de las pruebas E2E: abre Chrome (o el navegador indicado en
 * {@code -Dnavegador.e2e}), espera los elementos y guarda diagnósticos si un
 * test falla.
 */
abstract class E2EBase {

	@LocalServerPort
	protected int puerto;

	protected WebDriver driver;

	protected WebDriverWait espera;

	@BeforeEach
	void abrirNavegador() {
		driver = DriverFactory.crear(System.getProperty("navegador.e2e", "chrome"));
		espera = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	@AfterEach
	void cerrarNavegador() {
		if (driver != null) {
			driver.quit();
		}
	}

	protected String url(String ruta) {
		return "http://localhost:" + puerto + ruta;
	}

	protected String baseUrl() {
		return "http://localhost:" + puerto;
	}

	/**
	 * Hace clic con JavaScript para que la prueba no dependa de la posición
	 * exacta del elemento ni de animaciones de desplazamiento.
	 */
	protected void click(WebElement elemento) {
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
	}

	protected void click(By localizador) {
		click(espera.until(ExpectedConditions.elementToBeClickable(localizador)));
	}

	protected void guardarDiagnostico(String nombre) {
		try {
			Path carpeta = Path.of("target", "e2e-debug");
			Files.createDirectories(carpeta);
			if (driver != null) {
				Files.writeString(carpeta.resolve(nombre + ".html"), driver.getPageSource());
				Files.write(carpeta.resolve(nombre + ".png"),
						((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
			}
		}
		catch (IOException ignored) {
			// El diagnóstico no debe ocultar el error original.
		}
	}

}

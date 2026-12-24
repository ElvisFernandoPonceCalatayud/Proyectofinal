package com.example.javatesting.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Formulario de contacto con sus validaciones y mensajes de resultado.
 */
public class ContactoPage extends PaginaBase {

	public ContactoPage(WebDriver driver, String baseUrl) {
		super(driver, baseUrl);
	}

	public ContactoPage abrir() {
		driver.get(baseUrl + "/contacto");
		return this;
	}

	public ContactoPage completar(String nombre, String email, String mensaje) {
		escribir(By.id("nombre"), nombre);
		escribir(By.id("email"), email);
		escribir(By.id("mensaje"), mensaje);
		return this;
	}

	public ContactoPage enviar() {
		click(By.id("btn-enviar"));
		return this;
	}

	public String mensajeExito() {
		return texto(By.id("mensaje-exito"));
	}

	public String mensajeError() {
		return texto(By.id("mensaje-error"));
	}

}

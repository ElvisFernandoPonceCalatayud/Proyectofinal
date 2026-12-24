# Versión 06 — Pruebas funcionales con Selenium IDE

**Semana:** 6
**Sesión:** N° 6
**Rama:** `version/06`
**Nivel:** Intermedio

## Objetivo

Grabar y ejecutar un recorrido funcional con Selenium IDE antes de programar la misma lógica con WebDriver.

## Contenido del sílabo cubierto

- Pruebas funcionales y pruebas de interfaz.
- Grabación, reproducción y edición de scripts.
- Selenium IDE y proyectos `.side`.
- Del script grabado al código mantenible.

## Qué incluye esta rama

- Todo lo de `version/05`.
- Pulido visual acumulativo: botones y campos de formulario más consistentes.
- Proyecto `selenium-ide/codelab.side` con el recorrido de inicio, catálogo y detalle.
- Guía de uso de Selenium IDE y relación con la suite WebDriver.
- Indexación selectiva y FAQ: `noindex, nofollow` en la página 404, `robots` explícito en el resto del sitio y JSON-LD `FAQPage` con las preguntas frecuentes de contacto.

## Comandos

### Aplicación en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

### Abrir Selenium IDE

```powershell
Abrir selenium-ide/codelab.side en la extensión Selenium IDE
```

## Evidencia para la entrega

- [x] El proyecto `.side` se abre en Selenium IDE.
- [x] El recorrido valida inicio, catálogo y detalle de un curso.
- [x] La suite JUnit y Newman se mantienen sin cambios.

## Siguiente versión

`version/07` implementa el mismo recorrido con Selenium WebDriver y cross browser.

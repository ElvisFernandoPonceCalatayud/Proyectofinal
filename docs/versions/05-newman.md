# Versión 05 — Automatización con Newman

**Semana:** 5
**Sesión:** N° 5
**Rama:** `version/05`
**Nivel:** Intermedio

## Objetivo

Automatizar la colección de integración con Newman y publicar un reporte reproducible para la entrega y la integración continua.

## Contenido del sílabo cubierto

- Ejecución de colecciones desde la línea de comandos.
- Reportes `cli` y `json`.
- Códigos de salida y automatización en CI.
- Variables de entorno y URL base.

## Qué incluye esta rama

- Todo lo de `version/04`.
- Pulido visual acumulativo: capas de calidad, superficies suaves y foco en el proyecto.
- Script `postman/run-newman.ps1` con reporte en `target/newman-report.json`.
- Documentación de la ejecución manual en Postman y automatizada con Newman.
- Datos estructurados de catálogo: JSON-LD `CollectionPage` en `/cursos` y `Course` con valoración, nivel y oferta gratuita en la ficha de cada curso.

## Comandos

### Aplicación en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

### Colección con Newman

```powershell
.\postman\run-newman.ps1
```

### Ejecución directa

```powershell
newman run postman\CodeLab.postman_collection.json --reporters "cli,json" --reporter-json-export target\newman-report.json
```

## Evidencia para la entrega

- [x] Newman ejecuta **8 peticiones** y **22 aserciones** sin fallos.
- [x] El reporte `target/newman-report.json` se genera correctamente.
- [x] La suite JUnit se mantiene en **57 pruebas** en verde.

## Siguiente versión

`version/06` incorpora las pruebas funcionales con Selenium IDE.

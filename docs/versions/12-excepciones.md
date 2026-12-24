# Versión 12 — Manejo de excepciones y diagnóstico

**Semana:** 12
**Sesión:** N° 12
**Rama:** `version/12`
**Nivel:** Avanzado

## Objetivo

Diagnosticar fallos con capturas, HTML y manejo de excepciones, y validar los errores controlados de la aplicación.

## Contenido del sílabo cubierto

- Excepciones de Selenium y su lectura.
- Captura de pantalla y código fuente en fallos.
- Errores 404 y validaciones de formulario.
- Trazabilidad y depuración de la suite.

## Qué incluye esta rama

- Todo lo de `version/11`.
- Pulido visual acumulativo: alertas, estados vacíos y página 404.
- `ErroresE2EIT` con 3 pruebas: errores de contacto, página 404 y título vacío.
- Diagnóstico automático en `target/e2e-debug/` desde `E2EBase`.
- Acciones dinámicas y formularios nombrados: el botón de compartir anuncia sus cambios con `aria-live`, los formularios de tareas y contacto reciben nombre accesible y la lista de tareas se identifica para lectores.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **79 pruebas** con navegador (57 JUnit + 22 E2E).
- [x] Los fallos generan captura e HTML en `target/e2e-debug/`.
- [x] La página 404 y las validaciones muestran los mensajes esperados.

## Siguiente versión

`version/13` refactoriza la suite E2E con Page Object Model.

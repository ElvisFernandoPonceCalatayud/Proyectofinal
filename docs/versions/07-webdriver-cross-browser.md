# Versión 07 — Selenium WebDriver y Cross Browser

**Semana:** 7
**Sesión:** N° 7
**Rama:** `version/07`
**Nivel:** Intermedio

## Objetivo

Configurar Selenium WebDriver 4 y ejecutar el recorrido funcional en Chrome, Edge y Firefox, con drivers locales y modo headless para CI.

## Contenido del sílabo cubierto

- Arquitectura de Selenium WebDriver.
- Drivers, Selenium Manager y ciclo de vida del navegador.
- Cross browser con Chrome, Edge y Firefox.
- Modo headless y parámetros de ejecución.

## Qué incluye esta rama

- Todo lo de `version/06`.
- Pulido visual acumulativo: tarjetas de curso con elevación y acento de color.
- Dependencia `selenium-java` y perfil Maven `e2e`.
- Carpeta `driver/` con ChromeDriver, EdgeDriver y GeckoDriver.
- `DriverFactory`: crea el navegador y resuelve drivers.
- `E2EBase`: puerto aleatorio, esperas y diagnóstico.
- `CrossBrowserE2EIT`: 2 recorridos × 3 navegadores = 6 ejecuciones.
- Formularios accesibles: ayudas asociadas con `aria-describedby`, campos obligatorios con `aria-required`, teclados optimizados (`inputmode`, `enterkeyhint`) y correo sin autocorrección.

## Comandos

### Suite completa con navegadores visibles

```powershell
.\mvnw.cmd clean verify -Pe2e
```

### Modo headless para CI

```powershell
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true
```

### Forzar un navegador

```powershell
.\mvnw.cmd verify -Pe2e -Dnavegador.e2e=edge
```

## Evidencia para la entrega

- [x] Chrome, Edge y Firefox ejecutan los dos recorridos cross browser.
- [x] La suite suma **63 pruebas** con navegador (57 JUnit + 6 E2E).
- [x] Los drivers locales se usan cuando están disponibles y Selenium Manager como respaldo.

## Siguiente versión

`version/08` profundiza en el manejo de elementos y localizadores.

# Versión 14 — TestNG y DataProvider

**Semana:** 14
**Sesión:** N° 14
**Rama:** `version/14`
**Nivel:** Avanzado

## Objetivo

Incorporar TestNG y `DataProvider` para ejecutar el mismo caso con varios conjuntos de datos, manteniendo separadas las suites de JUnit y TestNG.

## Contenido del sílabo cubierto

- Introducción a TestNG y diferencias con JUnit.
- Anotaciones `@BeforeClass` y `@Test`.
- Parametrización con `@DataProvider`.
- Perfiles de Maven y ejecución selectiva.

## Qué incluye esta rama

- Todo lo de `version/13`.
- Pulido visual acumulativo: insignias y chips de calidad.
- Dependencia TestNG y perfil Maven `testng`.
- Fuente `src/test/testng/java` añadida solo con el perfil.
- `CatalogoDataProviderTest` con 13 ejecuciones: 6 slugs, 6 búsquedas y 1 prueba de estadísticas.
- Ruta de aprendizaje estructurada: JSON-LD `ItemList` con las tres fases y su orden, complementando la página `WebPage` de la ruta.

## Comandos

### Suite JUnit + E2E

```powershell
.\mvnw.cmd clean verify -Pe2e
```

### Suite TestNG

```powershell
.\mvnw.cmd test -Ptestng
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test -Ptestng` ejecuta **13 pruebas TestNG** en verde.
- [x] El perfil `testng` no altera la suite JUnit por defecto.
- [x] Las pruebas usan `DataProvider` y no duplican el cuerpo del caso.
- [x] La suite con navegador se mantiene en **75 pruebas**.

## Siguiente versión

`version/15` añade pruebas automatizadas con base de datos H2.

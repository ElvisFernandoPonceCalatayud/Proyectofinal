# Versión 13 — Page Object Model

**Semana:** 13
**Sesión:** N° 13
**Rama:** `version/13`
**Nivel:** Avanzado

## Objetivo

Refactorizar la suite E2E con Page Object Model: cada página encapsula sus localizadores y acciones, y las pruebas expresan intención de negocio.

## Contenido del sílabo cubierto

- Separación entre pruebas y páginas.
- Encapsulación de localizadores y acciones.
- Reutilización de esperas y clics.
- Mantenimiento cuando cambia la interfaz.

## Qué incluye esta rama

- Todo lo de `version/12`.
- Pulido visual acumulativo: sistema de diseño y radios consistentes.
- Paquete `e2e/pages/` con `PaginaBase`, `InicioPage`, `CatalogoPage`, `CursoDetallePage`, `ContactoPage`, `RutaPage`, `AcercaPage`, `Pagina404Page` y `TareasPage`.
- Las 18 pruebas E2E reescritas con Page Objects; las pruebas didácticas de esperas y errores se consolidan en las clases POM.
- Organización enriquecida: el JSON-LD de CodeLab incorpora el perfil público de GitHub y un punto de contacto de soporte con correo y idioma.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **75 pruebas** con navegador (57 JUnit + 18 E2E).
- [x] Las pruebas no contienen localizadores `By` de la interfaz.
- [x] Cada página tiene una clase con sus acciones principales.

## Siguiente versión

`version/14` incorpora TestNG y DataProvider.

# Versión 16 — Proyecto final

**Semana:** 16
**Sesión:** N° 16
**Rama:** `version/16`
**Nivel:** Final

## Objetivo

Cerrar el proyecto con todas las suites integradas, una prueba de aceptación del recorrido completo y la documentación de entrega.

## Contenido del sílabo cubierto

- Integración de pruebas unitarias, de integración, de base de datos y E2E.
- Prueba de aceptación del flujo de un estudiante.
- Organización del repositorio por versiones.
- Checklist de entrega y evidencias.

## Qué incluye esta rama

- Todo lo de `version/15`.
- Pulido visual acumulativo y acabado de producto: portada, catálogo, detalle, formularios y pie renovados, con estilos de impresión.
- `ProyectoFinalE2EIT`: un estudiante busca un curso, abre su temario, envía una solicitud de contacto y usa el gestor de tareas.
- Documentación final con el mapa de las 16 semanas y las 16 ramas.
- Auditoría final HTML: JSON-LD `WebPage` en la portada enlazado con sitio y organización, y aviso accesible de apertura en pestaña nueva en el enlace a GitHub.
- Acabado funcional: menú móvil con foco atrapado y bloqueo de scroll, contador de mensaje, alertas enfocadas, respaldo al compartir, buscador en la 404 y página 500 amigable.

## Comandos

### JUnit + integración + base de datos

```powershell
.\mvnw.cmd test
```

### TestNG + DataProvider

```powershell
.\mvnw.cmd test -Ptestng
```

### Suite completa con navegadores visibles

```powershell
.\mvnw.cmd clean verify -Pe2e
```

### Modo headless para CI

```powershell
.\mvnw.cmd clean verify -Pe2e -Dheadless.e2e=true
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test` termina con **63 pruebas** en verde.
- [x] ` .\mvnw.cmd test -Ptestng` termina con **13 pruebas** en verde.
- [x] ` .\mvnw.cmd clean verify -Pe2e` termina con **82 pruebas** en verde.
- [x] Chrome, Edge y Firefox ejecutan las pruebas cross browser.
- [x] La prueba de aceptación recorre búsqueda, detalle, contacto y tareas.
- [x] La documentación incluye el mapa de las 16 semanas y las 16 ramas.

## Siguiente versión

La rama `main` integra esta versión como entrega final.

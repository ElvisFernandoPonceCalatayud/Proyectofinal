# Versión 01 — Fundamentos y diseño de pruebas

**Semana:** 1
**Sesión:** N° 1
**Rama:** `version/01`
**Nivel:** Básico

## Objetivo

Construir la versión más básica de CodeLab y establecer el lenguaje común de calidad: tipos de prueba, criterios de aceptación, diseño de casos y primeras pruebas de arranque.

## Contenido del sílabo cubierto

- Introducción a QA, QC y testing.
- Tipos de prueba y pirámide de automatización.
- Criterios de aceptación y diseño de casos de prueba.
- Particiones de equivalencia y valores límite.
- Pruebas de humo del contexto Spring Boot y del endpoint de ejemplo.

## Qué incluye esta rama

- Versión inicial de CodeLab: portada, listado simple de cursos y contacto informativo.
- Sin búsqueda, filtros, detalle de curso, ruta de aprendizaje ni gestor de tareas.
- `JavaTestingApplicationTests`: verifica que el contexto de Spring Boot carga.
- `HelloControllerTests`: verifica el endpoint `/api/hello`.
- Guía de diseño de casos de prueba y criterios de aceptación.
- HTML semántico base: `aria-current` en la navegación, secciones etiquetadas con `aria-labelledby`, foco directo al contenido y metadatos de autor y esquema de color.

## Evolución respecto a la versión anterior

Esta es la línea base. Las siguientes versiones añaden servicios, catálogo funcional, formularios, detalle, pruebas de integración y automatización de navegador.

## Comandos

### Pruebas de arranque

```powershell
.\mvnw.cmd test
```

### Aplicación en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd test` termina con `BUILD SUCCESS` y **2 pruebas** en verde.
- [x] La aplicación abre en `http://localhost:8080` con portada, listado y contacto.
- [x] Los criterios de aceptación y los casos de prueba están documentados.

## Siguiente versión

`version/02` incorpora el servicio de cursos y convierte el listado en un catálogo con búsqueda, filtros por nivel, estadísticas y detalle de curso.

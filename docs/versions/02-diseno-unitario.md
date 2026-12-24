# Versión 02 — Diseño de pruebas unitarias

**Semana:** 2
**Sesión:** N° 2
**Rama:** `version/02`
**Nivel:** Básico

## Objetivo

Convertir el listado simple de la semana 1 en un catálogo funcional y diseñar la suite unitaria del servicio de cursos con particiones de equivalencia, valores límite y cobertura de caminos.

## Contenido del sílabo cubierto

- Diseño de casos de prueba.
- Particiones de equivalencia y valores límite.
- Cobertura de caminos y criterios de aceptación.
- Pruebas unitarias con JUnit 5.
- Organización y nombres de pruebas.

## Qué incluye esta rama

- Catálogo con búsqueda por texto y filtros por nivel.
- Detalle de curso con temario, instructor, requisitos y proyecto.
- Estadísticas del catálogo.
- `CursoServiceTest` con 15 pruebas sobre listado, búsqueda, filtros, estadísticas y coherencia del temario.
- HTML con metadatos Open Graph y Twitter, búsqueda con teclado optimizado, tarjetas enlazadas por su título y región de resultados anunciada con `aria-live`.

## Evolución respecto a la versión anterior

`version/01` era una portada con listado fijo y contacto informativo. `version/02` incorpora el modelo de cursos, el servicio con búsqueda y filtros, las páginas de catálogo y detalle, y las primeras 15 pruebas unitarias.

## Comandos

### Suite unitaria

```powershell
.\mvnw.cmd test
```

### Aplicación en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd test` termina con `BUILD SUCCESS` y **17 pruebas** en verde.
- [x] El catálogo responde a `?q=java` y `?nivel=Principiante`.
- [x] El detalle de un curso muestra temario, instructor y proyecto.
- [x] Las pruebas cubren casos válidos, inválidos y límites del servicio.

## Siguiente versión

`version/03` añade el gestor de tareas, el formulario de contacto con validación y las pruebas de JUnit 5 con Mockito.

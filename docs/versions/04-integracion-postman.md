# Versión 04 — Pruebas de integración y Postman

**Semana:** 4
**Sesión:** N° 4
**Rama:** `version/04`
**Nivel:** Intermedio

## Objetivo

Completar la aplicación con ruta de aprendizaje, acerca, 404 y navegación responsive, y validar la integración entre controladores, servicios y vistas con pruebas HTTP y una colección de Postman ejecutable.

## Contenido del sílabo cubierto

- Pruebas de integración con Spring Boot Test.
- Peticiones HTTP reales con `HttpClient` y puerto aleatorio.
- Validación de formularios, redirecciones y códigos de estado.
- Colecciones de Postman, variables y aserciones.
- Diferencia entre prueba unitaria, de integración y E2E.

## Qué incluye esta rama

- Ruta de aprendizaje en tres fases.
- Página "Acerca de" con misión, historia y tecnología.
- Página 404 amigable.
- Navegación responsive con menú móvil y pie de página completo.
- `CatalogoIntegracionTest` con 13 pruebas.
- `ContactoIntegracionTest` con 6 pruebas.
- `TareaIntegracionTest` con 5 pruebas.
- Colección `postman/CodeLab.postman_collection.json` con 8 peticiones.
- HTML semántico y SEO base: `aria-current` en las migas, foco directo al contenido, metadatos de autor y Twitter, JSON-LD de organización y sitio, tarjetas enlazadas por su título y regiones de estado anunciadas con `aria-live`.

## Evolución respecto a la versión anterior

`version/03` ya tenía catálogo, tareas y contacto. `version/04` completa la experiencia de navegación y la interfaz pública, y añade la primera suite de integración HTTP más la colección de Postman. La aplicación alcanza aquí su funcionalidad completa; las próximas semanas automatizan y refuerzan su calidad.

## Comandos

### Suite JUnit de unidad e integración

```powershell
.\mvnw.cmd test
```

### Aplicación para ejecutar Postman

```powershell
.\mvnw.cmd spring-boot:run
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd test` termina con `BUILD SUCCESS` y **57 pruebas** en verde.
- [x] La aplicación incluye inicio, catálogo, detalle, ruta, acerca, contacto y 404.
- [x] El gestor de tareas y el formulario de contacto funcionan de extremo a extremo.
- [x] La colección de Postman contiene 8 peticiones con aserciones.

## Siguiente versión

`version/05` incorpora Newman para ejecutar la colección de Postman desde la línea de comandos y generar un reporte de resultados.

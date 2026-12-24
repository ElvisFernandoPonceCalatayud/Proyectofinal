# Versión 03 — JUnit 5 y Mockito

**Semana:** 3
**Sesión:** N° 3
**Rama:** `version/03`
**Nivel:** Intermedio

## Objetivo

Completar la aplicación con el gestor de tareas y el formulario de contacto, y ampliar la suite unitaria con JUnit 5 y Mockito para aislar dependencias y cubrir validaciones, estados y excepciones.

## Contenido del sílabo cubierto

- JUnit 5: ciclo de vida, assertions y pruebas parametrizadas.
- Mockito: mocks, stubs, `@Mock`, `@InjectMocks` y verificación de interacciones.
- Pruebas de excepciones y casos límite.
- Aislamiento de dependencias en servicios.

## Qué incluye esta rama

- Gestor de tareas en la portada: crear, completar, reabrir y eliminar.
- Formulario de contacto con validación, errores y confirmación.
- `TareaServiceTest` con 6 pruebas.
- `ContactoServiceTest` con 10 pruebas.
- `CursoServiceTest` con 15 pruebas y las 2 pruebas de arranque.
- HTML accesible para formularios y tareas: ayudas asociadas con `aria-describedby`, botones con nombre contextual (`aria-label`), regiones de estado vivas, datos estructurados JSON-LD y navegación del pie como `nav` etiquetado.

## Evolución respecto a la versión anterior

`version/02` incorporó el catálogo con búsqueda, filtros y detalle. `version/03` añade las funcionalidades interactivas de tareas y contacto, junto con las pruebas de Mockito que aíslan el repositorio y validan los servicios.

## Comandos

### Suite unitaria completa

```powershell
.\mvnw.cmd test
```

### Aplicación en marcha

```powershell
.\mvnw.cmd spring-boot:run
```

## Evidencia para la entrega

- [x] `.\mvnw.cmd test` termina con `BUILD SUCCESS` y **33 pruebas** en verde.
- [x] Se puede crear, completar, reabrir y eliminar una tarea.
- [x] El formulario de contacto valida y muestra mensajes de éxito o error.
- [x] Las pruebas de Mockito verifican las interacciones con el repositorio.

## Siguiente versión

`version/04` completa la interfaz con ruta de aprendizaje, acerca, 404, navegación responsive y pruebas de integración HTTP con Postman.

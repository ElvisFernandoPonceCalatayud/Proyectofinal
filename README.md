# Marvel Catalog · Proyecto Java Testing

> **Versión 16 · Entrega final.** Catálogo web de personajes del Universo Marvel construido como proyecto real para practicar pruebas unitarias, de integración, E2E, TestNG y base de datos con **Java 21**, **Spring Boot 4.2** y **Thymeleaf**.

Marvel Catalog reúne **18 personajes icónicos**, **5 universos** (Marvel 616, Cósmico, Mutante, Místico y Tecnológico) y un catálogo navegable con búsqueda y filtros. Cada ficha incluye retrato, descripción, poderes, estadísticas de combate, arcos argumentales desplegables y personajes relacionados.

La aplicación conserva el recorrido formativo de 16 semanas: las ramas `version/01` … `version/16` son acumulativas y la rama `main` integra la entrega final con el tema visual Marvel Catalog y las suites completas de pruebas.

## Contenido de la aplicación

- **Portada**: hero con personaje destacado, estadísticas del catálogo, tira de calidad, bloques de proyecto y gestor de tareas en vivo.
- **Catálogo** (`/personajes`): búsqueda por nombre, alias, poder, equipo o universo, filtros por universo, contador de resultados y estado vacío accesible.
- **Ficha de personaje** (`/personajes/{slug}`): retrato remoto, biografía, poderes, estadísticas de combate, arcos argumentales en `<details>` y personajes relacionados.
- **Universos y sagas** (`/ruta`): recorrido por las fases del catálogo con resultados de cada universo.
- **Proyecto** (`/acerca`): misión, valores, historia y stack tecnológico.
- **Contacto** (`/contacto`): formulario validado con contador de caracteres, alertas de error y errores por campo.
- **Gestor de tareas** (`POST /tareas`): crear, completar/reabrir y eliminar tareas guardadas en memoria.
- **Errores**: páginas `404` y `500` amigables con enlace de vuelta al catálogo.
- **API de ejemplo**: `GET /api/hello`.

## Tema visual Marvel Catalog

El diseño se apoya en un único CSS versionado (`src/main/resources/static/css/estilos-marvel.css`, cargado como `?v=22`) con caché desactivada desde `application.properties`:

- **Tema oscuro con fondo negro**: fondo base `#050506` con halos sutiles rojo y azul, superficies elevadas `#121218`, bordes `#24242d` y tipografía clara de alto contraste.
- **Paleta heroica**: rojo Marvel (`#e62429`), azul oscuro (`#1e3a5f`), azul brillante para enlaces (`#74a9ff`), dorado (`#ffd700`) y rojo luminoso para textos de acento (`#ff5c61`).
- **Tipografía editorial**: `Anton` para titulares de impacto, `Oswald` para títulos y navegación, `Inter` para cuerpo y `JetBrains Mono` para código; interlineado y jerarquía reforzados.
- **Logo Marvel y acabado metálico**: logo SVG local de Marvel (`/img/marvel-logo.svg`) enmarcado en cromo en cabecera y pie, titulares con cromo pulido, cifras y sellos en oro metálico, botones con relieve, tarjetas biseladas y superficies de acero cepillado.
- **Retratos de personajes**: imágenes remotas de Fandom (`static.wikia.nocookie.net`) renderizadas con `<img>` reales, `loading="lazy"`, `decoding="async"`, texto alternativo descriptivo y degradados de respaldo por estilo de personaje.
- **Tarjetas estilo ficha**: miniatura en formato retrato, insignia de rareza, universo, año de debut, rating, poderes y datos de afiliación.
- **Ficha de detalle**: retrato enmarcado, poderes como chips, paneles `<details>` para arcos argumentales y panel lateral de estadísticas.
- **Efectos**: animaciones de entrada escalonadas, *hover* con elevación y brillo, insignias flotantes y foco visible.
- **Responsive mobile-first**: una columna en móvil, dos en tablet y varias en escritorio; menú lateral desplegable con `aria-expanded`; sin desbordamiento horizontal.
- **Accesibilidad**: enlace «Saltar al contenido», un solo `h1` por página, regiones `aria-live`, `aria-current`, `prefers-reduced-motion`, `prefers-contrast: high` e impresión limpia.
- **SEO**: metadatos sociales y JSON-LD (`Organization`, `WebSite`, `CollectionPage`, `Person`, `FAQPage`, entre otros) sin duplicar identificadores.

## Niveles de prueba

| Nivel | Tecnología | Qué cubre | Comando |
|---|---|---|---|
| Arranque | JUnit 5 + Spring Boot Test | Contexto de la aplicación y endpoint de ejemplo | `.\mvnw.cmd test` |
| Unitarias | JUnit 5 + Mockito + AssertJ | Servicios de personajes, tareas y contacto | `.\mvnw.cmd test` |
| Integración | Spring Boot Test + MockMvc | Catálogo, filtros, detalle, contacto y tareas | `.\mvnw.cmd test` |
| Base de datos | H2 + JdbcTemplate | CRUD, restricciones y consultas | `.\mvnw.cmd test` |
| TestNG | TestNG + DataProvider | 18 ejecuciones parametrizadas | `.\mvnw.cmd test -Ptestng` |
| E2E | Selenium 4 + Page Objects | Catálogo, detalle, navegación, menú móvil, tareas, contacto, 404 y flujo completo | `.\mvnw.cmd verify -Pe2e "-Dheadless.e2e=true"` |

La entrega final suma **100 ejecuciones en verde**: **63** pruebas JUnit (unitarias, integración y base de datos), **19** pruebas E2E con Selenium 4 y **18** pruebas TestNG con DataProvider. Consulta `docs/versions/16-proyecto-final.md` para el detalle.

## Requisitos

- JDK 21 o superior
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)
- Chrome, Edge o Firefox para las pruebas E2E
- Conexión a internet para las fuentes y los retratos remotos de los personajes

## Cómo ejecutar la aplicación

```powershell
.\mvnw.cmd spring-boot:run
```

Abre `http://localhost:8080`.

Si cambias CSS o plantillas y ya tenías la aplicación abierta, recarga con `Ctrl+F5` o reinicia la ejecución: el CSS está versionado (`?v=22`) y se sirve con `Cache-Control: no-cache`.

## Endpoints

- `GET /` — portada con personaje destacado, estadísticas, tira de calidad, proyecto y gestor de tareas.
- `GET /personajes` — catálogo completo; admite búsqueda `?q=spider` y filtro por universo `?universo=Marvel 616`.
- `GET /personajes/{slug}` — ficha del personaje con poderes, estadísticas, arcos argumentales y relacionados.
- `GET /ruta` — universos y sagas del catálogo.
- `GET /acerca` — información del proyecto, valores, historia y stack.
- `GET /contacto` — formulario de contacto.
- `POST /contacto` — valida y registra un mensaje (`nombre`, `email`, `mensaje`).
- `POST /tareas` — crea una tarea (formulario `titulo`).
- `POST /tareas/{id}/completar` — alterna el estado de una tarea.
- `POST /tareas/{id}/eliminar` — elimina una tarea.
- `GET /api/hello` — endpoint de ejemplo.

## Comandos de pruebas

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
.\mvnw.cmd verify -Pe2e
```

### Modo headless para CI

```powershell
.\mvnw.cmd verify -Pe2e "-Dheadless.e2e=true"
```

## Documentación

- `docs/versions/16-proyecto-final.md` — alcance, comandos y checklist de la entrega final.
- `docs/silabo/README.md` — mapa completo de las 16 semanas y las ramas.
- `docs/informe-completo-codelab.pdf` — informe completo del proyecto y de todas las ramas.
- `docs/informe-mejoras-codelab.pdf` — informe de mejoras de la interfaz y accesibilidad.

## Estado de las ramas

| Rama | Estado y contenido |
|---|---|
| `version/01` … `version/16` | Las 16 ramas semanales publicadas; cada una es acumulativa y conserva las pruebas y la documentación anteriores. |
| `main` | Entrega final integrada con el catálogo Marvel, retratos remotos, tema visual completo y las suites JUnit, E2E y TestNG en verde. |
| `desarrollo` | Guía de integración en `docs/ramas/desarrollo.md`, rebasada sobre `main`. |
| `entrega` | Guía de presentación en `docs/ramas/entrega.md`, rebasada sobre `main`. |
| `interface` | Línea de diseño previa, conservada sin modificaciones. |

## Mapa de las 16 semanas

| Semana | Tema | Rama |
|---|---|---|
| 1 | Fundamentos y diseño de pruebas | `version/01` |
| 2 | Diseño de pruebas unitarias | `version/02` |
| 3 | JUnit 5 y Mockito | `version/03` |
| 4 | Pruebas de integración y Postman | `version/04` |
| 5 | Automatización con Newman | `version/05` |
| 6 | Pruebas funcionales con Selenium IDE | `version/06` |
| 7 | Selenium WebDriver y Cross Browser | `version/07` |
| 8 | Elementos y localizadores | `version/08` |
| 9 | Interacciones con elementos web | `version/09` |
| 10 | Localizadores avanzados | `version/10` |
| 11 | Sincronización y esperas | `version/11` |
| 12 | Manejo de excepciones y diagnóstico | `version/12` |
| 13 | Page Object Model | `version/13` |
| 14 | TestNG y DataProvider | `version/14` |
| 15 | Pruebas con base de datos | `version/15` |
| 16 | Proyecto final | `version/16` |

Cada rama es acumulativa y conserva las pruebas y la documentación de las semanas anteriores. La rama `main` integra la entrega final.

## Tecnologías

- Java 21
- Spring Boot 4.2 (Web MVC + Thymeleaf)
- JUnit 5, Mockito y AssertJ
- Selenium 4, TestNG y H2 (`JdbcTemplate`)
- Maven Wrapper incluido

# Sílabo de Pruebas de Software y versiones del proyecto

Este documento relaciona las **16 semanas de contenido** del sílabo (sesiones N° 1 a N° 16) con las 16 ramas semanales del repositorio. La socialización del sílabo y el ingreso de notas son hitos administrativos y se gestionan fuera de estas 16 semanas.

La aplicación también evoluciona: `version/01` es la versión más básica (portada, listado simple y contacto informativo), `version/02` añade el catálogo con búsqueda, filtros y detalle, `version/03` incorpora el gestor de tareas y el formulario de contacto, y `version/04` completa la interfaz con ruta, acerca y 404. Desde `version/05` la funcionalidad se mantiene estable y cada rama mejora la calidad mediante automatización, refactorización, nuevas capas de prueba y un acabado visual acumulativo.

## Mapa de semanas, sesiones y ramas

| Semana | Sesión | Tema principal | Rama | Evidencia principal |
|---|---|---|---|---|
| 1 | N° 1 | Fundamentos y diseño de pruebas | `version/01` | Versión inicial de CodeLab: portada, listado simple de seis cursos y contacto informativo. |
| 2 | N° 2 | Diseño de pruebas unitarias | `version/02` | Catálogo con búsqueda, filtros por nivel, estadísticas y detalle de curso; `CursoServiceTest` con 15 pruebas. |
| 3 | N° 3 | JUnit 5 y Mockito | `version/03` | Gestor de tareas y formulario de contacto; `TareaServiceTest` (6) y `ContactoServiceTest` (10) con JUnit 5 y Mockito. |
| 4 | N° 4 | Pruebas de integración y Postman | `version/04` | Aplicación completa con ruta, acerca y 404; `CatalogoIntegracionTest` con 13 pruebas de páginas, filtros, búsqueda y detalle. |
| 5 | N° 5 | Automatización con Newman | `version/05` | Script `postman/run-newman.ps1` con reporte en `target/newman-report.json`. |
| 6 | N° 6 | Pruebas funcionales con Selenium IDE | `version/06` | Proyecto `selenium-ide/codelab.side` con el recorrido de inicio, catálogo y detalle. |
| 7 | N° 7 | Selenium WebDriver y Cross Browser | `version/07` | Dependencia `selenium-java` y perfil Maven `e2e`. |
| 8 | N° 8 | Elementos y localizadores | `version/08` | `CatalogoE2EIT` con 5 pruebas: navegación, filtros, búsqueda, temario, ruta, acerca y contacto. |
| 9 | N° 9 | Interacciones con elementos web | `version/09` | `TareasE2EIT` con 2 pruebas: flujo completo del gestor y error de título vacío. |
| 10 | N° 10 | Localizadores avanzados | `version/10` | `NavegacionE2EIT` con 3 pruebas: pie de página, menú móvil y sección activa. |
| 11 | N° 11 | Sincronización y esperas | `version/11` | `EsperasE2EIT` con 3 pruebas: confirmación de contacto, cambio de estado de una tarea y resultados de búsqueda. |
| 12 | N° 12 | Manejo de excepciones y diagnóstico | `version/12` | `ErroresE2EIT` con 3 pruebas: errores de contacto, página 404 y título vacío. |
| 13 | N° 13 | Page Object Model | `version/13` | Paquete `e2e/pages/` con `PaginaBase`, `InicioPage`, `CatalogoPage`, `CursoDetallePage`, `ContactoPage`, `RutaPage`, `AcercaPage`, `Pagina404Page` y `TareasPage`. |
| 14 | N° 14 | TestNG y DataProvider | `version/14` | Dependencia TestNG y perfil Maven `testng`. |
| 15 | N° 15 | Pruebas con base de datos | `version/15` | Dependencias de prueba `spring-jdbc` y `h2`. |
| 16 | N° 16 | Proyecto final | `version/16` | `ProyectoFinalE2EIT`: un estudiante busca un curso, abre su temario, envía una solicitud de contacto y usa el gestor de tareas. |

## Hitos administrativos

- **Socialización del sílabo:** presentación de la unidad, lineamientos y acta de socialización.
- **Ingreso de notas:** registro final en el Sistema Registra.

## Cómo recorrer las versiones

```powershell
git branch -a
git checkout version/01
.\mvnw.cmd test
```

Cada rama tiene su propio `docs/versions/XX-*.md` con el alcance, los comandos y la lista de verificación. Las ramas son acumulativas: `version/16` contiene todo el proyecto y `main` integra la entrega final. La aplicación pasa de la versión más básica en `version/01` a la interfaz completa en `version/04`; de `version/05` en adelante se mantiene la funcionalidad, el diseño se pule de forma acumulativa y la calidad se refuerza con pruebas.

## Criterios de entrega

- La aplicación compila con Java 21 y Maven Wrapper.
- Las pruebas de la versión pasan con el comando indicado en su documento.
- La rama conserva solo las pruebas y dependencias de su alcance.
- `main` integra la versión final con la interfaz profesional y todas las pruebas.

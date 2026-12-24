# Versión 15 — Pruebas con base de datos

**Semana:** 15
**Sesión:** N° 15
**Rama:** `version/15`
**Nivel:** Avanzado

## Objetivo

Automatizar pruebas contra una base de datos relacional con H2 en memoria, `JdbcTemplate` y SQL real: esquema, CRUD, restricciones y consultas.

## Contenido del sílabo cubierto

- Preparación de una base de datos de prueba aislada.
- Esquema, carga de datos y limpieza.
- Inserción, consulta, actualización y borrado.
- Restricciones de integridad y consultas con filtros.

## Qué incluye esta rama

- Todo lo de `version/14`.
- Pulido visual acumulativo: fondos, profundidad y contraste.
- Dependencias de prueba `spring-jdbc` y `h2`.
- `BaseDatosTest` con 6 pruebas: CRUD, restricción `NOT NULL`, conteo y consulta filtrada.
- Base H2 en memoria `jdbc:h2:mem:codelab_bd`, recreada antes de cada prueba.
- Avisos del gestor de tareas y errores: contador con `role=status` y `aria-live`, mensaje de lista vacía anunciado y lista de errores del formulario etiquetada.

## Comandos

### Suite JUnit + integración + BD

```powershell
.\mvnw.cmd test
```

### Suite TestNG

```powershell
.\mvnw.cmd test -Ptestng
```

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] ` .\mvnw.cmd test` ejecuta **63 pruebas** en verde, incluidas las 6 de base de datos.
- [x] El esquema se crea y se destruye de forma aislada en cada prueba.
- [x] Se validan restricciones de integridad y consultas con filtros.
- [x] La suite con navegador suma **81 pruebas** (63 JUnit + 18 E2E).

## Siguiente versión

`version/16` integra la prueba de aceptación y la documentación final.

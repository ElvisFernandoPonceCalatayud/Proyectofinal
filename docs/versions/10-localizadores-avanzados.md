# Versión 10 — Localizadores avanzados

**Semana:** 10
**Sesión:** N° 10
**Rama:** `version/10`
**Nivel:** Intermedio

## Objetivo

Resolver localizadores avanzados para el pie de página, el menú responsive y el estado activo de la navegación.

## Contenido del sílabo cubierto

- XPath con predicados y `normalize-space`.
- Selectores CSS y `linkText`.
- Elementos dentro de un contenedor.
- Estados activos y menú responsive.

## Qué incluye esta rama

- Todo lo de `version/09`.
- Pulido visual acumulativo: cabecera, navegación y pie de página refinados.
- `NavegacionE2EIT` con 3 pruebas: pie de página, menú móvil y sección activa.
- Jerarquía y regiones complementarias: separadores decorativos ocultos a lectores, región de ayuda del catálogo con título propio, recomendación de ruta etiquetada por su encabezado y cuerpo del curso nombrado.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **73 pruebas** con navegador (57 JUnit + 16 E2E).
- [x] Los enlaces del pie y del menú se localizan sin depender del orden.
- [x] La sección activa se valida en cursos, ruta y acerca.

## Siguiente versión

`version/11` incorpora sincronización y esperas explícitas.

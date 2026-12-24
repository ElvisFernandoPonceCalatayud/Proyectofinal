# Versión 08 — Elementos y localizadores

**Semana:** 8
**Sesión:** N° 8
**Rama:** `version/08`
**Nivel:** Intermedio

## Objetivo

Localizar y manipular los elementos del catálogo con id, name, CSS, XPath y linkText, verificando contenido y navegación.

## Contenido del sílabo cubierto

- DOM y estrategias de localización.
- Localizadores por id, name, className, CSS y XPath.
- Lectura de texto, atributos y listas de elementos.
- Búsqueda combinada y detalle de curso.

## Qué incluye esta rama

- Todo lo de `version/07`.
- Pulido visual acumulativo: tipografía, ritmo y jerarquía más cuidados.
- `CatalogoE2EIT` con 5 pruebas: navegación, filtros, búsqueda, temario, ruta, acerca y contacto.
- Estados del catálogo: filtros de nivel activos marcados con `aria-current`, enlace de limpieza con nombre ampliado y aviso de vacío anunciado con `aria-live`.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **68 pruebas** con navegador (57 JUnit + 11 E2E).
- [x] Las pruebas usan al menos cinco estrategias de localización.
- [x] El catálogo, el detalle y el contacto funcionan en Chrome.

## Siguiente versión

`version/09` automatiza interacciones completas sobre el gestor de tareas.

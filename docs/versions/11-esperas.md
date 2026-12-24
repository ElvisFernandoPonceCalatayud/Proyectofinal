# Versión 11 — Sincronización y esperas

**Semana:** 11
**Sesión:** N° 11
**Rama:** `version/11`
**Nivel:** Avanzado

## Objetivo

Sincronizar la suite con esperas explícitas y condiciones para eliminar esperas fijas y reducir pruebas inestables.

## Contenido del sílabo cubierto

- Esperas implícitas, explícitas y fluidas.
- `WebDriverWait` y `ExpectedConditions`.
- Condiciones personalizadas con lambdas.
- Buenas prácticas contra `Thread.sleep`.

## Qué incluye esta rama

- Todo lo de `version/10`.
- Pulido visual acumulativo: transiciones suaves en tarjetas y enlaces.
- `EsperasE2EIT` con 3 pruebas: confirmación de contacto, cambio de estado de una tarea y resultados de búsqueda.
- SEO de páginas informativas: JSON-LD `WebPage` en la ruta, `AboutPage` en acerca, `ContactPage` en contacto y `BreadcrumbList` en la ficha de cada curso.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **76 pruebas** con navegador (57 JUnit + 19 E2E).
- [x] Las pruebas esperan condiciones reales y no usan `Thread.sleep`.
- [x] Los mensajes y estados dinámicos se detectan de forma estable.

## Siguiente versión

`version/12` añade manejo de excepciones y diagnóstico de fallos.

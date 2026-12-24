# Versión 09 — Interacciones con elementos web

**Semana:** 9
**Sesión:** N° 9
**Rama:** `version/09`
**Nivel:** Intermedio

## Objetivo

Automatizar interacciones completas: escribir, hacer clic, enviar formularios, leer estados y encadenar acciones sobre la interfaz.

## Contenido del sílabo cubierto

- `sendKeys`, `clear`, `click` y `submit`.
- Formularios y validación en el navegador.
- Estados dinámicos y atributos `class`.
- Flujos completos de crear, completar y eliminar.

## Qué incluye esta rama

- Todo lo de `version/08`.
- Pulido visual acumulativo: gestor de tareas con estados y bordes de acento.
- `TareasE2EIT` con 2 pruebas: flujo completo del gestor y error de título vacío.
- Regiones informativas y 404: título de error asociado al `main`, sugerencias como `nav` etiquetado, listas de ruta e historia con nombre accesible y FAQ agrupadas.

## Comandos

### Suite completa con navegador

```powershell
.\mvnw.cmd clean verify -Pe2e
```

## Evidencia para la entrega

- [x] La suite suma **70 pruebas** con navegador (57 JUnit + 13 E2E).
- [x] El flujo crea, completa y elimina una tarea.
- [x] La validación de título vacío muestra el mensaje esperado.

## Siguiente versión

`version/10` resuelve localizadores avanzados en el pie, el menú y la navegación activa.

# Pruebas de integración con Postman y Newman — semana 5

Esta carpeta contiene la colección de integración creada en la semana 4 y su automatización con Newman en la semana 5.

## Requisitos

- Aplicación en marcha en `http://localhost:8080`.
- Postman para ejecutar la colección de forma interactiva.
- Node.js y Newman para la ejecución automatizada:

```powershell
npm install -g newman
```

## Ejecutar con Postman

1. Importa `CodeLab.postman_collection.json`.
2. Verifica la variable `baseUrl`.
3. Ejecuta la colección completa con **Run collection**.

## Ejecutar con Newman

Con la aplicación en marcha:

```powershell
.\postman\run-newman.ps1
```

O directamente:

```powershell
newman run postman\CodeLab.postman_collection.json --reporters "cli,json" --reporter-json-export target\newman-report.json
```

## Cobertura

- Inicio y marca CodeLab.
- Catálogo completo y filtro por nivel.
- Detalle de un curso y temario.
- Contacto válido con mensaje de confirmación.
- Contacto inválido con error de validación.

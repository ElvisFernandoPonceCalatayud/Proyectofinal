# Drivers locales

Esta carpeta contiene los WebDriver que usan las pruebas E2E del proyecto:

| Navegador | Driver | Versión |
|---|---|---|
| Google Chrome | `chromedriver.exe` | 158.0.8127.107 |
| Microsoft Edge | `msedgedriver.exe` | 158.0.4370.45 |
| Mozilla Firefox | `geckodriver.exe` | 0.37.1 |

`DriverFactory` detecta estos ejecutables y configura las propiedades
`webdriver.chrome.driver`, `webdriver.edge.driver` y `webdriver.gecko.driver`.
Si un driver no está en esta carpeta, Selenium Manager lo descarga
automáticamente.

## Actualizar un driver

La versión del driver debe coincidir con la versión mayor del navegador
instalado. Se pueden obtener con Selenium Manager:

```powershell
& "$env:USERPROFILE\.cache\selenium\manager\*\selenium-manager.exe" --browser chrome --output json
& "$env:USERPROFILE\.cache\selenium\manager\*\selenium-manager.exe" --browser edge --output json
& "$env:USERPROFILE\.cache\selenium\manager\*\selenium-manager.exe" --browser firefox --output json
```

Copia el `driver_path` indicado a esta carpeta con el nombre correspondiente.

## Nota sobre Firefox

Si Firefox no está instalado en el sistema, Selenium Manager puede descargar
una copia de pruebas. `DriverFactory` la detecta en la caché de Selenium y la
usa automáticamente. Las pruebas de navegadores no disponibles se omiten.

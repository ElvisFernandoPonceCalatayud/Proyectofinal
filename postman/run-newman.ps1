$ErrorActionPreference = "Stop"

if (-not (Get-Command newman -ErrorAction SilentlyContinue)) {
    Write-Error "Newman no está instalado. Ejecuta: npm install -g newman"
}

$raiz = Split-Path -Parent $PSScriptRoot
$coleccion = Join-Path $PSScriptRoot "CodeLab.postman_collection.json"
$reporte = Join-Path $raiz "target\newman-report.json"

if (-not (Test-Path (Join-Path $raiz "target"))) {
    New-Item -ItemType Directory -Path (Join-Path $raiz "target") | Out-Null
}

Write-Host "Ejecutando la colección de integración con Newman..." -ForegroundColor Cyan
newman run $coleccion --reporters "cli,json" --reporter-json-export $reporte
$codigo = $LASTEXITCODE
if ($codigo -ne 0) {
    Write-Error "La colección de Newman falló con código $codigo."
}

Write-Host "Reporte generado en $reporte" -ForegroundColor Green

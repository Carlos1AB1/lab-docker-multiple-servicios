# Script de Inicialización de Git y Push a GitHub
# Ejecuta este script en PowerShell para configurar Git y subir el proyecto

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Git Setup - Criaturas Míticas" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Paso 1: Verificar si Git está instalado
Write-Host "[1/6] Verificando instalación de Git..." -ForegroundColor Yellow
try {
    $gitVersion = git --version
    Write-Host "✓ Git encontrado: $gitVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Git no está instalado. Por favor instala Git primero." -ForegroundColor Red
    Write-Host "Descarga: https://git-scm.com/downloads" -ForegroundColor Yellow
    exit 1
}
Write-Host ""

# Paso 2: Configurar usuario de Git (si no está configurado)
Write-Host "[2/6] Configurando Git..." -ForegroundColor Yellow
$userName = git config --global user.name
$userEmail = git config --global user.email

if (-not $userName -or -not $userEmail) {
    Write-Host "Necesitas configurar tu usuario de Git" -ForegroundColor Yellow
    $nombre = Read-Host "Ingresa tu nombre"
    $email = Read-Host "Ingresa tu email"
    
    git config --global user.name "$nombre"
    git config --global user.email "$email"
    Write-Host "✓ Usuario configurado" -ForegroundColor Green
} else {
    Write-Host "✓ Usuario ya configurado: $userName <$userEmail>" -ForegroundColor Green
}
Write-Host ""

# Paso 3: Inicializar repositorio
Write-Host "[3/6] Inicializando repositorio..." -ForegroundColor Yellow
if (Test-Path ".git") {
    Write-Host "✓ Repositorio ya inicializado" -ForegroundColor Green
} else {
    git init
    Write-Host "✓ Repositorio inicializado" -ForegroundColor Green
}
Write-Host ""

# Paso 4: Agregar archivos
Write-Host "[4/6] Agregando archivos..." -ForegroundColor Yellow
git add .
Write-Host "✓ Archivos agregados al staging area" -ForegroundColor Green
Write-Host ""

# Paso 5: Hacer commit
Write-Host "[5/6] Haciendo commit inicial..." -ForegroundColor Yellow
$commitMessage = @"
feat: initial commit - Sistema de gestión de criaturas míticas

- Implementación completa de CRUD con Spring Boot
- Aplicación de principios SOLID y arquitectura limpia
- Dockerización de aplicación Java y MySQL
- Configuración de Spring Boot y MySQL 8.0
- API REST con validaciones y manejo de errores
- Documentación completa paso a paso
- Scripts de inicialización y ejemplos de uso
"@

git commit -m $commitMessage
Write-Host "✓ Commit realizado" -ForegroundColor Green
Write-Host ""

# Paso 6: Configurar remoto y push
Write-Host "[6/6] Configurando remoto y subiendo a GitHub..." -ForegroundColor Yellow

# Eliminar remoto si existe
$remoteExists = git remote | Select-String "origin"
if ($remoteExists) {
    git remote remove origin
    Write-Host "  Remoto anterior eliminado" -ForegroundColor Gray
}

# Agregar remoto
git remote add origin https://github.com/Carlos1AB1/lab-docker-multiple-servicios.git
Write-Host "✓ Remoto configurado" -ForegroundColor Green

# Cambiar a rama main
git branch -M main
Write-Host "✓ Rama renombrada a 'main'" -ForegroundColor Green

# Push
Write-Host ""
Write-Host "Subiendo código a GitHub..." -ForegroundColor Yellow
Write-Host "Si es tu primera vez, es posible que te pida autenticación." -ForegroundColor Cyan
Write-Host ""

try {
    git push -u origin main
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Green
    Write-Host "   ✓ ÉXITO - Código subido a GitHub" -ForegroundColor Green
    Write-Host "========================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "Repositorio: https://github.com/Carlos1AB1/lab-docker-multiple-servicios" -ForegroundColor Cyan
    Write-Host ""
} catch {
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Red
    Write-Host "   ✗ Error al subir a GitHub" -ForegroundColor Red
    Write-Host "========================================" -ForegroundColor Red
    Write-Host ""
    Write-Host "Si necesitas autenticación, puedes:" -ForegroundColor Yellow
    Write-Host "1. Configurar GitHub CLI: https://cli.github.com/" -ForegroundColor Yellow
    Write-Host "2. Usar Personal Access Token" -ForegroundColor Yellow
    Write-Host "3. Configurar SSH keys" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "Ejecuta manualmente:" -ForegroundColor Cyan
    Write-Host "  git push -u origin main" -ForegroundColor White
    Write-Host ""
}

Write-Host "Script completado." -ForegroundColor Cyan

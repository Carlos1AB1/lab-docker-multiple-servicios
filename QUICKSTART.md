# 🚀 Quick Start Guide

Esta guía te llevará desde cero hasta tener la aplicación corriendo en menos de 5 minutos.

## Prerrequisitos
- ✅ Docker Desktop instalado
- ✅ Git instalado
- ✅ PowerShell (Windows)

## Opción 1: Clonar desde GitHub (Recomendado)

### Paso 1: Clonar el Repositorio
```powershell
cd C:\Users\ByArc\Desktop
git clone https://github.com/Carlos1AB1/lab-docker-multiple-servicios.git
cd lab-docker-multiple-servicios
```

### Paso 2: Configurar Variables de Entorno
```powershell
# Copiar archivo de ejemplo
Copy-Item .env.example .env
```

### Paso 3: Levantar la Aplicación
```powershell
docker-compose up --build -d
```

### Paso 4: Esperar a que Inicie (30-60 segundos)
```powershell
# Ver logs
docker-compose logs -f app
```

### Paso 5: Probar la API
```powershell
# Listar criaturas
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures" | Select-Object -Expand Content
```

¡Listo! 🎉

---

## Opción 2: Configurar Git y Subir (Si eres el creador)

### Paso 1: Navegar al Proyecto
```powershell
cd C:\Users\ByArc\Desktop\Laboratorio
```

### Paso 2: Ejecutar Script de Setup
```powershell
# Ejecutar el script automatizado
.\git-setup.ps1
```

O manualmente:

```powershell
# Inicializar Git
git init
git add .
git commit -m "feat: initial commit"

# Configurar remoto
git remote add origin https://github.com/Carlos1AB1/lab-docker-multiple-servicios.git
git branch -M main
git push -u origin main
```

---

## ⚡ Comandos Rápidos

### Levantar todo
```powershell
docker-compose up -d
```

### Ver logs
```powershell
docker-compose logs -f
```

### Detener todo
```powershell
docker-compose down
```

### Reiniciar desde cero
```powershell
docker-compose down -v
docker-compose up --build
```

### Ver estado
```powershell
docker-compose ps
```

---

## 🧪 Pruebas Rápidas

### Crear una criatura
```powershell
$body = @{
    name = "Smaug"
    type = "DRAGON"
    origin = "Middle-earth"
    powerLevel = 9500
    description = "The mighty dragon"
    isLegendary = $true
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures" `
    -Method POST `
    -ContentType "application/json" `
    -Body $body
```

### Listar todas
```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures" | Select-Object -Expand Content
```

### Ver legendarias
```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures/legendary" | Select-Object -Expand Content
```

---

## 🔧 Troubleshooting Rápido

### Puerto ocupado
```powershell
# Cambiar puerto en docker-compose.yml
# ports:
#   - "8081:8080"  # Usar 8081 en lugar de 8080
```

### MySQL no inicia
```powershell
# Ver logs de MySQL
docker-compose logs mysql

# Reiniciar solo MySQL
docker-compose restart mysql
```

### Aplicación no conecta a BD
```powershell
# Verificar que MySQL esté healthy
docker-compose ps

# Reiniciar aplicación
docker-compose restart app
```

### Limpiar todo y empezar de nuevo
```powershell
docker-compose down -v
docker system prune -a
docker-compose up --build
```

---

## 📱 Herramientas Recomendadas

- **Postman**: Para probar la API (más visual)
- **DBeaver**: Para conectarse a MySQL
- **Docker Desktop**: Para ver contenedores

---

## 🎯 Próximos Pasos

1. ✅ Lee el [README.md](README.md) completo
2. ✅ Revisa los [ejemplos de API](docs/API_EXAMPLES.md)
3. ✅ Consulta el [cheat sheet de comandos](docs/COMMANDS_CHEATSHEET.md)
4. ✅ Toma las capturas de pantalla indicadas
5. ✅ Experimenta con la API

---

## 🆘 ¿Necesitas Ayuda?

- 📖 Lee la documentación completa en [README.md](README.md)
- 🔍 Revisa el [troubleshooting](README.md#-troubleshooting)
- 💻 Consulta los [comandos útiles](docs/COMMANDS_CHEATSHEET.md)

---

**¡Disfruta creando y gestionando criaturas míticas! 🐉✨**

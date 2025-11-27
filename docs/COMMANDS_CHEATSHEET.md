# Comandos Útiles - Cheat Sheet

## Docker Commands

### Gestión de Contenedores
```powershell
# Levantar servicios
docker-compose up -d

# Levantar con rebuild
docker-compose up --build -d

# Ver estado de contenedores
docker-compose ps

# Ver logs
docker-compose logs -f

# Ver logs de un servicio específico
docker-compose logs -f app
docker-compose logs -f mysql

# Detener servicios
docker-compose stop

# Detener y eliminar contenedores
docker-compose down

# Detener y eliminar todo (incluyendo volúmenes)
docker-compose down -v

# Reiniciar un servicio específico
docker-compose restart app
```

### Gestión de Imágenes
```powershell
# Ver imágenes
docker images

# Eliminar imagen
docker rmi mythical-creatures-app

# Limpiar imágenes sin usar
docker image prune -a
```

### Acceso a Contenedores
```powershell
# Acceder al contenedor de la aplicación
docker exec -it mythical-creatures-app sh

# Acceder al contenedor de MySQL
docker exec -it mythical-creatures-db mysql -u mythical_user -p
```

### Inspección y Debugging
```powershell
# Inspeccionar contenedor
docker inspect mythical-creatures-app

# Ver recursos utilizados
docker stats

# Ver redes
docker network ls

# Ver volúmenes
docker volume ls
```

## Maven Commands (Sin Docker)

```powershell
# Compilar proyecto
mvn clean compile

# Ejecutar tests
mvn test

# Empaquetar aplicación
mvn clean package

# Saltar tests
mvn clean package -DskipTests

# Ejecutar aplicación
mvn spring-boot:run

# Limpiar target
mvn clean
```

## Git Commands

```powershell
# Inicializar repositorio
git init

# Ver estado
git status

# Agregar archivos
git add .
git add <file>

# Commit
git commit -m "mensaje"

# Ver historial
git log
git log --oneline

# Crear rama
git checkout -b feature/nueva-funcionalidad

# Cambiar de rama
git checkout main

# Merge de rama
git merge feature/nueva-funcionalidad

# Push a remoto
git push origin main

# Pull de remoto
git pull origin main
```

## MySQL Commands (Dentro del contenedor)

```powershell
# Conectar a MySQL
docker exec -it mythical-creatures-db mysql -u mythical_user -p

# Una vez dentro de MySQL:
USE mythical_creatures;

# Ver tablas
SHOW TABLES;

# Ver estructura de tabla
DESCRIBE creatures;

# Ver registros
SELECT * FROM creatures;

# Contar registros
SELECT COUNT(*) FROM creatures;

# Ver por tipo
SELECT * FROM creatures WHERE type = 'DRAGON';

# Ver legendarias
SELECT * FROM creatures WHERE is_legendary = true;
```

## API Testing con PowerShell

```powershell
# GET - Obtener todas las criaturas
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures" | Select-Object -Expand Content

# POST - Crear criatura
$body = @{
    name = "Test Dragon"
    type = "DRAGON"
    origin = "Test"
    powerLevel = 5000
    description = "Test creature"
    isLegendary = $true
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures" `
    -Method POST `
    -ContentType "application/json" `
    -Body $body

# GET - Por ID
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures/1" | Select-Object -Expand Content

# DELETE - Eliminar
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures/1" -Method DELETE
```

## API Testing con curl (Git Bash)

```bash
# GET - Obtener todas
curl -X GET http://localhost:8080/api/v1/creatures

# POST - Crear
curl -X POST http://localhost:8080/api/v1/creatures \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Dragon",
    "type": "DRAGON",
    "origin": "Test",
    "powerLevel": 5000,
    "description": "Test creature",
    "isLegendary": true
  }'

# PUT - Actualizar
curl -X PUT http://localhost:8080/api/v1/creatures/1 \
  -H "Content-Type: application/json" \
  -d '{
    "powerLevel": 6000
  }'

# DELETE - Eliminar
curl -X DELETE http://localhost:8080/api/v1/creatures/1
```

## Troubleshooting

```powershell
# Ver logs de errores
docker-compose logs --tail=100 app

# Reiniciar desde cero
docker-compose down -v
docker system prune -a
docker-compose up --build

# Verificar conectividad a MySQL
docker exec -it mythical-creatures-app ping mysql

# Verificar variables de entorno
docker exec mythical-creatures-app env

# Verificar espacio en disco
docker system df

# Limpiar todo Docker
docker system prune -a --volumes
```

## Health Checks

```powershell
# Verificar salud de la aplicación
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures"

# Verificar MySQL
docker exec mythical-creatures-db mysqladmin ping -h localhost -u root -proot_secret
```

## Backup y Restore

```powershell
# Backup de la base de datos
docker exec mythical-creatures-db mysqldump -u root -proot_secret mythical_creatures > backup.sql

# Restore de la base de datos
Get-Content backup.sql | docker exec -i mythical-creatures-db mysql -u root -proot_secret mythical_creatures
```

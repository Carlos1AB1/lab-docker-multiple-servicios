# 🗄️ Guía de Acceso a la Base de Datos MySQL

Esta guía te muestra **3 formas diferentes** de visualizar y administrar la base de datos MySQL dockerizada.

---

## 📊 Opción 1: Desde la Terminal (Más Rápido)

### Ver todas las tablas
```powershell
docker exec mythical-creatures-db mysql -u mythical_user -pmythical_password mythical_creatures -e "SHOW TABLES;"
```

### Ver todos los registros
```powershell
docker exec mythical-creatures-db mysql -u mythical_user -pmythical_password mythical_creatures -e "SELECT * FROM creatures;"
```

### Consulta específica
```powershell
docker exec mythical-creatures-db mysql -u mythical_user -pmythical_password mythical_creatures -e "SELECT id, name, type, power_level FROM creatures WHERE is_legendary = true;"
```

### Conectarse de forma interactiva
```powershell
# Entrar al contenedor
docker exec -it mythical-creatures-db mysql -u mythical_user -pmythical_password mythical_creatures

# Una vez dentro, puedes ejecutar queries:
# mysql> SHOW TABLES;
# mysql> SELECT * FROM creatures;
# mysql> DESCRIBE creatures;
# mysql> exit;
```

---

## 🖥️ Opción 2: MySQL Workbench (Interfaz Gráfica)

### Instalación
1. Descarga MySQL Workbench: https://dev.mysql.com/downloads/workbench/
2. Instala el programa

### Configuración de Conexión

**[📸 CAPTURA 15: Configuración de conexión en MySQL Workbench]**

Crea una nueva conexión con estos datos:

```
Connection Name: Mythical Creatures Docker
Connection Method: Standard (TCP/IP)
Hostname: localhost
Port: 3307                    ← IMPORTANTE: Puerto 3307, no 3306
Username: mythical_user
Password: mythical_password
Default Schema: mythical_creatures
```

### Pasos:
1. Abre MySQL Workbench
2. Click en el **+** junto a "MySQL Connections"
3. Ingresa los datos de arriba
4. Click en "Test Connection"
5. Si todo está bien, click en "OK"
6. Doble click en la conexión para conectarte

**[📸 CAPTURA 16: Vista de la base de datos en MySQL Workbench]**

### Consultas útiles en Workbench:
```sql
-- Ver todas las criaturas
SELECT * FROM creatures;

-- Ver solo legendarias
SELECT * FROM creatures WHERE is_legendary = true;

-- Ordenar por poder
SELECT name, type, power_level 
FROM creatures 
ORDER BY power_level DESC;

-- Contar por tipo
SELECT type, COUNT(*) as cantidad 
FROM creatures 
GROUP BY type;
```

---

## 🐘 Opción 3: DBeaver (Multiplataforma y Gratuito)

### Instalación
1. Descarga DBeaver Community: https://dbeaver.io/download/
2. Instala el programa (es gratuito y open source)

### Configuración de Conexión

**[📸 CAPTURA 17: Configuración de conexión en DBeaver]**

1. Abre DBeaver
2. Click en **Database** → **New Database Connection**
3. Selecciona **MySQL**
4. Ingresa los datos:

```
Server Host: localhost
Port: 3307                    ← IMPORTANTE: Puerto 3307
Database: mythical_creatures
Username: mythical_user
Password: mythical_password
```

5. Click en "Test Connection"
6. Si pide descargar drivers, acepta
7. Click en "Finish"

**[📸 CAPTURA 18: Vista de datos en DBeaver]**

### Ventajas de DBeaver:
- ✅ Interfaz más moderna que MySQL Workbench
- ✅ Soporta múltiples bases de datos (PostgreSQL, MongoDB, etc.)
- ✅ Editor SQL con autocompletado
- ✅ Visualización de datos en tablas
- ✅ Exportar datos a CSV, JSON, Excel, etc.
- ✅ Generación automática de diagramas ER

---

## 🐳 Opción 4: Adminer (Web, Sin Instalación)

### Levantar Adminer con Docker

Agrega este servicio a tu `docker-compose.yml` (opcional):

```yaml
  adminer:
    image: adminer
    container_name: mythical-creatures-adminer
    restart: unless-stopped
    ports:
      - "8081:8080"
    networks:
      - mythical-network
    depends_on:
      - mysql
```

Luego ejecuta:
```powershell
docker-compose up -d adminer
```

### Acceso:
1. Abre tu navegador
2. Ve a: http://localhost:8081
3. Ingresa credenciales:
   - **System**: MySQL
   - **Server**: mysql
   - **Username**: mythical_user
   - **Password**: mythical_password
   - **Database**: mythical_creatures

**[📸 CAPTURA 19: Adminer en el navegador]**

---

## 📝 Comandos SQL Útiles

### Ver estructura de la tabla
```sql
DESCRIBE creatures;
SHOW CREATE TABLE creatures;
```

### Estadísticas
```sql
-- Total de criaturas
SELECT COUNT(*) as total FROM creatures;

-- Criaturas por tipo
SELECT type, COUNT(*) as cantidad 
FROM creatures 
GROUP BY type;

-- Criatura más poderosa
SELECT name, power_level 
FROM creatures 
ORDER BY power_level DESC 
LIMIT 1;

-- Promedio de poder
SELECT AVG(power_level) as promedio_poder 
FROM creatures;
```

### Insertar datos de prueba
```sql
INSERT INTO creatures (name, type, origin, power_level, description, is_legendary, created_at, updated_at)
VALUES 
  ('Cerberus', 'CERBERUS', 'Greek Mythology', 7500, 'Three-headed guardian of the Underworld', true, NOW(), NOW()),
  ('Thunderbird', 'GRIFFIN', 'Native American', 6800, 'Legendary bird that creates storms', true, NOW(), NOW());
```

### Actualizar datos
```sql
UPDATE creatures 
SET power_level = 10000 
WHERE name = 'Smaug';
```

### Eliminar datos
```sql
DELETE FROM creatures 
WHERE id = 3;
```

---

## 🔒 Información de Conexión

### Datos de Conexión Docker
```
Host: localhost
Puerto: 3307 (mapeado desde 3306 del contenedor)
Usuario: mythical_user
Contraseña: mythical_password
Base de datos: mythical_creatures
```

### Desde otro contenedor Docker
```
Host: mysql (nombre del servicio)
Puerto: 3306 (puerto interno)
Usuario: mythical_user
Contraseña: mythical_password
Base de datos: mythical_creatures
```

---

## 🎯 Recomendaciones

### Para el Laboratorio:
1. **Terminal**: Rápido para verificaciones
2. **MySQL Workbench o DBeaver**: Para capturas profesionales
3. **Adminer**: Si quieres algo web sin instalación

### Para Capturas:
- Usa **MySQL Workbench** o **DBeaver** por su interfaz más visual
- Muestra la estructura de la tabla
- Muestra los datos con un SELECT *
- Ejecuta algunas consultas avanzadas

---

## 🐛 Troubleshooting

### No puedo conectarme desde Workbench/DBeaver

**Error**: "Cannot connect to database"

**Solución 1**: Verifica que el puerto sea **3307** (no 3306)
```powershell
docker-compose ps
```

**Solución 2**: Verifica que el contenedor esté corriendo
```powershell
docker ps | findstr mysql
```

**Solución 3**: Verifica las credenciales en el `.env`

### Error de autenticación

**Error**: "Access denied for user"

**Solución**: Usa las credenciales correctas:
- Usuario: `mythical_user`
- Contraseña: `mythical_password`
- Base de datos: `mythical_creatures`

### El contenedor no inicia

```powershell
# Ver logs de MySQL
docker-compose logs mysql

# Reiniciar desde cero
docker-compose down -v
docker-compose up -d
```

---

## 📸 Capturas Sugeridas para el Laboratorio

1. **Conexión exitosa** en MySQL Workbench/DBeaver
2. **Lista de tablas** (SHOW TABLES)
3. **Estructura de la tabla** (DESCRIBE creatures)
4. **Datos completos** (SELECT * FROM creatures)
5. **Consulta filtrada** (criaturas legendarias)
6. **Diagrama ER** (si usas DBeaver)

---

**¡Ahora puedes visualizar y administrar tu base de datos dockerizada! 🗄️✨**

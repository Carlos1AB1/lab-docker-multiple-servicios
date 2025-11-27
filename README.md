# 🐉 Sistema de Gestión de Criaturas Míticas

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Docker](https://img.shields.io/badge/Docker-Ready-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

Sistema CRUD completo para la gestión de criaturas míticas, desarrollado con Spring Boot, MySQL y Docker. Este proyecto demuestra la implementación de principios SOLID, arquitectura limpia y mejores prácticas de desarrollo.

## 🔗 Repositorio
**GitHub**: [https://github.com/Carlos1AB1/lab-docker-multiple-servicios.git](https://github.com/Carlos1AB1/lab-docker-multiple-servicios.git)

## 📋 Tabla de Contenidos

- [Características](#-características)
- [Arquitectura](#-arquitectura)
- [Tecnologías](#-tecnologías)
- [Principios SOLID Aplicados](#-principios-solid-aplicados)
- [Requisitos Previos](#-requisitos-previos)
- [Instalación](#-instalación)
- [Configuración](#-configuración)
- [Uso con Docker](#-uso-con-docker)
- [API Endpoints](#-api-endpoints)
- [Ejemplos de Uso](#-ejemplos-de-uso)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Versionamiento](#-versionamiento)
- [Capturas de Pantalla](#-capturas-de-pantalla)

## ✨ Características

- ✅ **CRUD Completo**: Crear, leer, actualizar y eliminar criaturas míticas
- ✅ **API RESTful**: Endpoints bien documentados siguiendo estándares REST
- ✅ **Validación de Datos**: Validación robusta de entrada con Bean Validation
- ✅ **Manejo de Errores**: Sistema centralizado de manejo de excepciones
- ✅ **Base de Datos**: Persistencia con MySQL y JPA/Hibernate
- ✅ **Dockerizado**: Aplicación y base de datos completamente dockerizadas
- ✅ **Filtros Avanzados**: Búsqueda por tipo, poder, origen y más
- ✅ **Principios SOLID**: Código mantenible y escalable
- ✅ **Arquitectura Limpia**: Separación clara de responsabilidades

## 🏗 Arquitectura

El proyecto sigue una arquitectura en capas (Layered Architecture):

```
┌─────────────────────────────────────┐
│   Presentation Layer (REST API)     │
│         Controllers                  │
├─────────────────────────────────────┤
│    Application Layer                 │
│     DTOs & Use Cases                 │
├─────────────────────────────────────┤
│      Domain Layer                    │
│  Entities, Services & Interfaces     │
├─────────────────────────────────────┤
│   Infrastructure Layer               │
│  Repositories & External Services    │
└─────────────────────────────────────┘
```

## 🛠 Tecnologías

- **Java 17**: Lenguaje de programación
- **Spring Boot 3.2.0**: Framework principal
- **Spring Data JPA**: Capa de persistencia
- **MySQL 8.0**: Base de datos relacional
- **Lombok**: Reducción de código boilerplate
- **Maven**: Gestión de dependencias
- **Docker & Docker Compose**: Contenedorización
- **Bean Validation**: Validación de datos

## 🎯 Principios SOLID Aplicados

### Single Responsibility Principle (SRP)
- Cada clase tiene una única responsabilidad
- `CreatureServiceImpl`: Solo lógica de negocio
- `CreatureController`: Solo manejo de HTTP
- `CreatureRepository`: Solo acceso a datos

### Open/Closed Principle (OCP)
- DTOs estables para la API pública
- Extensible mediante herencia e interfaces

### Liskov Substitution Principle (LSP)
- Interfaces bien definidas
- Implementaciones intercambiables

### Interface Segregation Principle (ISP)
- Interfaces específicas y pequeñas
- `CreatureService` contiene solo métodos necesarios

### Dependency Inversion Principle (DIP)
- Dependencias sobre abstracciones
- Inyección de dependencias con Spring

## 📦 Requisitos Previos

Antes de comenzar, asegúrate de tener instalado:

1. **Docker Desktop** (Windows/Mac) o **Docker Engine** (Linux)
   - [Descargar Docker Desktop](https://www.docker.com/products/docker-desktop)
   
2. **Docker Compose** (incluido en Docker Desktop)

3. **Git** (para clonar el repositorio)
   - [Descargar Git](https://git-scm.com/downloads)

### Verificar Instalación

```powershell
# Verificar Docker
docker --version

# Verificar Docker Compose
docker-compose --version
```

**[📸 CAPTURA 1: Verificar versiones de Docker y Docker Compose]**

## 🚀 Instalación

### Paso 1: Clonar el Repositorio

```powershell
cd C:\Users\ByArc\Desktop
git clone https://github.com/Carlos1AB1/lab-docker-multiple-servicios.git
cd lab-docker-multiple-servicios
```

**[📸 CAPTURA 2: Clonar repositorio]**

### Paso 2: Configurar Variables de Entorno

```powershell
# Copiar el archivo de ejemplo
Copy-Item .env.example .env

# Editar .env con tus valores (opcional)
notepad .env
```

**[📸 CAPTURA 3: Archivo .env configurado]**

## ⚙ Configuración

### Variables de Entorno

El archivo `.env` contiene las siguientes configuraciones:

```properties
# Configuración de Base de Datos
DB_ROOT_PASSWORD=root_secret
DB_NAME=mythical_creatures
DB_USERNAME=mythical_user
DB_PASSWORD=mythical_password

# Configuración de Aplicación
SERVER_PORT=8080
SPRING_PROFILES_ACTIVE=prod
```

## 🐳 Uso con Docker

### Construir y Levantar los Servicios

```powershell
# Construir y levantar todos los servicios
docker-compose up --build -d
```

**[📸 CAPTURA 4: Construcción de imágenes Docker]**

Este comando:
1. Construye la imagen de Spring Boot
2. Descarga la imagen de MySQL 8.0
3. Crea la red `mythical-network`
4. Levanta ambos contenedores

### Verificar Estado de los Contenedores

```powershell
# Ver contenedores en ejecución
docker-compose ps

# Ver logs de la aplicación
docker-compose logs -f app

# Ver logs de MySQL
docker-compose logs -f mysql
```

**[📸 CAPTURA 5: Contenedores en ejecución]**

### Detener los Servicios

```powershell
# Detener todos los servicios
docker-compose down

# Detener y eliminar volúmenes (borra la base de datos)
docker-compose down -v
```

## 📡 API Endpoints

### Base URL
```
http://localhost:8080/api/v1/creatures
```

### Endpoints Disponibles

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/v1/creatures` | Crear una nueva criatura |
| GET | `/api/v1/creatures` | Obtener todas las criaturas |
| GET | `/api/v1/creatures/{id}` | Obtener una criatura por ID |
| PUT | `/api/v1/creatures/{id}` | Actualizar una criatura |
| DELETE | `/api/v1/creatures/{id}` | Eliminar una criatura |
| GET | `/api/v1/creatures/type/{type}` | Filtrar por tipo |
| GET | `/api/v1/creatures/legendary` | Obtener criaturas legendarias |
| GET | `/api/v1/creatures/power?min=X&max=Y` | Filtrar por rango de poder |
| GET | `/api/v1/creatures/search?origin=X` | Buscar por origen |

### Tipos de Criaturas Disponibles
- `DRAGON` - Dragón
- `PHOENIX` - Fénix
- `UNICORN` - Unicornio
- `GRIFFIN` - Grifo
- `KRAKEN` - Kraken
- `BASILISK` - Basilisco
- `CHIMERA` - Quimera
- `HYDRA` - Hidra
- `CERBERUS` - Cerbero
- `PEGASUS` - Pegaso

## 🧪 Ejemplos de Uso

### 1. Crear una Nueva Criatura

```powershell
# Usando PowerShell
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures" `
  -Method POST `
  -ContentType "application/json" `
  -Body '{
    "name": "Smaug",
    "type": "DRAGON",
    "origin": "Middle-earth",
    "powerLevel": 9500,
    "description": "The mighty dragon who guards the Lonely Mountain",
    "isLegendary": true
  }'
```

**[📸 CAPTURA 6: Crear criatura con Postman o curl]**

### 2. Obtener Todas las Criaturas

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures" -Method GET
```

**[📸 CAPTURA 7: Listar todas las criaturas]**

### 3. Obtener una Criatura por ID

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures/1" -Method GET
```

**[📸 CAPTURA 8: Obtener criatura por ID]**

### 4. Actualizar una Criatura

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures/1" `
  -Method PUT `
  -ContentType "application/json" `
  -Body '{
    "powerLevel": 9800,
    "description": "The most powerful dragon in Middle-earth"
  }'
```

**[📸 CAPTURA 9: Actualizar criatura]**

### 5. Eliminar una Criatura

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures/1" -Method DELETE
```

**[📸 CAPTURA 10: Eliminar criatura]**

### 6. Filtrar Criaturas Legendarias

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures/legendary" -Method GET
```

**[📸 CAPTURA 11: Filtrar criaturas legendarias]**

### 7. Buscar por Rango de Poder

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures/power?min=5000&max=9000" -Method GET
```

**[📸 CAPTURA 12: Buscar por rango de poder]**

### 8. Buscar por Origen

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/v1/creatures/search?origin=Greek" -Method GET
```

**[📸 CAPTURA 13: Buscar por origen]**

## 📁 Estructura del Proyecto

```
Laboratorio/
├── src/
│   └── main/
│       ├── java/com/mythical/creatures/
│       │   ├── MythicalCreaturesApplication.java
│       │   ├── application/
│       │   │   └── dto/
│       │   │       ├── CreateCreatureRequest.java
│       │   │       ├── UpdateCreatureRequest.java
│       │   │       └── CreatureResponse.java
│       │   ├── domain/
│       │   │   ├── model/
│       │   │   │   ├── Creature.java
│       │   │   │   └── CreatureType.java
│       │   │   ├── repository/
│       │   │   │   └── CreatureRepository.java
│       │   │   ├── service/
│       │   │   │   ├── CreatureService.java
│       │   │   │   └── impl/
│       │   │   │       └── CreatureServiceImpl.java
│       │   │   └── exception/
│       │   │       ├── CreatureNotFoundException.java
│       │   │       └── CreatureAlreadyExistsException.java
│       │   └── infrastructure/
│       │       └── rest/
│       │           ├── CreatureController.java
│       │           ├── GlobalExceptionHandler.java
│       │           ├── ErrorResponse.java
│       │           └── ValidationErrorResponse.java
│       └── resources/
│           ├── application.yml
│           └── application-prod.yml
├── docker/
│   └── init.sql
├── Dockerfile
├── docker-compose.yml
├── .dockerignore
├── .gitignore
├── .env.example
├── pom.xml
└── README.md
```

## 🔄 Versionamiento

### Inicializar Repositorio Git

```powershell
# Inicializar repositorio
git init

# Agregar archivos
git add .

# Hacer commit inicial
git commit -m "feat: initial commit - Sistema de gestión de criaturas míticas

- Implementación completa de CRUD
- Aplicación de principios SOLID
- Dockerización de aplicación y BD
- Configuración de Spring Boot y MySQL
- API REST con validaciones
- Manejo centralizado de errores"
```

**[📸 CAPTURA 14: Primer commit de Git]**

### Convenciones de Commits

Este proyecto sigue [Conventional Commits](https://www.conventionalcommits.org/):

- `feat:` Nueva funcionalidad
- `fix:` Corrección de bugs
- `docs:` Cambios en documentación
- `style:` Cambios de formato
- `refactor:` Refactorización de código
- `test:` Añadir o modificar tests
- `chore:` Tareas de mantenimiento

### Crear Ramas

```powershell
# Crear rama para nueva funcionalidad
git checkout -b feature/nueva-funcionalidad

# Crear rama para corrección
git checkout -b fix/correccion-bug
```

## 📊 Modelo de Datos

### Entidad Creature

| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | Long | Identificador único (PK) |
| name | String | Nombre de la criatura |
| type | Enum | Tipo de criatura |
| origin | String | Origen mitológico |
| powerLevel | Integer | Nivel de poder (1-10000) |
| description | String | Descripción |
| isLegendary | Boolean | Si es legendaria |
| createdAt | LocalDateTime | Fecha de creación |
| updatedAt | LocalDateTime | Fecha de actualización |

## 🧩 Buenas Prácticas Implementadas

1. **Separación de Responsabilidades**: Capas bien definidas
2. **DTOs**: Separación entre modelo de dominio y API
3. **Validación**: Bean Validation en DTOs
4. **Manejo de Errores**: GlobalExceptionHandler centralizado
5. **Inyección de Dependencias**: Constructor injection
6. **Logging**: SLF4J para trazabilidad
7. **Docker Multi-stage**: Builds optimizados
8. **Health Checks**: Monitoreo de servicios
9. **Usuario No-Root**: Seguridad en contenedores
10. **Variables de Entorno**: Configuración flexible

## 🐛 Troubleshooting

### El puerto 3306 ya está en uso

```powershell
# Detener MySQL local o cambiar puerto en docker-compose.yml
ports:
  - "3307:3306"  # Cambiar a otro puerto
```

### La aplicación no se conecta a MySQL

```powershell
# Ver logs de la aplicación
docker-compose logs app

# Verificar que MySQL esté saludable
docker-compose ps
```

### Reconstruir desde cero

```powershell
# Eliminar todo y empezar de nuevo
docker-compose down -v
docker-compose up --build
```

## 📸 Capturas de Pantalla

### Ubicaciones donde incluir capturas:

1. **Instalación de Docker**: Verificación de versiones
2. **Clonar Repositorio**: Git clone
3. **Configuración**: Archivo .env
4. **Build Docker**: Construcción de imágenes
5. **Contenedores**: Docker ps
6. **Crear Criatura**: POST request
7. **Listar Criaturas**: GET all
8. **Obtener por ID**: GET by ID
9. **Actualizar**: PUT request
10. **Eliminar**: DELETE request
11. **Filtro Legendarias**: GET legendary
12. **Filtro Poder**: GET power range
13. **Buscar Origen**: GET search
14. **Git Commit**: Primer commit
15. **Base de Datos**: MySQL Workbench/DBeaver

## 📝 Licencia

Este proyecto está bajo la Licencia MIT.

## 👨‍💻 Autor

Desarrollado como parte del laboratorio de Spring Boot y Docker.

---

**¡Disfruta gestionando criaturas míticas! 🐉✨**

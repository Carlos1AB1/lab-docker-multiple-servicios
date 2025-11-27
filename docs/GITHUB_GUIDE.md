# Guía de Subida a GitHub

## Paso 1: Configurar Git (Primera vez)

```powershell
# Configurar tu nombre y email
git config --global user.name "Tu Nombre"
git config --global user.email "tu.email@ejemplo.com"

# Verificar configuración
git config --global --list
```

## Paso 2: Inicializar Repositorio Local

```powershell
# Navegar al directorio del proyecto
cd C:\Users\ByArc\Desktop\Laboratorio

# Inicializar repositorio
git init

# Agregar todos los archivos
git add .

# Hacer el commit inicial
git commit -m "feat: initial commit - Sistema de gestión de criaturas míticas

- Implementación completa de CRUD
- Aplicación de principios SOLID
- Dockerización de aplicación y BD
- Configuración de Spring Boot y MySQL
- API REST con validaciones
- Manejo centralizado de errores
- Documentación completa"
```

## Paso 3: Conectar con GitHub

```powershell
# Agregar el repositorio remoto
git remote add origin https://github.com/Carlos1AB1/lab-docker-multiple-servicios.git

# Verificar que se agregó correctamente
git remote -v
```

## Paso 4: Subir el Código

```powershell
# Cambiar el nombre de la rama principal (si es necesario)
git branch -M main

# Subir el código al repositorio remoto
git push -u origin main
```

**[📸 CAPTURA: Primera subida a GitHub]**

## Paso 5: Verificar en GitHub

1. Visita: https://github.com/Carlos1AB1/lab-docker-multiple-servicios
2. Verifica que todos los archivos estén presentes
3. Comprueba que el README.md se visualice correctamente

## Comandos Útiles para el Futuro

```powershell
# Ver estado de archivos
git status

# Agregar archivos modificados
git add .

# Hacer commit con mensaje descriptivo
git commit -m "tipo: descripción breve"

# Subir cambios
git push origin main

# Ver historial de commits
git log --oneline

# Crear una nueva rama
git checkout -b feature/nueva-funcionalidad

# Cambiar de rama
git checkout main

# Merge de rama
git merge feature/nueva-funcionalidad
```

## Tipos de Commits (Conventional Commits)

- `feat:` Nueva funcionalidad
- `fix:` Corrección de bugs
- `docs:` Cambios en documentación
- `style:` Cambios de formato (no afectan el código)
- `refactor:` Refactorización de código
- `test:` Añadir o modificar tests
- `chore:` Tareas de mantenimiento
- `perf:` Mejoras de rendimiento

## Ejemplo de Flujo de Trabajo

```powershell
# 1. Hacer cambios en el código
# ... editar archivos ...

# 2. Ver qué cambió
git status
git diff

# 3. Agregar cambios
git add .

# 4. Hacer commit
git commit -m "feat: agregar endpoint para exportar criaturas"

# 5. Subir a GitHub
git push origin main
```

## Troubleshooting

### Error: "remote origin already exists"
```powershell
# Eliminar el remoto existente
git remote remove origin

# Agregar nuevamente
git remote add origin https://github.com/Carlos1AB1/lab-docker-multiple-servicios.git
```

### Error: "failed to push some refs"
```powershell
# Traer cambios del remoto primero
git pull origin main --rebase

# Luego subir
git push origin main
```

### Olvidé agregar el .gitignore
```powershell
# Eliminar archivos del cache
git rm -r --cached .

# Agregar todo nuevamente
git add .

# Commit
git commit -m "chore: update .gitignore"

# Push
git push origin main
```

## Protección de Información Sensible

⚠️ **IMPORTANTE**: Nunca subas:
- Archivos `.env` con contraseñas reales
- Archivos de configuración con credenciales
- Archivos binarios grandes (JARs, WARs)
- Directorios `target/` o `node_modules/`

El `.gitignore` ya está configurado para proteger estos archivos.

## Buenas Prácticas

✅ **Hacer commits frecuentes** con mensajes descriptivos
✅ **Usar ramas** para nuevas funcionalidades
✅ **Revisar cambios** antes de hacer commit
✅ **Mantener el README actualizado**
✅ **Usar .gitignore** adecuadamente
✅ **Seguir Conventional Commits**

## Recursos Adicionales

- [Git Documentation](https://git-scm.com/doc)
- [GitHub Guides](https://guides.github.com/)
- [Conventional Commits](https://www.conventionalcommits.org/)
- [Git Cheat Sheet](https://education.github.com/git-cheat-sheet-education.pdf)

# Guía de Pruebas - Postman Collection

Este archivo contiene ejemplos de peticiones para probar la API con Postman o Insomnia.

## Configuración
Base URL: `http://localhost:8080/api/v1/creatures`

---

## 1. Crear Criatura - Dragón
**POST** `/api/v1/creatures`

```json
{
  "name": "Smaug",
  "type": "DRAGON",
  "origin": "Middle-earth",
  "powerLevel": 9500,
  "description": "The mighty dragon who guards the Lonely Mountain",
  "isLegendary": true
}
```

---

## 2. Crear Criatura - Fénix
**POST** `/api/v1/creatures`

```json
{
  "name": "Fawkes",
  "type": "PHOENIX",
  "origin": "Ancient Egypt",
  "powerLevel": 7800,
  "description": "Dumbledore's loyal phoenix companion",
  "isLegendary": true
}
```

---

## 3. Crear Criatura - Pegaso
**POST** `/api/v1/creatures`

```json
{
  "name": "Black Pegasus",
  "type": "PEGASUS",
  "origin": "Greek Mythology",
  "powerLevel": 6200,
  "description": "A rare dark-winged pegasus",
  "isLegendary": false
}
```

---

## 4. Crear Criatura - Kraken
**POST** `/api/v1/creatures`

```json
{
  "name": "Ceto",
  "type": "KRAKEN",
  "origin": "Norse Mythology",
  "powerLevel": 8900,
  "description": "The terror of the deep seas",
  "isLegendary": true
}
```

---

## 5. Obtener Todas las Criaturas
**GET** `/api/v1/creatures`

---

## 6. Obtener Criatura por ID
**GET** `/api/v1/creatures/1`

---

## 7. Actualizar Criatura
**PUT** `/api/v1/creatures/1`

```json
{
  "powerLevel": 9800,
  "description": "The most powerful dragon in Middle-earth - Updated!"
}
```

---

## 8. Filtrar por Tipo - Dragones
**GET** `/api/v1/creatures/type/DRAGON`

---

## 9. Obtener Criaturas Legendarias
**GET** `/api/v1/creatures/legendary`

---

## 10. Filtrar por Rango de Poder
**GET** `/api/v1/creatures/power?min=5000&max=9000`

---

## 11. Buscar por Origen
**GET** `/api/v1/creatures/search?origin=Greek`

---

## 12. Eliminar Criatura
**DELETE** `/api/v1/creatures/1`

---

## Respuestas Esperadas

### Exitosa (200 OK)
```json
{
  "id": 1,
  "name": "Smaug",
  "type": "DRAGON",
  "origin": "Middle-earth",
  "powerLevel": 9500,
  "description": "The mighty dragon who guards the Lonely Mountain",
  "isLegendary": true,
  "createdAt": "2025-11-27T10:30:00",
  "updatedAt": "2025-11-27T10:30:00"
}
```

### Error de Validación (400 Bad Request)
```json
{
  "timestamp": "2025-11-27T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Invalid input data",
  "validationErrors": {
    "name": "Name is required",
    "powerLevel": "Power level must be at least 1"
  }
}
```

### No Encontrado (404 Not Found)
```json
{
  "timestamp": "2025-11-27T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Creature not found with ID: 999"
}
```

### Conflicto (409 Conflict)
```json
{
  "timestamp": "2025-11-27T10:30:00",
  "status": 409,
  "error": "Conflict",
  "message": "Creature with name 'Smaug' already exists"
}
```

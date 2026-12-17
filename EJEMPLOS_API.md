# 📡 Ejemplos de Uso de la API REST

Este documento contiene ejemplos prácticos para interactuar con la API del Sistema de Gestión de Biblioteca.

---

## 🚀 Requisitos Previos

- Aplicación ejecutándose en http://localhost:8080
- Cliente HTTP (Postman, cURL, o similar)

---

## 📚 Ejemplos de Libros

### 1. Registrar un libro

**Request:**
```http
POST http://localhost:8080/api/libros
Content-Type: application/json

{
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "978-0-13-235088-4",
  "editorial": "Prentice Hall",
  "anioPublicacion": 2008
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "978-0-13-235088-4",
  "editorial": "Prentice Hall",
  "anioPublicacion": 2008,
  "disponible": true
}
```

### 2. Obtener todos los libros

**Request:**
```http
GET http://localhost:8080/api/libros
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "titulo": "Clean Code",
    "autor": "Robert C. Martin",
    "isbn": "978-0-13-235088-4",
    "editorial": "Prentice Hall",
    "anioPublicacion": 2008,
    "disponible": true
  },
  {
    "id": 2,
    "titulo": "Effective Java",
    "autor": "Joshua Bloch",
    "isbn": "978-0-13-468599-1",
    "editorial": "Addison-Wesley",
    "anioPublicacion": 2017,
    "disponible": false
  }
]
```

### 3. Obtener un libro por ID

**Request:**
```http
GET http://localhost:8080/api/libros/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "978-0-13-235088-4",
  "editorial": "Prentice Hall",
  "anioPublicacion": 2008,
  "disponible": true
}
```

### 4. Buscar libros por título

**Request:**
```http
GET http://localhost:8080/api/libros/buscar?titulo=clean
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "titulo": "Clean Code",
    "autor": "Robert C. Martin",
    "isbn": "978-0-13-235088-4",
    "editorial": "Prentice Hall",
    "anioPublicacion": 2008,
    "disponible": true
  }
]
```

### 5. Buscar libros por autor

**Request:**
```http
GET http://localhost:8080/api/libros/buscar/autor?autor=martin
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "titulo": "Clean Code",
    "autor": "Robert C. Martin",
    "isbn": "978-0-13-235088-4",
    "editorial": "Prentice Hall",
    "anioPublicacion": 2008,
    "disponible": true
  }
]
```

### 6. Actualizar un libro

**Request:**
```http
PUT http://localhost:8080/api/libros/1
Content-Type: application/json

{
  "titulo": "Clean Code - Segunda Edición",
  "autor": "Robert C. Martin",
  "isbn": "978-0-13-235088-4",
  "editorial": "Prentice Hall",
  "anioPublicacion": 2020
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "titulo": "Clean Code - Segunda Edición",
  "autor": "Robert C. Martin",
  "isbn": "978-0-13-235088-4",
  "editorial": "Prentice Hall",
  "anioPublicacion": 2020,
  "disponible": true
}
```

### 7. Eliminar un libro

**Request:**
```http
DELETE http://localhost:8080/api/libros/1
```

**Response (204 No Content):**
```
(Sin contenido)
```

### 8. Intentar eliminar un libro con préstamos activos (error)

**Request:**
```http
DELETE http://localhost:8080/api/libros/2
```

**Response (400 Bad Request):**
```json
{
  "status": 400,
  "error": "Bad Request",
  "mensaje": "No se puede eliminar el libro 'Effective Java' porque tiene préstamos activos",
  "timestamp": "2026-12-16T20:00:00",
  "detalles": null
}
```

---

## 👥 Ejemplos de Usuarios

### 1. Registrar un usuario

**Request:**
```http
POST http://localhost:8080/api/usuarios
Content-Type: application/json

{
  "nombre": "Juan",
  "apellido": "Pérez",
  "correo": "juan.perez@example.com"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "nombre": "Juan",
  "apellido": "Pérez",
  "correo": "juan.perez@example.com",
  "fechaRegistro": "2026-12-16"
}
```

### 2. Obtener todos los usuarios

**Request:**
```http
GET http://localhost:8080/api/usuarios
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "nombre": "Juan",
    "apellido": "Pérez",
    "correo": "juan.perez@example.com",
    "fechaRegistro": "2026-12-16"
  },
  {
    "id": 2,
    "nombre": "María",
    "apellido": "González",
    "correo": "maria.gonzalez@example.com",
    "fechaRegistro": "2026-12-15"
  }
]
```

### 3. Obtener un usuario por ID

**Request:**
```http
GET http://localhost:8080/api/usuarios/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "nombre": "Juan",
  "apellido": "Pérez",
  "correo": "juan.perez@example.com",
  "fechaRegistro": "2026-12-16"
}
```

### 4. Actualizar un usuario

**Request:**
```http
PUT http://localhost:8080/api/usuarios/1
Content-Type: application/json

{
  "nombre": "Juan Carlos",
  "apellido": "Pérez",
  "correo": "juancarlos.perez@example.com"
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "nombre": "Juan Carlos",
  "apellido": "Pérez",
  "correo": "juancarlos.perez@example.com",
  "fechaRegistro": "2026-12-16"
}
```

### 5. Intentar registrar usuario con correo duplicado (error)

**Request:**
```http
POST http://localhost:8080/api/usuarios
Content-Type: application/json

{
  "nombre": "Pedro",
  "apellido": "López",
  "correo": "juan.perez@example.com"
}
```

**Response (409 Conflict):**
```json
{
  "status": 409,
  "error": "Conflict",
  "mensaje": "Ya existe un usuario con el correo: juan.perez@example.com",
  "timestamp": "2026-12-16T20:05:00",
  "detalles": null
}
```

### 6. Intentar registrar usuario con correo inválido (error)

**Request:**
```http
POST http://localhost:8080/api/usuarios
Content-Type: application/json

{
  "nombre": "Pedro",
  "apellido": "López",
  "correo": "correo-invalido"
}
```

**Response (400 Bad Request):**
```json
{
  "status": 400,
  "error": "Validation Error",
  "mensaje": "Error de validación en los campos enviados",
  "timestamp": "2026-12-16T20:06:00",
  "detalles": [
    "correo: El correo debe tener un formato válido"
  ]
}
```

---

## 📖 Ejemplos de Préstamos

### 1. Registrar un préstamo

**Request:**
```http
POST http://localhost:8080/api/prestamos
Content-Type: application/json

{
  "libroId": 1,
  "usuarioId": 1,
  "fechaDevolucionPrevista": "2026-12-30"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "libroId": 1,
  "libroTitulo": "Clean Code",
  "usuarioId": 1,
  "usuarioNombreCompleto": "Juan Pérez",
  "fechaPrestamo": "2026-12-16",
  "fechaDevolucionPrevista": "2026-12-30",
  "fechaDevolucionReal": null,
  "estado": "ACTIVO"
}
```

### 2. Obtener todos los préstamos

**Request:**
```http
GET http://localhost:8080/api/prestamos
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "libroId": 1,
    "libroTitulo": "Clean Code",
    "usuarioId": 1,
    "usuarioNombreCompleto": "Juan Pérez",
    "fechaPrestamo": "2026-12-16",
    "fechaDevolucionPrevista": "2026-12-30",
    "fechaDevolucionReal": null,
    "estado": "ACTIVO"
  },
  {
    "id": 2,
    "libroId": 2,
    "libroTitulo": "Effective Java",
    "usuarioId": 2,
    "usuarioNombreCompleto": "María González",
    "fechaPrestamo": "2026-12-10",
    "fechaDevolucionPrevista": "2026-12-24",
    "fechaDevolucionReal": "2026-12-15",
    "estado": "DEVUELTO"
  }
]
```

### 3. Obtener un préstamo por ID

**Request:**
```http
GET http://localhost:8080/api/prestamos/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "libroId": 1,
  "libroTitulo": "Clean Code",
  "usuarioId": 1,
  "usuarioNombreCompleto": "Juan Pérez",
  "fechaPrestamo": "2026-12-16",
  "fechaDevolucionPrevista": "2026-12-30",
  "fechaDevolucionReal": null,
  "estado": "ACTIVO"
}
```

### 4. Obtener préstamos activos

**Request:**
```http
GET http://localhost:8080/api/prestamos/activos
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "libroId": 1,
    "libroTitulo": "Clean Code",
    "usuarioId": 1,
    "usuarioNombreCompleto": "Juan Pérez",
    "fechaPrestamo": "2026-12-16",
    "fechaDevolucionPrevista": "2026-12-30",
    "fechaDevolucionReal": null,
    "estado": "ACTIVO"
  }
]
```

### 5. Obtener préstamos de un usuario

**Request:**
```http
GET http://localhost:8080/api/prestamos/usuario/1
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "libroId": 1,
    "libroTitulo": "Clean Code",
    "usuarioId": 1,
    "usuarioNombreCompleto": "Juan Pérez",
    "fechaPrestamo": "2026-12-16",
    "fechaDevolucionPrevista": "2026-12-30",
    "fechaDevolucionReal": null,
    "estado": "ACTIVO"
  },
  {
    "id": 3,
    "libroId": 3,
    "libroTitulo": "Design Patterns",
    "usuarioId": 1,
    "usuarioNombreCompleto": "Juan Pérez",
    "fechaPrestamo": "2026-12-01",
    "fechaDevolucionPrevista": "2026-12-15",
    "fechaDevolucionReal": "2026-12-14",
    "estado": "DEVUELTO"
  }
]
```

### 6. Registrar devolución de un préstamo

**Request:**
```http
PUT http://localhost:8080/api/prestamos/1/devolucion
```

**Response (200 OK):**
```json
{
  "id": 1,
  "libroId": 1,
  "libroTitulo": "Clean Code",
  "usuarioId": 1,
  "usuarioNombreCompleto": "Juan Pérez",
  "fechaPrestamo": "2026-12-16",
  "fechaDevolucionPrevista": "2026-12-30",
  "fechaDevolucionReal": "2026-12-16",
  "estado": "DEVUELTO"
}
```

### 7. Intentar prestar un libro no disponible (error)

**Request:**
```http
POST http://localhost:8080/api/prestamos
Content-Type: application/json

{
  "libroId": 2,
  "usuarioId": 1,
  "fechaDevolucionPrevista": "2026-12-30"
}
```

**Response (409 Conflict):**
```json
{
  "status": 409,
  "error": "Conflict",
  "mensaje": "El libro con id 2 no está disponible para préstamo",
  "timestamp": "2026-12-16T20:10:00",
  "detalles": null
}
```

### 8. Intentar devolver un préstamo ya devuelto (error)

**Request:**
```http
PUT http://localhost:8080/api/prestamos/2/devolucion
```

**Response (400 Bad Request):**
```json
{
  "status": 400,
  "error": "Bad Request",
  "mensaje": "El préstamo con id 2 ya fue devuelto anteriormente",
  "timestamp": "2026-12-16T20:11:00",
  "detalles": null
}
```

---

## 🧪 Ejemplos con cURL

### Registrar un libro
```bash
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Clean Code",
    "autor": "Robert C. Martin",
    "isbn": "978-0-13-235088-4",
    "editorial": "Prentice Hall",
    "anioPublicacion": 2008
  }'
```

### Obtener todos los libros
```bash
curl -X GET http://localhost:8080/api/libros
```

### Registrar un usuario
```bash
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan",
    "apellido": "Pérez",
    "correo": "juan.perez@example.com"
  }'
```

### Registrar un préstamo
```bash
curl -X POST http://localhost:8080/api/prestamos \
  -H "Content-Type: application/json" \
  -d '{
    "libroId": 1,
    "usuarioId": 1,
    "fechaDevolucionPrevista": "2026-12-30"
  }'
```

### Registrar devolución
```bash
curl -X PUT http://localhost:8080/api/prestamos/1/devolucion
```

---

## 🔍 Escenarios de Prueba Completos

### Escenario 1: Flujo completo de préstamo

```bash
# 1. Registrar un libro
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Clean Code","autor":"Robert C. Martin","isbn":"978-0-13-235088-4","editorial":"Prentice Hall","anioPublicacion":2008}'

# 2. Registrar un usuario
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Juan","apellido":"Pérez","correo":"juan.perez@example.com"}'

# 3. Registrar préstamo
curl -X POST http://localhost:8080/api/prestamos \
  -H "Content-Type: application/json" \
  -d '{"libroId":1,"usuarioId":1,"fechaDevolucionPrevista":"2026-12-30"}'

# 4. Verificar que el libro ya no está disponible
curl -X GET http://localhost:8080/api/libros/1

# 5. Consultar préstamos activos
curl -X GET http://localhost:8080/api/prestamos/activos

# 6. Registrar devolución
curl -X PUT http://localhost:8080/api/prestamos/1/devolucion

# 7. Verificar que el libro está disponible nuevamente
curl -X GET http://localhost:8080/api/libros/1
```

### Escenario 2: Validación de reglas de negocio

```bash
# 1. Intentar crear libro sin título (debe fallar)
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{"autor":"Test","isbn":"123"}'

# 2. Crear libro válido
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Test","autor":"Test","isbn":"978-1-23-456789-0"}'

# 3. Intentar crear otro libro con el mismo ISBN (debe fallar)
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Test 2","autor":"Test","isbn":"978-1-23-456789-0"}'

# 4. Crear usuario
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Test","apellido":"User","correo":"test@example.com"}'

# 5. Registrar préstamo
curl -X POST http://localhost:8080/api/prestamos \
  -H "Content-Type: application/json" \
  -d '{"libroId":1,"usuarioId":1,"fechaDevolucionPrevista":"2026-12-30"}'

# 6. Intentar prestar el mismo libro (debe fallar)
curl -X POST http://localhost:8080/api/prestamos \
  -H "Content-Type: application/json" \
  -d '{"libroId":1,"usuarioId":1,"fechaDevolucionPrevista":"2026-12-30"}'

# 7. Intentar eliminar libro con préstamo activo (debe fallar)
curl -X DELETE http://localhost:8080/api/libros/1
```

---

## 📊 Códigos de Estado HTTP

| Código | Descripción | Cuándo se devuelve |
|--------|-------------|-------------------|
| 200 | OK | Operación exitosa (GET, PUT) |
| 201 | Created | Recurso creado (POST) |
| 204 | No Content | Eliminación exitosa (DELETE) |
| 400 | Bad Request | Error de validación |
| 404 | Not Found | Recurso no encontrado |
| 409 | Conflict | Conflicto (ISBN/correo duplicado, libro no disponible) |
| 500 | Internal Server Error | Error del servidor |

---

¡API lista para usar! 🚀

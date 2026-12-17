# 📚 Sistema de Gestión de Biblioteca

API REST desarrollada con **Java 17**, **Spring Boot 3.4.0** y **Maven** para la gestión integral de una biblioteca: libros, usuarios y préstamos.

---

## 🚀 Inicio Rápido

### Requisitos
- Java 17 o superior
- Maven 3.6+

### Ejecutar el proyecto

```bash
# Clonar o descargar el proyecto
cd biblioteca

# Compilar
.\mvnw.cmd clean compile

# Ejecutar pruebas
.\mvnw.cmd test

# Iniciar la aplicación
.\mvnw.cmd spring-boot:run
```

La aplicación estará disponible en **http://localhost:8080**

---

## 📡 Endpoints de la API

### 📚 Libros

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/libros` | Lista todos los libros |
| GET | `/api/libros/{id}` | Obtiene un libro por ID |
| POST | `/api/libros` | Registra un nuevo libro |
| PUT | `/api/libros/{id}` | Actualiza un libro |
| DELETE | `/api/libros/{id}` | Elimina un libro |
| GET | `/api/libros/buscar?titulo=...` | Busca por título |
| GET | `/api/libros/buscar/autor?autor=...` | Busca por autor |

#### Ejemplo: Registrar un libro

```bash
POST /api/libros
Content-Type: application/json

{
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "978-0-13-235088-4",
  "editorial": "Prentice Hall",
  "anioPublicacion": 2008
}
```

**Respuesta (201 Created):**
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

---

### 👥 Usuarios

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/usuarios` | Lista todos los usuarios |
| GET | `/api/usuarios/{id}` | Obtiene un usuario por ID |
| POST | `/api/usuarios` | Registra un nuevo usuario |
| PUT | `/api/usuarios/{id}` | Actualiza un usuario |
| DELETE | `/api/usuarios/{id}` | Elimina un usuario |

#### Ejemplo: Registrar un usuario

```bash
POST /api/usuarios
Content-Type: application/json

{
  "nombre": "Juan",
  "apellido": "Pérez",
  "correo": "juan.perez@example.com"
}
```

**Respuesta (201 Created):**
```json
{
  "id": 1,
  "nombre": "Juan",
  "apellido": "Pérez",
  "correo": "juan.perez@example.com",
  "fechaRegistro": "2026-12-16"
}
```

---

### 📖 Préstamos

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/prestamos` | Lista todos los préstamos |
| GET | `/api/prestamos/{id}` | Obtiene un préstamo por ID |
| GET | `/api/prestamos/activos` | Lista préstamos activos |
| GET | `/api/prestamos/usuario/{id}` | Préstamos de un usuario |
| POST | `/api/prestamos` | Registra un préstamo |
| PUT | `/api/prestamos/{id}/devolucion` | Registra una devolución |

#### Ejemplo: Registrar un préstamo

```bash
POST /api/prestamos
Content-Type: application/json

{
  "libroId": 1,
  "usuarioId": 1,
  "fechaDevolucionPrevista": "2026-12-30"
}
```

**Respuesta (201 Created):**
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

#### Ejemplo: Registrar devolución

```bash
PUT /api/prestamos/1/devolucion
```

**Respuesta (200 OK):**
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

---

## 🔐 Reglas de Negocio

### Libros
- ✅ Título, autor e ISBN son obligatorios
- ✅ ISBN debe ser único
- ✅ No se puede eliminar un libro con préstamos activos

### Usuarios
- ✅ Nombre, apellido y correo son obligatorios
- ✅ El correo debe tener formato válido
- ✅ El correo debe ser único
- ✅ No se puede eliminar un usuario con préstamos activos

### Préstamos
- ✅ No se puede prestar un libro inexistente
- ✅ No se puede prestar a un usuario inexistente
- ✅ No se puede prestar un libro que no esté disponible
- ✅ No se permiten dos préstamos activos del mismo libro
- ✅ Al registrar un préstamo, el libro se marca como no disponible
- ✅ Al registrar una devolución, el libro se marca como disponible
- ✅ No se puede devolver un préstamo dos veces

---

## 🗄️ Base de Datos

### H2 (Desarrollo y Testing)

La aplicación usa H2 en memoria por defecto. Accede a la consola en:

**URL:** http://localhost:8080/h2-console

**Configuración:**
- **JDBC URL:** `jdbc:h2:mem:biblioteca`
- **Usuario:** `sa`
- **Password:** (dejar vacío)

### MySQL (Producción)

Para usar MySQL, configura las siguientes variables de entorno:

```bash
DB_URL=jdbc:mysql://localhost:3306/biblioteca
DB_USERNAME=tu_usuario
DB_PASSWORD=tu_contraseña
```

Y cambia el perfil activo en `application.properties`:
```properties
spring.profiles.active=prod
```

---

## 🧪 Pruebas

El proyecto incluye **38 pruebas** (unitarias e integración):

```bash
# Ejecutar todas las pruebas
.\mvnw.cmd test

# Ejecutar pruebas con reporte
.\mvnw.cmd test -Dtest=LibroServiceTest

# Ver cobertura
.\mvnw.cmd test jacoco:report
```

### Distribución de Pruebas

| Clase de Test | Cantidad | Tipo |
|---------------|----------|------|
| LibroServiceTest | 8 | Unitarias (Mockito) |
| UsuarioServiceTest | 5 | Unitarias (Mockito) |
| PrestamoServiceTest | 7 | Unitarias (Mockito) |
| LibroControllerIntegrationTest | 8 | Integración (MockMvc) |
| UsuarioControllerIntegrationTest | 4 | Integración (MockMvc) |
| PrestamoControllerIntegrationTest | 5 | Integración (MockMvc) |
| BibliotecaApplicationTests | 1 | Contexto Spring |

---

## 🏗️ Arquitectura

```
┌─────────────────┐
│   Controllers   │  ← REST Endpoints (JSON)
└────────┬────────┘
         │
┌────────▼────────┐
│    Services     │  ← Lógica de negocio + validaciones
└────────┬────────┘
         │
┌────────▼────────┐
│  Repositories   │  ← Spring Data JPA
└────────┬────────┘
         │
┌────────▼────────┐
│    Database     │  ← H2 / MySQL
└─────────────────┘
```

### Capas

- **Controllers:** Exponen endpoints REST y delegan a servicios
- **Services:** Implementan reglas de negocio y coordinan repositorios
- **Repositories:** Acceden a la base de datos mediante JPA
- **DTOs:** Objetos de transferencia (Request/Response)
- **Mappers:** Convierten Entities ↔ DTOs
- **Exceptions:** Manejo centralizado de errores

---

## 📦 Tecnologías

- **Java 17**
- **Spring Boot 3.4.0**
- **Spring Data JPA + Hibernate**
- **Bean Validation**
- **H2 Database** (dev/test)
- **MySQL Driver** (producción)
- **JUnit 5 + Mockito** (testing)
- **Maven** (gestión de dependencias)

---

## 📄 Códigos de Respuesta HTTP

| Código | Significado | Cuándo |
|--------|-------------|--------|
| 200 | OK | Operación exitosa (GET, PUT) |
| 201 | Created | Recurso creado (POST) |
| 204 | No Content | Eliminación exitosa (DELETE) |
| 400 | Bad Request | Validación fallida |
| 404 | Not Found | Recurso no encontrado |
| 409 | Conflict | Duplicado (ISBN, correo) o regla de negocio violada |
| 500 | Internal Server Error | Error inesperado |

---

## 🛠️ Configuración Adicional

### Perfiles de Spring

- **dev** (por defecto): H2 en memoria
- **test**: H2 para pruebas
- **prod**: MySQL (requiere variables de entorno)

### Variables de Entorno (Producción)

```bash
# Windows (PowerShell)
$env:DB_URL="jdbc:mysql://localhost:3306/biblioteca"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="password"

# Linux/Mac
export DB_URL=jdbc:mysql://localhost:3306/biblioteca
export DB_USERNAME=root
export DB_PASSWORD=password
```

---

## 📞 Contacto

Para más información sobre el proyecto, consultar la documentación completa en `PROYECTO_COMPLETADO.md`.

---

## 📝 Licencia

Este proyecto es un sistema de ejemplo con fines educativos.

# ✅ SISTEMA DE GESTIÓN DE BIBLIOTECA - PROYECTO COMPLETADO

## 📋 Información del Proyecto

**Nombre:** Sistema de Gestión de Biblioteca  
**Tecnología:** Java 17 + Spring Boot 3.4.0 + Maven  
**Package:** `com.plan.biblioteca`  
**Base de datos:** H2 (desarrollo/test) / MySQL (producción)  

---

## ✅ Estado Final

| Componente | Estado | Detalles |
|------------|--------|----------|
| **Compilación** | ✅ SUCCESS | 35 archivos Java compilados sin errores |
| **Pruebas** | ✅ SUCCESS | 38 tests (0 failures, 0 errors, 0 skipped) |
| **Spring Boot** | ✅ ARRANCA | Puerto 8080, H2 console en /h2-console |
| **Validaciones** | ✅ COMPLETO | Bean Validation en todos los DTOs |
| **Excepciones** | ✅ COMPLETO | Manejo global con @RestControllerAdvice |
| **POO** | ✅ COMPLETO | 4 pilares implementados correctamente |

---

## 📦 Estructura del Proyecto

```
src/main/java/com/plan/biblioteca/
│
├── BibliotecaApplication.java          # Clase principal Spring Boot
│
├── config/
│   └── WebConfig.java                  # Configuración CORS
│
├── controller/                         # Capa REST (3 controladores)
│   ├── LibroController.java
│   ├── UsuarioController.java
│   └── PrestamoController.java
│
├── service/                            # Interfaces de servicio (ABSTRACCIÓN)
│   ├── LibroService.java
│   ├── UsuarioService.java
│   └── PrestamoService.java
│
├── service/impl/                       # Implementaciones (POLIMORFISMO)
│   ├── LibroServiceImpl.java
│   ├── UsuarioServiceImpl.java
│   └── PrestamoServiceImpl.java
│
├── repository/                         # Capa de persistencia JPA
│   ├── LibroRepository.java
│   ├── UsuarioRepository.java
│   └── PrestamoRepository.java
│
├── model/                              # Entidades JPA (HERENCIA + ENCAPSULAMIENTO)
│   ├── EntidadBase.java               # Clase abstracta con ID común
│   ├── Libro.java
│   ├── Usuario.java
│   ├── Prestamo.java
│   └── EstadoPrestamo.java            # Enum: ACTIVO, DEVUELTO
│
├── dto/                                # DTOs (Request/Response)
│   ├── LibroRequestDTO.java
│   ├── LibroResponseDTO.java
│   ├── UsuarioRequestDTO.java
│   ├── UsuarioResponseDTO.java
│   ├── PrestamoRequestDTO.java
│   ├── PrestamoResponseDTO.java
│   └── ErrorResponseDTO.java
│
├── mapper/                             # Conversión Entity ↔ DTO
│   ├── LibroMapper.java
│   ├── UsuarioMapper.java
│   └── PrestamoMapper.java
│
└── exception/                          # Excepciones personalizadas
    ├── RecursoNoEncontradoException.java
    ├── LibroNoDisponibleException.java
    ├── IsbnDuplicadoException.java
    ├── CorreoDuplicadoException.java
    ├── PrestamoInvalidoException.java
    └── GlobalExceptionHandler.java    # @RestControllerAdvice
```

---

## 🎯 Funcionalidades Implementadas

### 📚 Módulo de Libros
- ✅ Registrar libros
- ✅ Consultar todos los libros
- ✅ Consultar libro por ID
- ✅ Actualizar libros
- ✅ Eliminar libros (solo si no tienen préstamos activos)
- ✅ Buscar por título (case-insensitive)
- ✅ Buscar por autor (case-insensitive)
- ✅ Consultar disponibilidad

**Validaciones:**
- Título obligatorio
- Autor obligatorio
- ISBN obligatorio y único
- No eliminar libros con préstamos activos

### 👥 Módulo de Usuarios
- ✅ Registrar usuarios
- ✅ Consultar todos los usuarios
- ✅ Consultar usuario por ID
- ✅ Actualizar usuarios
- ✅ Eliminar usuarios (solo si no tienen préstamos activos)

**Validaciones:**
- Nombre obligatorio
- Apellido obligatorio
- Correo obligatorio, con formato válido y único
- No eliminar usuarios con préstamos activos

### 📖 Módulo de Préstamos
- ✅ Registrar préstamos
- ✅ Consultar todos los préstamos
- ✅ Consultar préstamo por ID
- ✅ Consultar préstamos activos
- ✅ Consultar préstamos por usuario
- ✅ Registrar devoluciones

**Reglas de Negocio:**
- No prestar libros inexistentes
- No prestar a usuarios inexistentes
- No prestar libros no disponibles
- No permitir dos préstamos activos del mismo libro
- Al prestar: marcar libro como no disponible
- Al devolver: marcar libro como disponible
- No permitir devolver un préstamo dos veces
- Estados: ACTIVO / DEVUELTO

---

## 🔗 API REST Endpoints

### Libros
```
GET    /api/libros                      # Lista todos los libros
GET    /api/libros/{id}                 # Obtiene un libro por ID
POST   /api/libros                      # Crea un nuevo libro
PUT    /api/libros/{id}                 # Actualiza un libro
DELETE /api/libros/{id}                 # Elimina un libro
GET    /api/libros/buscar?titulo=...   # Busca por título
GET    /api/libros/buscar/autor?autor=... # Busca por autor
GET    /api/libros/{id}/disponibilidad # Consulta disponibilidad
```

### Usuarios
```
GET    /api/usuarios          # Lista todos los usuarios
GET    /api/usuarios/{id}     # Obtiene un usuario por ID
POST   /api/usuarios          # Crea un nuevo usuario
PUT    /api/usuarios/{id}     # Actualiza un usuario
DELETE /api/usuarios/{id}     # Elimina un usuario
```

### Préstamos
```
GET    /api/prestamos                   # Lista todos los préstamos
GET    /api/prestamos/{id}              # Obtiene un préstamo por ID
GET    /api/prestamos/activos           # Lista préstamos activos
GET    /api/prestamos/usuario/{id}     # Préstamos de un usuario
POST   /api/prestamos                   # Registra un préstamo
PUT    /api/prestamos/{id}/devolucion  # Registra una devolución
```

---

## 🧪 Pruebas Implementadas

### Pruebas Unitarias (Mockito)

**LibroServiceTest (8 tests)**
- ✅ Registrar libro nuevo
- ✅ Lanzar excepción con ISBN duplicado
- ✅ Consultar todos los libros
- ✅ Consultar libro por ID existente
- ✅ Lanzar excepción con ID inexistente
- ✅ Actualizar libro
- ✅ Eliminar libro sin préstamos activos
- ✅ Lanzar excepción al eliminar libro con préstamos activos

**UsuarioServiceTest (5 tests)**
- ✅ Registrar usuario nuevo
- ✅ Lanzar excepción con correo duplicado
- ✅ Lanzar excepción con ID inexistente
- ✅ Eliminar usuario sin préstamos activos
- ✅ Lanzar excepción al eliminar usuario con préstamos activos

**PrestamoServiceTest (7 tests)**
- ✅ Registrar préstamo y marcar libro como no disponible
- ✅ Lanzar excepción si libro no está disponible
- ✅ Lanzar excepción si ya existe préstamo activo del libro
- ✅ Lanzar excepción si libro no existe
- ✅ Registrar devolución y liberar libro
- ✅ Lanzar excepción si préstamo ya fue devuelto
- ✅ Lanzar excepción si préstamo no existe

### Pruebas de Integración (MockMvc)

**LibroControllerIntegrationTest (8 tests)**
- ✅ GET /api/libros retorna 200
- ✅ GET /api/libros/{id} retorna 200 cuando existe
- ✅ GET /api/libros/{id} retorna 404 cuando no existe
- ✅ POST /api/libros retorna 201 con libro creado
- ✅ POST /api/libros retorna 400 con título vacío
- ✅ POST /api/libros retorna 409 con ISBN duplicado
- ✅ PUT /api/libros/{id} retorna 200
- ✅ DELETE /api/libros/{id} retorna 204

**UsuarioControllerIntegrationTest (4 tests)**
- ✅ GET /api/usuarios retorna 200
- ✅ POST /api/usuarios retorna 201
- ✅ POST /api/usuarios retorna 400 con correo inválido
- ✅ POST /api/usuarios retorna 409 con correo duplicado

**PrestamoControllerIntegrationTest (5 tests)**
- ✅ GET /api/prestamos retorna 200
- ✅ GET /api/prestamos/activos retorna 200
- ✅ POST /api/prestamos retorna 201
- ✅ POST /api/prestamos retorna 409 si libro no disponible
- ✅ PUT /api/prestamos/{id}/devolucion retorna 200

**BibliotecaApplicationTests (1 test)**
- ✅ Contexto de Spring Boot carga correctamente

---

## 🎓 Programación Orientada a Objetos

### 1. ABSTRACCIÓN
- **Interfaces de servicio:** `LibroService`, `UsuarioService`, `PrestamoService`
- **Clase abstracta:** `EntidadBase` (encapsula el ID común)
- **Repositories:** JpaRepository abstrae la capa de persistencia

### 2. ENCAPSULAMIENTO
- Atributos `private` en todas las entidades
- Acceso controlado mediante getters/setters
- Validaciones en los setters cuando es necesario
- DTOs ocultan detalles internos de las entidades

### 3. HERENCIA
- `EntidadBase` ← `Libro`, `Usuario`, `Prestamo`
- Todas las entidades heredan el `id` y el método `toString()` abstracto
- Reutilización de código y jerarquía clara

### 4. POLIMORFISMO
- Implementaciones diferentes de las interfaces de servicio
- Método `toString()` sobrescrito en cada entidad
- Manejo polimórfico de excepciones en `GlobalExceptionHandler`
- Referencias por interfaz en los controladores

---

## ⚙️ Configuración

### application.properties
```properties
spring.profiles.active=dev
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jackson.serialization.fail-on-empty-beans=false
```

### application-dev.properties (H2)
```properties
spring.datasource.url=jdbc:h2:mem:biblioteca
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

### application-test.properties (H2 para tests)
```properties
spring.datasource.url=jdbc:h2:mem:biblioteca_test
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.show-sql=false
```

---

## 🚀 Comandos de Ejecución

### Compilar el proyecto
```bash
.\mvnw.cmd clean compile
```

### Ejecutar pruebas
```bash
.\mvnw.cmd test
```

### Ejecutar la aplicación
```bash
.\mvnw.cmd spring-boot:run
```

La aplicación estará disponible en:
- **API REST:** http://localhost:8080/api
- **Consola H2:** http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:biblioteca`
  - Usuario: `sa`
  - Password: (vacío)

---

## 📊 Resumen de Resultados

```
╔═══════════════════════════════════════════════════════════╗
║  RESULTADO FINAL DEL PROYECTO                             ║
╠═══════════════════════════════════════════════════════════╣
║  ✅ Compilación exitosa         (35 archivos Java)        ║
║  ✅ 38 pruebas ejecutadas        (0 fallos, 0 errores)    ║
║  ✅ Spring Boot arranca          (puerto 8080)            ║
║  ✅ H2 Database configurado      (/h2-console)            ║
║  ✅ MySQL Driver incluido        (configuración por env)  ║
║  ✅ Validaciones completas       (Bean Validation)        ║
║  ✅ DTOs implementados           (sin exponer entidades)  ║
║  ✅ Excepciones personalizadas   (manejo global)          ║
║  ✅ POO correctamente aplicado   (4 pilares presentes)    ║
║  ✅ Reglas de negocio cumplidas  (préstamos transacc.)    ║
╚═══════════════════════════════════════════════════════════╝
```

---

## 📝 Notas Técnicas

### Dependencias Maven
- **Spring Boot:** 3.4.0
- **Java:** 17
- **Spring Web:** REST Controllers
- **Spring Data JPA:** Repositorios
- **Hibernate:** ORM
- **Bean Validation:** Validaciones
- **H2 Database:** Base de datos en memoria
- **MySQL Driver:** Producción
- **JUnit 5:** Framework de pruebas
- **Mockito:** Mocks para tests unitarios
- **Spring MockMvc:** Tests de integración

### Relaciones JPA
- **Libro** 1 ↔ N **Prestamo** (`@OneToMany` / `@ManyToOne`)
- **Usuario** 1 ↔ N **Prestamo** (`@OneToMany` / `@ManyToOne`)
- Lazy loading para evitar problemas de rendimiento
- DTOs evitan serialización circular

### Transaccionalidad
- `@Transactional` en servicios de escritura
- Operaciones atómicas en préstamos (libro + préstamo + disponibilidad)
- Rollback automático en caso de error

---

## ✅ PROYECTO ENTREGADO COMPLETO Y FUNCIONAL

**Fecha:** 16 de diciembre de 2026  
**Estado:** ✅ COMPLETADO  
**Verificado:** Compilación + Pruebas + Ejecución

Todos los requisitos solicitados han sido implementados y verificados exitosamente.

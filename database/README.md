# 🗄️ Scripts de Base de Datos

Esta carpeta contiene los scripts SQL necesarios para configurar la base de datos MySQL del Sistema de Gestión de Biblioteca.

---

## 📄 Archivos Disponibles

| Archivo | Descripción |
|---------|-------------|
| **setup_completo.sql** | ⭐ Script todo-en-uno (RECOMENDADO) |
| **crear_base_datos.sql** | Solo crea la BD y las tablas |
| **crear_usuario.sql** | Solo crea el usuario de aplicación |

---

## 🚀 Instalación Rápida (Recomendado)

### Opción 1: Script Todo-en-Uno

```bash
# Conectarse a MySQL como root
mysql -u root -p

# Dentro de MySQL, ejecutar:
source /ruta/completa/setup_completo.sql

# O desde línea de comandos:
mysql -u root -p < setup_completo.sql
```

Este script:
- ✅ Crea la base de datos `biblioteca`
- ✅ Crea las 3 tablas (libros, usuarios, prestamos)
- ✅ Crea el usuario `biblioteca_user`
- ✅ Otorga permisos necesarios
- ✅ Inserta 15 libros de prueba
- ✅ Inserta 10 usuarios de prueba
- ✅ Inserta 10 préstamos de prueba
- ✅ Muestra resumen de la instalación

---

## 🔧 Instalación Paso a Paso

Si prefieres ejecutar los scripts por separado:

### Paso 1: Crear Base de Datos y Tablas

```bash
mysql -u root -p < crear_base_datos.sql
```

### Paso 2: Crear Usuario de Aplicación

```bash
mysql -u root -p < crear_usuario.sql
```

---

## 📊 Estructura de Tablas

### Tabla: libros
```sql
- id (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- titulo (VARCHAR 255, NOT NULL)
- autor (VARCHAR 255, NOT NULL)
- isbn (VARCHAR 20, NOT NULL, UNIQUE)
- editorial (VARCHAR 255)
- anio_publicacion (INT)
- disponible (BOOLEAN, NOT NULL, DEFAULT TRUE)
```

### Tabla: usuarios
```sql
- id (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- nombre (VARCHAR 100, NOT NULL)
- apellido (VARCHAR 100, NOT NULL)
- correo (VARCHAR 150, NOT NULL, UNIQUE)
- fecha_registro (DATE, NOT NULL)
```

### Tabla: prestamos
```sql
- id (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- libro_id (BIGINT, NOT NULL, FK → libros.id)
- usuario_id (BIGINT, NOT NULL, FK → usuarios.id)
- fecha_prestamo (DATE, NOT NULL)
- fecha_devolucion_prevista (DATE, NOT NULL)
- fecha_devolucion_real (DATE, NULL)
- estado (VARCHAR 20, NOT NULL) -- 'ACTIVO' o 'DEVUELTO'
```

---

## 🔐 Credenciales

Después de ejecutar los scripts, tendrás:

| Parámetro | Valor |
|-----------|-------|
| **Host** | localhost |
| **Puerto** | 3306 |
| **Base de datos** | biblioteca |
| **Usuario** | biblioteca_user |
| **Contraseña** | biblioteca_pass_2026 |

---

## ⚙️ Configuración en Spring Boot

### Opción 1: Variables de Entorno (Recomendado)

**Windows (PowerShell):**
```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC"
$env:DB_USERNAME="biblioteca_user"
$env:DB_PASSWORD="biblioteca_pass_2026"
```

**Linux/Mac:**
```bash
export DB_URL="jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC"
export DB_USERNAME="biblioteca_user"
export DB_PASSWORD="biblioteca_pass_2026"
```

### Opción 2: Archivo application-prod.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC
spring.datasource.username=biblioteca_user
spring.datasource.password=biblioteca_pass_2026
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

Luego ejecutar:
```bash
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=prod
```

---

## 🧪 Verificar la Instalación

### 1. Conectarse con el usuario creado

```bash
mysql -u biblioteca_user -p
# Contraseña: biblioteca_pass_2026
```

### 2. Verificar las tablas

```sql
USE biblioteca;
SHOW TABLES;
```

Deberías ver:
```
+----------------------+
| Tables_in_biblioteca |
+----------------------+
| libros               |
| usuarios             |
| prestamos            |
+----------------------+
```

### 3. Verificar datos de prueba

```sql
-- Ver libros
SELECT COUNT(*) AS total_libros FROM libros;

-- Ver usuarios
SELECT COUNT(*) AS total_usuarios FROM usuarios;

-- Ver préstamos
SELECT COUNT(*) AS total_prestamos FROM prestamos;

-- Ver libros disponibles
SELECT titulo, autor, disponible 
FROM libros 
WHERE disponible = TRUE 
LIMIT 5;

-- Ver préstamos activos
SELECT p.id, l.titulo, u.nombre, u.apellido, p.fecha_prestamo
FROM prestamos p
JOIN libros l ON p.libro_id = l.id
JOIN usuarios u ON p.usuario_id = u.id
WHERE p.estado = 'ACTIVO';
```

---

## 🔄 Reiniciar la Base de Datos

Si necesitas reiniciar desde cero:

```bash
# Volver a ejecutar el script completo
mysql -u root -p < setup_completo.sql
```

El script elimina la base de datos existente y la recrea automáticamente.

---

## 🛠️ Comandos Útiles

### Eliminar solo los datos (mantener estructura)

```sql
USE biblioteca;

SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE prestamos;
TRUNCATE TABLE usuarios;
TRUNCATE TABLE libros;
SET FOREIGN_KEY_CHECKS = 1;
```

### Eliminar base de datos y usuario

```sql
DROP DATABASE IF EXISTS biblioteca;
DROP USER IF EXISTS 'biblioteca_user'@'localhost';
FLUSH PRIVILEGES;
```

### Ver tamaño de la base de datos

```sql
SELECT 
    table_schema AS 'Base de Datos',
    ROUND(SUM(data_length + index_length) / 1024 / 1024, 2) AS 'Tamaño (MB)'
FROM information_schema.tables
WHERE table_schema = 'biblioteca'
GROUP BY table_schema;
```

---

## 🔐 Seguridad en Producción

⚠️ **IMPORTANTE:** Para un entorno de producción:

1. **Cambiar la contraseña:**
   ```sql
   ALTER USER 'biblioteca_user'@'localhost' 
   IDENTIFIED BY 'TuPasswordSegura123!@#';
   ```

2. **Limitar permisos:**
   ```sql
   REVOKE ALL PRIVILEGES ON biblioteca.* FROM 'biblioteca_user'@'localhost';
   GRANT SELECT, INSERT, UPDATE, DELETE ON biblioteca.* TO 'biblioteca_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. **Habilitar SSL:**
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca?useSSL=true&requireSSL=true
   ```

4. **No hardcodear credenciales** en archivos de configuración. Usa siempre variables de entorno.

5. **Backups regulares:**
   ```bash
   mysqldump -u root -p biblioteca > backup_biblioteca_$(date +%Y%m%d).sql
   ```

---

## 📝 Datos de Prueba Incluidos

El script `setup_completo.sql` incluye:

- **15 libros** de programación (Clean Code, Effective Java, Design Patterns, etc.)
- **10 usuarios** de ejemplo
- **10 préstamos** (5 devueltos, 5 activos)

Los libros con préstamos activos están marcados como no disponibles automáticamente.

---

## 🐛 Troubleshooting

### Error: "Access denied for user"

**Solución:** Verifica que estás usando el usuario correcto:
```bash
mysql -u root -p  # Para crear la BD
mysql -u biblioteca_user -p  # Para la aplicación
```

### Error: "Unknown database 'biblioteca'"

**Solución:** Ejecuta primero `crear_base_datos.sql` o `setup_completo.sql`

### Error: "Table already exists"

**Solución:** El script `setup_completo.sql` elimina automáticamente la BD antes de crearla. Si usas los scripts individuales, ejecuta:
```sql
DROP DATABASE IF EXISTS biblioteca;
```

### Error: Conexión desde Spring Boot falla

**Solución:** Verifica:
1. MySQL está ejecutándose: `systemctl status mysql` (Linux) o `sc query MySQL80` (Windows)
2. Las variables de entorno están correctas
3. El puerto 3306 está abierto

---

## ✅ Checklist de Instalación

- [ ] MySQL Server instalado y ejecutándose
- [ ] Script `setup_completo.sql` ejecutado exitosamente
- [ ] Usuario `biblioteca_user` creado con permisos
- [ ] Tablas creadas (libros, usuarios, prestamos)
- [ ] Datos de prueba insertados
- [ ] Conexión desde Spring Boot funciona
- [ ] Endpoints de la API responden correctamente

---

¡Base de datos lista para usar! 🎉

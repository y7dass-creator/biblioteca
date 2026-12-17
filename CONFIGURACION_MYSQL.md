# 🗄️ Configuración de MySQL para Producción

Este documento explica cómo configurar el proyecto para usar MySQL en lugar de H2.

---

## 📋 Requisitos Previos

- MySQL Server 8.0 o superior instalado
- Permisos para crear bases de datos y usuarios

---

## 🔧 Paso 1: Crear la Base de Datos

Conecta a MySQL y ejecuta:

```sql
CREATE DATABASE biblioteca CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

---

## 👤 Paso 2: Crear Usuario (Opcional pero Recomendado)

```sql
CREATE USER 'biblioteca_user'@'localhost' IDENTIFIED BY 'tu_password_seguro';
GRANT ALL PRIVILEGES ON biblioteca.* TO 'biblioteca_user'@'localhost';
FLUSH PRIVILEGES;
```

---

## 📝 Paso 3: Crear Archivo de Configuración para Producción

Crea el archivo `src/main/resources/application-prod.properties`:

```properties
# ============================================================
# Perfil PROD — MySQL
# ============================================================

# Configuración de MySQL mediante variables de entorno
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC}
spring.datasource.username=${DB_USERNAME:biblioteca_user}
spring.datasource.password=${DB_PASSWORD:password}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=false

# Desactivar H2 Console
spring.h2.console.enabled=false

# Pool de conexiones
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.connection-timeout=30000
```

---

## 🌍 Paso 4: Configurar Variables de Entorno

### Windows (PowerShell)

```powershell
# Configuración temporal (sesión actual)
$env:DB_URL="jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC"
$env:DB_USERNAME="biblioteca_user"
$env:DB_PASSWORD="tu_password_seguro"

# Configuración permanente (Sistema)
[System.Environment]::SetEnvironmentVariable("DB_URL", "jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC", "User")
[System.Environment]::SetEnvironmentVariable("DB_USERNAME", "biblioteca_user", "User")
[System.Environment]::SetEnvironmentVariable("DB_PASSWORD", "tu_password_seguro", "User")
```

### Windows (CMD)

```cmd
set DB_URL=jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC
set DB_USERNAME=biblioteca_user
set DB_PASSWORD=tu_password_seguro
```

### Linux / macOS

```bash
# Agregar al archivo ~/.bashrc o ~/.zshrc
export DB_URL="jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC"
export DB_USERNAME="biblioteca_user"
export DB_PASSWORD="tu_password_seguro"

# Cargar configuración
source ~/.bashrc
```

---

## 🚀 Paso 5: Ejecutar con Perfil de Producción

### Opción 1: Variable de entorno

```bash
# Windows (PowerShell)
$env:SPRING_PROFILES_ACTIVE="prod"
.\mvnw.cmd spring-boot:run

# Linux / macOS
export SPRING_PROFILES_ACTIVE=prod
./mvnw spring-boot:run
```

### Opción 2: Parámetro de línea de comandos

```bash
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=prod
```

### Opción 3: Modificar application.properties

Cambia en `src/main/resources/application.properties`:

```properties
spring.profiles.active=prod
```

---

## ✅ Paso 6: Verificar la Conexión

Al iniciar la aplicación, deberías ver en los logs:

```
HikariPool-1 - Starting...
HikariPool-1 - Added connection com.mysql.cj.jdbc.ConnectionImpl@...
Tomcat started on port 8080 (http) with context path '/'
Started BibliotecaApplication in X.XXX seconds
```

---

## 🔍 Verificar las Tablas Creadas

Conecta a MySQL y ejecuta:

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

### Ver estructura de las tablas:

```sql
DESCRIBE libros;
DESCRIBE usuarios;
DESCRIBE prestamos;
```

---

## 🛠️ Opciones de `ddl-auto`

En `application-prod.properties`, la propiedad `spring.jpa.hibernate.ddl-auto` puede tener estos valores:

| Valor | Comportamiento |
|-------|----------------|
| `none` | No hace nada con el esquema |
| `validate` | Valida el esquema, lanza error si no coincide |
| `update` | **Recomendado para desarrollo**: Actualiza el esquema sin borrar datos |
| `create` | Crea el esquema cada vez, **borrando datos existentes** |
| `create-drop` | Crea al iniciar y borra al cerrar |

**Para producción, se recomienda:**
- Usar `validate` y gestionar migraciones con herramientas como **Flyway** o **Liquibase**
- O usar `update` con precaución (hacer backups antes de actualizar)

---

## 🔐 Seguridad en Producción

### 1. No hardcodear credenciales

❌ **MAL:**
```properties
spring.datasource.password=miPasswordSecreto123
```

✅ **BIEN:**
```properties
spring.datasource.password=${DB_PASSWORD}
```

### 2. Usar un gestor de secretos

En entornos profesionales:
- **AWS:** AWS Secrets Manager
- **Azure:** Azure Key Vault
- **Google Cloud:** Secret Manager
- **Kubernetes:** Kubernetes Secrets

### 3. Habilitar SSL

Modifica la URL de conexión:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca?useSSL=true&requireSSL=true
```

### 4. Configurar el Firewall

Permitir solo conexiones desde la IP de tu servidor de aplicación:

```sql
CREATE USER 'biblioteca_user'@'192.168.1.100' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON biblioteca.* TO 'biblioteca_user'@'192.168.1.100';
```

---

## 📊 Monitoreo y Logs

### Activar logs de SQL en producción (solo para debugging)

```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
logging.level.org.hibernate.SQL=DEBUG
logging.level.org.hibernate.type.descriptor.sql.BasicBinder=TRACE
```

⚠️ **Importante:** Desactiva estos logs en producción real para evitar problemas de rendimiento.

---

## 🔄 Migración de H2 a MySQL

Si ya tienes datos en H2 (desarrollo) y quieres migrarlos a MySQL:

### Paso 1: Exportar datos de H2

```sql
-- Conectarse a H2 Console
-- http://localhost:8080/h2-console

-- Exportar a SQL
SCRIPT TO 'backup.sql';
```

### Paso 2: Adaptar el script para MySQL

Edita `backup.sql` y:
- Cambia `IDENTITY` por `AUTO_INCREMENT`
- Cambia tipos de datos si es necesario
- Verifica las fechas (formato ISO 8601)

### Paso 3: Importar a MySQL

```bash
mysql -u biblioteca_user -p biblioteca < backup.sql
```

---

## 🚨 Troubleshooting

### Error: "Access denied for user"

**Causa:** Credenciales incorrectas o usuario sin permisos.

**Solución:**
```sql
-- Verificar usuario
SELECT User, Host FROM mysql.user WHERE User='biblioteca_user';

-- Otorgar permisos nuevamente
GRANT ALL PRIVILEGES ON biblioteca.* TO 'biblioteca_user'@'localhost';
FLUSH PRIVILEGES;
```

### Error: "Unknown database 'biblioteca'"

**Causa:** La base de datos no existe.

**Solución:**
```sql
CREATE DATABASE biblioteca;
```

### Error: "Could not create connection to database server"

**Causa:** MySQL no está ejecutándose o puerto incorrecto.

**Solución:**
```bash
# Verificar estado de MySQL (Windows)
sc query MySQL80

# Iniciar servicio
sc start MySQL80

# Linux
sudo systemctl status mysql
sudo systemctl start mysql
```

### Error: "The server time zone value 'XXX' is unrecognized"

**Causa:** Zona horaria no configurada.

**Solución:** Agregar `serverTimezone` a la URL:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca?serverTimezone=UTC
```

---

## 📚 Recursos Adicionales

- [Documentación oficial de Spring Data JPA](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [MySQL Connector/J Documentation](https://dev.mysql.com/doc/connector-j/en/)
- [HikariCP Configuration](https://github.com/brettwooldridge/HikariCP)

---

## ✅ Checklist de Producción

Antes de desplegar a producción, verifica:

- [ ] Base de datos creada
- [ ] Usuario de MySQL configurado con permisos mínimos necesarios
- [ ] Variables de entorno configuradas
- [ ] SSL habilitado (si aplica)
- [ ] Backups programados
- [ ] Logs configurados adecuadamente
- [ ] Pool de conexiones optimizado
- [ ] Firewall configurado
- [ ] `ddl-auto` configurado a `validate` o `none`
- [ ] Pruebas de carga realizadas

---

¡Configuración completada! Tu aplicación ahora está lista para usar MySQL en producción. 🎉

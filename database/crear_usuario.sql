-- ============================================================================
-- Script SQL para crear usuario de MySQL para la aplicación
-- MySQL 8.0+
-- ============================================================================

-- IMPORTANTE: Ejecutar este script como usuario root o con privilegios de administrador

-- ============================================================================
-- 1. CREAR USUARIO
-- ============================================================================

-- Eliminar usuario si ya existe (para poder recrearlo)
DROP USER IF EXISTS 'biblioteca_user'@'localhost';
DROP USER IF EXISTS 'biblioteca_user'@'%';

-- Crear usuario solo para localhost (más seguro)
CREATE USER 'biblioteca_user'@'localhost' 
IDENTIFIED BY 'biblioteca_pass_2026';

-- Crear usuario para acceso remoto (si es necesario)
-- Descomenta la siguiente línea si necesitas acceso remoto
-- CREATE USER 'biblioteca_user'@'%' IDENTIFIED BY 'biblioteca_pass_2026';

-- ============================================================================
-- 2. OTORGAR PRIVILEGIOS
-- ============================================================================

-- Otorgar todos los privilegios sobre la base de datos biblioteca
GRANT ALL PRIVILEGES ON biblioteca.* TO 'biblioteca_user'@'localhost';

-- Si creaste el usuario para acceso remoto, otorga privilegios también
-- GRANT ALL PRIVILEGES ON biblioteca.* TO 'biblioteca_user'@'%';

-- Aplicar cambios
FLUSH PRIVILEGES;

-- ============================================================================
-- 3. VERIFICAR USUARIO Y PRIVILEGIOS
-- ============================================================================

-- Ver usuarios creados
SELECT User, Host FROM mysql.user WHERE User = 'biblioteca_user';

-- Ver privilegios otorgados
SHOW GRANTS FOR 'biblioteca_user'@'localhost';

-- ============================================================================
-- 4. INFORMACIÓN DE CONEXIÓN
-- ============================================================================

/*
Para conectar la aplicación Spring Boot a MySQL con este usuario:

Variables de entorno (Windows PowerShell):
    $env:DB_URL="jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC"
    $env:DB_USERNAME="biblioteca_user"
    $env:DB_PASSWORD="biblioteca_pass_2026"

Variables de entorno (Linux/Mac):
    export DB_URL="jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC"
    export DB_USERNAME="biblioteca_user"
    export DB_PASSWORD="biblioteca_pass_2026"

O configurar directamente en application-prod.properties:
    spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC
    spring.datasource.username=biblioteca_user
    spring.datasource.password=biblioteca_pass_2026
*/

-- ============================================================================
-- 5. PRUEBA DE CONEXIÓN
-- ============================================================================

-- Para probar que el usuario funciona, ejecuta (en una nueva sesión):
-- mysql -u biblioteca_user -p
-- (Ingresa la contraseña: biblioteca_pass_2026)
-- USE biblioteca;
-- SELECT * FROM libros LIMIT 5;

-- ============================================================================
-- NOTAS DE SEGURIDAD
-- ============================================================================

/*
IMPORTANTE PARA PRODUCCIÓN:

1. Cambiar la contraseña por una más segura:
   ALTER USER 'biblioteca_user'@'localhost' IDENTIFIED BY 'TuPasswordSeguro123!@#';

2. No usar el usuario root en la aplicación

3. Otorgar solo los permisos necesarios:
   GRANT SELECT, INSERT, UPDATE, DELETE ON biblioteca.* TO 'biblioteca_user'@'localhost';
   (En lugar de ALL PRIVILEGES)

4. Si la base de datos está en un servidor separado:
   - Usar SSL para la conexión
   - Configurar firewall para permitir solo IPs específicas
   - Usar el usuario con '@' especificando la IP del servidor de aplicación

5. Rotar las contraseñas periódicamente

6. Habilitar logs de auditoría de MySQL
*/

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================

-- ============================================================================
-- SCRIPT COMPLETO DE INSTALACIÓN
-- Sistema de Gestión de Biblioteca
-- MySQL 8.0+
-- ============================================================================
-- Este script realiza la configuración completa:
-- 1. Crea la base de datos
-- 2. Crea las tablas
-- 3. Crea el usuario de aplicación
-- 4. Otorga permisos
-- 5. Inserta datos de prueba
-- ============================================================================

-- INSTRUCCIONES:
-- 1. Conectarse a MySQL como root:
--    mysql -u root -p
-- 2. Ejecutar este script:
--    source /ruta/a/setup_completo.sql
--    o
--    mysql -u root -p < setup_completo.sql

-- ============================================================================
-- PASO 1: CREAR BASE DE DATOS
-- ============================================================================

DROP DATABASE IF EXISTS biblioteca;

CREATE DATABASE biblioteca
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE biblioteca;

SELECT 'Base de datos "biblioteca" creada exitosamente' AS Mensaje;

-- ============================================================================
-- PASO 2: CREAR TABLAS
-- ============================================================================

-- Tabla: libros
CREATE TABLE libros (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    isbn VARCHAR(20) NOT NULL UNIQUE,
    editorial VARCHAR(255),
    anio_publicacion INT,
    disponible BOOLEAN NOT NULL DEFAULT TRUE,
    INDEX idx_titulo (titulo),
    INDEX idx_autor (autor),
    INDEX idx_isbn (isbn),
    INDEX idx_disponible (disponible)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

SELECT 'Tabla "libros" creada exitosamente' AS Mensaje;

-- Tabla: usuarios
CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    correo VARCHAR(150) NOT NULL UNIQUE,
    fecha_registro DATE NOT NULL,
    INDEX idx_correo (correo),
    INDEX idx_fecha_registro (fecha_registro)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

SELECT 'Tabla "usuarios" creada exitosamente' AS Mensaje;

-- Tabla: prestamos
CREATE TABLE prestamos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    libro_id BIGINT NOT NULL,
    usuario_id BIGINT NOT NULL,
    fecha_prestamo DATE NOT NULL,
    fecha_devolucion_prevista DATE NOT NULL,
    fecha_devolucion_real DATE,
    estado VARCHAR(20) NOT NULL,
    FOREIGN KEY (libro_id) REFERENCES libros(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    INDEX idx_libro_id (libro_id),
    INDEX idx_usuario_id (usuario_id),
    INDEX idx_estado (estado),
    INDEX idx_fecha_prestamo (fecha_prestamo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

SELECT 'Tabla "prestamos" creada exitosamente' AS Mensaje;

-- ============================================================================
-- PASO 3: CREAR USUARIO DE APLICACIÓN
-- ============================================================================

-- Eliminar usuario si ya existe
DROP USER IF EXISTS 'biblioteca_user'@'localhost';

-- Crear usuario
CREATE USER 'biblioteca_user'@'localhost' 
IDENTIFIED BY 'biblioteca_pass_2026';

-- Otorgar privilegios
GRANT SELECT, INSERT, UPDATE, DELETE ON biblioteca.* TO 'biblioteca_user'@'localhost';

FLUSH PRIVILEGES;

SELECT 'Usuario "biblioteca_user" creado con permisos' AS Mensaje;

-- ============================================================================
-- PASO 4: INSERTAR DATOS DE PRUEBA
-- ============================================================================

SELECT '========================================' AS '';
SELECT 'Insertando datos de prueba...' AS Mensaje;
SELECT '========================================' AS '';

-- Libros de programación
INSERT INTO libros (titulo, autor, isbn, editorial, anio_publicacion, disponible) VALUES
('Clean Code', 'Robert C. Martin', '978-0-13-235088-4', 'Prentice Hall', 2008, TRUE),
('Effective Java', 'Joshua Bloch', '978-0-13-468599-1', 'Addison-Wesley', 2017, TRUE),
('Design Patterns', 'Erich Gamma', '978-0-20163-361-0', 'Addison-Wesley', 1994, TRUE),
('Refactoring', 'Martin Fowler', '978-0-13-475759-9', 'Addison-Wesley', 2018, TRUE),
('The Pragmatic Programmer', 'Andrew Hunt', '978-0-13-595705-9', 'Addison-Wesley', 2019, TRUE),
('Head First Design Patterns', 'Eric Freeman', '978-0-59600-712-6', 'O''Reilly Media', 2004, TRUE),
('Java: The Complete Reference', 'Herbert Schildt', '978-1-26-026834-2', 'McGraw-Hill', 2018, TRUE),
('Spring in Action', 'Craig Walls', '978-1-61-729120-3', 'Manning', 2018, TRUE),
('Domain-Driven Design', 'Eric Evans', '978-0-32-112521-7', 'Addison-Wesley', 2003, TRUE),
('Code Complete', 'Steve McConnell', '978-0-73-561967-8', 'Microsoft Press', 2004, TRUE),
('Thinking in Java', 'Bruce Eckel', '978-0-13-187248-6', 'Prentice Hall', 2006, TRUE),
('Java Concurrency in Practice', 'Brian Goetz', '978-0-32-134970-2', 'Addison-Wesley', 2006, TRUE),
('Patterns of Enterprise Application Architecture', 'Martin Fowler', '978-0-32-112742-6', 'Addison-Wesley', 2002, TRUE),
('The Clean Coder', 'Robert C. Martin', '978-0-13-708107-3', 'Prentice Hall', 2011, TRUE),
('Agile Software Development', 'Robert C. Martin', '978-0-13-597444-5', 'Prentice Hall', 2002, TRUE);

SELECT CONCAT(ROW_COUNT(), ' libros insertados') AS Mensaje;

-- Usuarios
INSERT INTO usuarios (nombre, apellido, correo, fecha_registro) VALUES
('Juan', 'Pérez', 'juan.perez@example.com', '2026-01-15'),
('María', 'González', 'maria.gonzalez@example.com', '2026-02-20'),
('Carlos', 'Rodríguez', 'carlos.rodriguez@example.com', '2026-03-10'),
('Ana', 'López', 'ana.lopez@example.com', '2026-04-05'),
('Luis', 'Martínez', 'luis.martinez@example.com', '2026-05-18'),
('Laura', 'Fernández', 'laura.fernandez@example.com', '2026-06-22'),
('Pedro', 'Sánchez', 'pedro.sanchez@example.com', '2026-07-14'),
('Sofia', 'Ramírez', 'sofia.ramirez@example.com', '2026-08-30'),
('Diego', 'Torres', 'diego.torres@example.com', '2026-09-11'),
('Carmen', 'Flores', 'carmen.flores@example.com', '2026-10-25');

SELECT CONCAT(ROW_COUNT(), ' usuarios insertados') AS Mensaje;

-- Préstamos (algunos activos, otros devueltos)
INSERT INTO prestamos (libro_id, usuario_id, fecha_prestamo, fecha_devolucion_prevista, fecha_devolucion_real, estado) VALUES
-- Préstamos devueltos
(1, 1, '2026-11-01', '2026-11-15', '2026-11-14', 'DEVUELTO'),
(2, 2, '2026-11-05', '2026-11-19', '2026-11-18', 'DEVUELTO'),
(4, 3, '2026-11-10', '2026-11-24', '2026-11-23', 'DEVUELTO'),
(6, 4, '2026-11-15', '2026-11-29', '2026-11-28', 'DEVUELTO'),
(8, 5, '2026-11-20', '2026-12-04', '2026-12-03', 'DEVUELTO'),

-- Préstamos activos
(3, 1, '2026-12-01', '2026-12-15', NULL, 'ACTIVO'),
(5, 2, '2026-12-05', '2026-12-19', NULL, 'ACTIVO'),
(7, 3, '2026-12-08', '2026-12-22', NULL, 'ACTIVO'),
(9, 6, '2026-12-10', '2026-12-24', NULL, 'ACTIVO'),
(10, 7, '2026-12-12', '2026-12-26', NULL, 'ACTIVO');

SELECT CONCAT(ROW_COUNT(), ' préstamos insertados') AS Mensaje;

-- Actualizar disponibilidad de libros con préstamos activos
UPDATE libros 
SET disponible = FALSE 
WHERE id IN (3, 5, 7, 9, 10);

SELECT CONCAT(ROW_COUNT(), ' libros marcados como no disponibles') AS Mensaje;

-- ============================================================================
-- PASO 5: VERIFICACIÓN Y RESUMEN
-- ============================================================================

SELECT '========================================' AS '';
SELECT 'VERIFICACIÓN FINAL' AS '';
SELECT '========================================' AS '';

-- Resumen de tablas
SELECT 
    'libros' AS Tabla,
    COUNT(*) AS Total,
    SUM(CASE WHEN disponible = TRUE THEN 1 ELSE 0 END) AS Disponibles,
    SUM(CASE WHEN disponible = FALSE THEN 1 ELSE 0 END) AS NoDisponibles
FROM libros
UNION ALL
SELECT 
    'usuarios',
    COUNT(*),
    NULL,
    NULL
FROM usuarios
UNION ALL
SELECT 
    'prestamos',
    COUNT(*),
    SUM(CASE WHEN estado = 'ACTIVO' THEN 1 ELSE 0 END),
    SUM(CASE WHEN estado = 'DEVUELTO' THEN 1 ELSE 0 END)
FROM prestamos;

-- ============================================================================
-- INFORMACIÓN DE CONEXIÓN
-- ============================================================================

SELECT '========================================' AS '';
SELECT 'CONFIGURACIÓN COMPLETADA' AS '';
SELECT '========================================' AS '';
SELECT '' AS '';
SELECT 'Base de datos: biblioteca' AS '';
SELECT 'Usuario: biblioteca_user' AS '';
SELECT 'Password: biblioteca_pass_2026' AS '';
SELECT '' AS '';
SELECT 'Para Spring Boot, configura las variables de entorno:' AS '';
SELECT '  DB_URL=jdbc:mysql://localhost:3306/biblioteca?useSSL=false&serverTimezone=UTC' AS '';
SELECT '  DB_USERNAME=biblioteca_user' AS '';
SELECT '  DB_PASSWORD=biblioteca_pass_2026' AS '';
SELECT '' AS '';
SELECT 'O en application-prod.properties:' AS '';
SELECT '  spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca' AS '';
SELECT '  spring.datasource.username=biblioteca_user' AS '';
SELECT '  spring.datasource.password=biblioteca_pass_2026' AS '';
SELECT '' AS '';
SELECT '¡Instalación completada exitosamente!' AS '';
SELECT '========================================' AS '';

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================

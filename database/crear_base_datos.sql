-- ============================================================================
-- Script SQL para crear la base de datos del Sistema de Gestión de Biblioteca
-- MySQL 8.0+
-- ============================================================================

-- ============================================================================
-- 1. CREAR BASE DE DATOS
-- ============================================================================

DROP DATABASE IF EXISTS biblioteca;

CREATE DATABASE biblioteca
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE biblioteca;

-- ============================================================================
-- 2. CREAR TABLAS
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

-- Tabla: prestamos
CREATE TABLE prestamos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    libro_id BIGINT NOT NULL,
    usuario_id BIGINT NOT NULL,
    fecha_prestamo DATE NOT NULL,
    fecha_devolucion_prevista DATE NOT NULL,
    fecha_devolucion_real DATE,
    estado VARCHAR(20) NOT NULL,
    FOREIGN KEY (libro_id) REFERENCES libros(id),
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    INDEX idx_libro_id (libro_id),
    INDEX idx_usuario_id (usuario_id),
    INDEX idx_estado (estado),
    INDEX idx_fecha_prestamo (fecha_prestamo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- 3. DATOS DE PRUEBA (OPCIONAL)
-- ============================================================================

-- Insertar libros de ejemplo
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
('Code Complete', 'Steve McConnell', '978-0-73-561967-8', 'Microsoft Press', 2004, TRUE);

-- Insertar usuarios de ejemplo
INSERT INTO usuarios (nombre, apellido, correo, fecha_registro) VALUES
('Juan', 'Pérez', 'juan.perez@example.com', '2026-01-15'),
('María', 'González', 'maria.gonzalez@example.com', '2026-02-20'),
('Carlos', 'Rodríguez', 'carlos.rodriguez@example.com', '2026-03-10'),
('Ana', 'López', 'ana.lopez@example.com', '2026-04-05'),
('Luis', 'Martínez', 'luis.martinez@example.com', '2026-05-18');

-- Insertar préstamos de ejemplo
INSERT INTO prestamos (libro_id, usuario_id, fecha_prestamo, fecha_devolucion_prevista, fecha_devolucion_real, estado) VALUES
(2, 1, '2026-12-01', '2026-12-15', '2026-12-14', 'DEVUELTO'),
(3, 2, '2026-12-05', '2026-12-19', NULL, 'ACTIVO'),
(5, 3, '2026-12-10', '2026-12-24', NULL, 'ACTIVO'),
(1, 4, '2026-11-20', '2026-12-04', '2026-12-03', 'DEVUELTO'),
(7, 5, '2026-12-12', '2026-12-26', NULL, 'ACTIVO');

-- Actualizar disponibilidad de libros con préstamos activos
UPDATE libros SET disponible = FALSE WHERE id IN (3, 5, 7);

-- ============================================================================
-- 4. VERIFICACIÓN
-- ============================================================================

-- Verificar tablas creadas
SHOW TABLES;

-- Verificar estructura de cada tabla
DESCRIBE libros;
DESCRIBE usuarios;
DESCRIBE prestamos;

-- Verificar datos insertados
SELECT COUNT(*) AS total_libros FROM libros;
SELECT COUNT(*) AS total_usuarios FROM usuarios;
SELECT COUNT(*) AS total_prestamos FROM prestamos;

-- Verificar libros disponibles y no disponibles
SELECT disponible, COUNT(*) AS cantidad 
FROM libros 
GROUP BY disponible;

-- Verificar préstamos activos
SELECT COUNT(*) AS prestamos_activos 
FROM prestamos 
WHERE estado = 'ACTIVO';

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================

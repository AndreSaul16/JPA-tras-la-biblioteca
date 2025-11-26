-- =====================================================
-- Script SQL para Biblioteca JPA
-- Base de datos: biblioteca_jpa
-- =====================================================

-- Crear la base de datos
CREATE DATABASE IF NOT EXISTS biblioteca_jpa
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- Usar la base de datos
USE biblioteca_jpa;

-- =====================================================
-- TABLAS
-- =====================================================

-- Tabla Autor
CREATE TABLE IF NOT EXISTS Autor (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    nacionalidad VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla Libro
CREATE TABLE IF NOT EXISTS Libro (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    isbn VARCHAR(255) UNIQUE,
    anyo INT,
    id_autor BIGINT NOT NULL,
    CONSTRAINT fk_libro_autor FOREIGN KEY (id_autor) 
        REFERENCES Autor(id) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla Prestamo
CREATE TABLE IF NOT EXISTS Prestamo (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_libro BIGINT NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE,
    devuelto BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_prestamo_libro FOREIGN KEY (id_libro) 
        REFERENCES Libro(id) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- DATOS DE EJEMPLO (OPCIONAL)
-- =====================================================

-- Insertar autores de ejemplo
INSERT INTO Autor (nombre, nacionalidad) VALUES
    ('Gabriel García Márquez', 'Colombiano'),
    ('Miguel de Cervantes', 'Español'),
    ('Isabel Allende', 'Chilena');

-- Insertar libros de ejemplo
INSERT INTO Libro (titulo, isbn, anyo, id_autor) VALUES
    ('Cien años de soledad', '978-0307474728', 1967, 1),
    ('El amor en los tiempos del cólera', '978-0307389732', 1985, 1),
    ('Don Quijote de la Mancha', '978-8420412146', 1605, 2),
    ('La casa de los espíritus', '978-1501117015', 1982, 3);

-- Insertar préstamos de ejemplo
INSERT INTO Prestamo (id_libro, fecha_inicio, fecha_fin, devuelto) VALUES
    (1, '2025-01-15', '2025-02-15', FALSE),
    (2, '2025-01-10', '2025-02-10', TRUE),
    (3, '2025-01-20', NULL, FALSE);

-- =====================================================
-- CONSULTAS ÚTILES
-- =====================================================

-- Ver todos los autores
SELECT * FROM Autor;

-- Ver todos los libros con su autor
SELECT l.id, l.titulo, l.isbn, l.anyo, a.nombre AS autor
FROM Libro l
INNER JOIN Autor a ON l.id_autor = a.id;

-- Ver préstamos activos (no devueltos)
SELECT p.id, l.titulo, p.fecha_inicio, p.fecha_fin, p.devuelto
FROM Prestamo p
INNER JOIN Libro l ON p.id_libro = l.id
WHERE p.devuelto = FALSE;

-- Ver préstamos por libro
SELECT l.titulo, COUNT(p.id) AS total_prestamos
FROM Libro l
LEFT JOIN Prestamo p ON l.id = p.id_libro
GROUP BY l.id, l.titulo;

/* 
   SCRIPT DE BASE DE DATOS - LIBRERÍA ESCOLAR 2.0
   Este archivo contiene la estructura para el servidor SQL 
   que se conectará con la API REST.
*/

-- 1. Crear tabla de Libros
CREATE TABLE libros (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    categoria VARCHAR(50),
    disponible BOOLEAN DEFAULT TRUE
);

-- 2. Crear tabla de Estudiantes
CREATE TABLE estudiantes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(150) NOT NULL,
    grado VARCHAR(50) NOT NULL
);

-- 3. Crear tabla de Préstamos
CREATE TABLE prestamos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    libro_id INT,
    estudiante_id INT,
    fecha_prestamo DATE,
    fecha_devolucion DATE,
    estado VARCHAR(20) DEFAULT 'Pendiente',
    FOREIGN KEY (libro_id) REFERENCES libros(id),
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id)
);

-- ==========================================
-- DATOS DE PRUEBA (Para que no esté vacío)
-- ==========================================

-- Insertar Libros
INSERT INTO libros (titulo, autor, categoria) VALUES 
('Cien Años de Soledad', 'Gabriel García Márquez', 'Novela'),
('Don Quijote de la Mancha', 'Miguel de Cervantes', 'Clásico'),
('El Principito', 'Antoine de Saint-Exupéry', 'Infantil'),
('Harry Potter y el Prisionero de Azkaban', 'J.K. Rowling', 'Fantasía'),
('La Ciudad y los Perros', 'Mario Vargas Llosa', 'Literatura Peruana');

-- Insertar Estudiantes
INSERT INTO estudiantes (nombre, grado) VALUES 
('Juan Pérez', '5to Primaria'),
('María García', '3ro Secundaria'),
('Ricardo Palma', '4to Primaria'),
('Ana Martínez', '1ro Secundaria');

-- Insertar algunos Préstamos iniciales
INSERT INTO prestamos (libro_id, estudiante_id, fecha_prestamo, fecha_devolucion, estado) VALUES 
(1, 1, '2024-03-10', '2024-03-17', 'Pendiente'),
(2, 3, '2024-03-08', '2024-03-15', 'Devuelto');

-- Script de la base de datos tienda_videojuegos
-- Práctica Tema 3: Herramientas de mapeo objeto-relacional. Hibernate

DROP DATABASE IF EXISTS tienda_videojuegos;
CREATE DATABASE tienda_videojuegos CHARSET utf8mb4 COLLATE utf8mb4_spanish2_ci;
USE tienda_videojuegos;

-- Tabla compatible con la clase Videojuegos.java
CREATE TABLE videojuegos (
	idVideojuego INT NOT NULL AUTO_INCREMENT,
	titulo VARCHAR(100) NOT NULL,
	plataforma VARCHAR(45) NOT NULL,
	precio DOUBLE NOT NULL,
	PRIMARY KEY (idVideojuego)
);

-- Usuario de conexión de la aplicación
DROP USER IF EXISTS 'tiendaUser'@'localhost';
CREATE USER 'tiendaUser'@'localhost' IDENTIFIED BY 'Studium2025#';
GRANT SELECT, INSERT, UPDATE, DELETE ON tienda_videojuegos.* TO 'tiendaUser'@'localhost';
CREATE DATABASE IF NOT EXISTS instituto CHARACTER SET utf8mb4;
USE instituto;
CREATE TABLE IF NOT EXISTS estudiantes (
 id INT AUTO_INCREMENT PRIMARY KEY,
 nombre VARCHAR(100) NOT NULL,
 apellido VARCHAR(100) NOT NULL,
 carrera VARCHAR(100) NOT NULL,
 edad INT NOT NULL,
 promedio DECIMAL(5,2) NOT NULL
);
CREATE TABLE IF NOT EXISTS asignaturas (
 id INT AUTO_INCREMENT PRIMARY KEY,
 nombre VARCHAR(100) NOT NULL,
 creditos INT NOT NULL
);
CREATE TABLE IF NOT EXISTS usuarios (
 id INT AUTO_INCREMENT PRIMARY KEY,
 usuario VARCHAR(50) NOT NULL UNIQUE,
 contrasena VARCHAR(255) NOT NULL,
 perfil ENUM('ESTUDIANTE','PROFESOR') NOT NULL,
 estudiante_id INT UNIQUE,
 FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
 CHECK ((perfil='ESTUDIANTE' AND estudiante_id IS NOT NULL) OR (perfil='PROFESOR' AND estudiante_id IS NULL))
);
CREATE TABLE IF NOT EXISTS notas (
 id INT AUTO_INCREMENT PRIMARY KEY,
 estudiante_id INT NOT NULL,
 asignatura_id INT NOT NULL,
 profesor_id INT NOT NULL,
 calificacion DECIMAL(4,2) NOT NULL,
 FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
 FOREIGN KEY (asignatura_id) REFERENCES asignaturas(id),
 FOREIGN KEY (profesor_id) REFERENCES usuarios(id),
 CHECK (calificacion BETWEEN 0 AND 10),
 UNIQUE (estudiante_id,asignatura_id)
);
INSERT INTO estudiantes(id,nombre,apellido,carrera,edad,promedio) VALUES
(1,'Ana','Lopez','Software',20,9.20),(2,'Luis','Perez','Redes',21,8.00),(3,'Maria','Torres','Software',19,9.25),(4,'Diego','Vera','Redes',22,8.50),(5,'Sofia','Ruiz','Software',20,9.00),(6,'Carlos','Mora','Software',21,8.70),(7,'Paula','Vega','Redes',20,8.90),(8,'Mateo','Cruz','Software',22,8.40);
INSERT INTO asignaturas(id,nombre,creditos) VALUES
(1,'Programacion Orientada a Objetos',4),(2,'Sistemas Operativos',3),(3,'Base de Datos',4),(4,'Desarrollo de Software',3),(5,'Redes',3),(6,'Analisis de Datos',4);
INSERT INTO usuarios(id,usuario,contrasena,perfil,estudiante_id) VALUES
(1,'ana',SHA2('ana123',256),'ESTUDIANTE',1),(2,'luis',SHA2('luis123',256),'ESTUDIANTE',2),(3,'maria',SHA2('maria123',256),'ESTUDIANTE',3),(4,'diego',SHA2('diego123',256),'ESTUDIANTE',4),(5,'sofia',SHA2('sofia123',256),'ESTUDIANTE',5),(6,'carlos',SHA2('carlos123',256),'ESTUDIANTE',6),(7,'paula',SHA2('paula123',256),'ESTUDIANTE',7),(8,'mateo',SHA2('mateo123',256),'ESTUDIANTE',8),(9,'profesor',SHA2('profe123',256),'PROFESOR',NULL),(10,'profesor2',SHA2('profe456',256),'PROFESOR',NULL);
INSERT INTO notas(estudiante_id,asignatura_id,profesor_id,calificacion) VALUES
(1,1,9,9.50),(2,1,9,8.00),(3,2,10,9.25),(1,3,10,9.20),(2,2,10,8.75),(4,1,9,8.80),(5,3,9,9.10),(6,4,10,8.60),(7,5,9,9.00),(8,6,10,8.40),(3,4,9,9.30),(4,2,10,8.20),(5,5,9,9.60),(6,6,10,8.90),(7,3,9,8.70);

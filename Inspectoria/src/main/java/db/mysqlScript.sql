CREATE DATABASE IF NOT EXISTS prgavz;
USE prgavz;

CREATE TABLE IF NOT EXISTS alumno (
    id_alumno INT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    curso VARCHAR(50),  -- Ej: "2 Medio A"
    rut VARCHAR(20)     -- Opcional
);

CREATE TABLE IF NOT EXISTS funcionario (
    id_funcionario INT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    cargo VARCHAR(50),  
    rut VARCHAR(20)     
);

CREATE TABLE IF NOT EXISTS causa (
    id_causa INT AUTO_INCREMENT PRIMARY KEY,
    nombre_causa VARCHAR(120) NOT NULL
);

CREATE TABLE IF NOT EXISTS protocolo_dec (
    id_dec INT AUTO_INCREMENT PRIMARY KEY,
    id_alumno INT NOT NULL,
    id_funcionario INT NOT NULL,
    id_causa INT,
    fecha_hora DATETIME NOT NULL,
    lugar ENUM('Dentro del aula', 'Fuera del aula') NOT NULL,
    sububicacion VARCHAR(100) DEFAULT NULL,
    descripcion TEXT,
    evidencia VARCHAR(255) DEFAULT NULL,
    estado ENUM('Abierto', 'En gestión', 'Cerrado', 'Anulado') DEFAULT 'Abierto',
    resolucion TEXT DEFAULT NULL,
    CONSTRAINT fk_protocolo_alumno FOREIGN KEY (id_alumno) REFERENCES alumno(id_alumno),
    CONSTRAINT fk_protocolo_funcionario FOREIGN KEY (id_funcionario) REFERENCES funcionario(id_funcionario),
    CONSTRAINT fk_protocolo_causa FOREIGN KEY (id_causa) REFERENCES causa(id_causa)
);
INSERT INTO alumno (nombres, apellidos, curso, rut) VALUES 
('Juan', 'Pérez', '1° Medio A', '21.111.111-1'),
('Maria', 'González', '2° Básico B', '22.222.222-2'),
('Pedro', 'Soto', '4° Medio C', '23.333.333-3');

INSERT INTO funcionario (nombres, apellidos, cargo, rut) VALUES 
('Roberto', 'Gómez', 'Inspector', '11.111.111-1'),
('Laura', 'Vicuña', 'Profesora', '12.222.222-2'),
('Carlos', 'Díaz', 'Director', '13.333.333-3');

INSERT INTO causa (nombre_causa) VALUES
('Hambre'),
('Sueño'),
('Ruidos o sonidos estridentes'),
('Miedo'),
('Cansancio'),
('Aburrimiento'),
('Presencia de objetos que dan miedo'),
('Sentirse enfermo'),
('Cambios en la rutina diaria'),
('Presencia de algo nuevo'),
('Conflicto con pares'),
('Conflicto con la familia'),
('Olvido de objetos en casa'),
('No traer materiales'),
('Traer solo una parte de los materiales'),
('Sentirse incomprendido'),
('Hipersensibilidad táctil (molestia de etiquetas, ropa, texturas)'),
('Sensibilidad a la textura de la comida'),
('Evaluaciones'),
('Otros (especificar)');

create table user(
id int auto_increment primary key,
usuario varchar(50),
pass varchar(50),
rol varchar(50)
);
insert into user (usuario,pass,rol) values ('Leo','1234', 'Profesor');

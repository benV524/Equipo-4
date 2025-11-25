--BD
CREATE DATABASE IF NOT EXISTS inspectoria;
USE prgavz;
-- TABLA: protocolo_dec
CREATE TABLE IF NOT EXISTS protocolo_dec (
    id_dec INT AUTO_INCREMENT PRIMARY KEY,
    id_alumno INT NOT NULL,
    id_funcionario INT NOT NULL,
    id_causa INT,
    fecha_hora DATETIME NOT NULL,
    lugar ENUM('Dentro del aula', 'Fuera del aula') NOT NULL,
    sububicacion VARCHAR(100) DEFAULT NULL,
    descripcion TEXT,
    evidencia VARCHAR(255) DEFAULT NULL, -- ruta o nombre del archivo
    estado ENUM('Abierto', 'En gestión', 'Cerrado', 'Anulado') DEFAULT 'Abierto',
    resolucion TEXT DEFAULT NULL,
    -- Relaciones
    CONSTRAINT fk_protocolo_alumno FOREIGN KEY (id_alumno) REFERENCES alumno(id_alumno),
    CONSTRAINT fk_protocolo_funcionario FOREIGN KEY (id_funcionario) REFERENCES funcionario(id_funcionario),
    CONSTRAINT fk_protocolo_causa FOREIGN KEY (id_causa) REFERENCES causa(id_causa),
    
);
 
-- TABLA: causa
CREATE TABLE IF NOT EXISTS causa (
    id_causa INT AUTO_INCREMENT PRIMARY KEY,
    nombre_causa VARCHAR(120) NOT NULL,
);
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
('Sensibilidad a la textura de la comida (selectividad alimentaria)'),
('Evaluaciones'),
('Otros (especificar)');


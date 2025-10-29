INSERT INTO client (id, age, date_ingresion, direction, email, full_name, gender, marital_status, occupation, phone)
VALUES
(1, 28, '2023-01-15', 'Calle Falsa 123, Ciudad A', 'juan.perez@email.com', 'Juan Pérez', 'Masculino', 'Soltero', 'Ingeniero', '123-456-7890'),
(2, 34, '2023-02-10', 'Avenida Principal 456, Ciudad B', 'ana.gomez@email.com', 'Ana Gómez', 'Femenino', 'Casada', 'Abogada', '234-567-8901'),
(3, 45, '2023-03-25', 'Calle Luna 789, Ciudad C', 'luis.martinez@email.com', 'Luis Martínez', 'Masculino', 'Divorciado', 'Doctor', '345-678-9012'),
(4, 30, '2023-04-05', 'Calle Sol 321, Ciudad D', 'maria.lopez@email.com', 'María López', 'Femenino', 'Soltera', 'Diseñadora', '456-789-0123'),
(5, 60, '2023-05-10', 'Avenida de la Paz 101, Ciudad E', 'pedro.fernandez@email.com', 'Pedro Fernández', 'Masculino', 'Viudo', 'Profesor', '567-890-1234'),
(6, 22, '2023-06-20', 'Calle del Mar 202, Ciudad F', 'carla.mora@email.com', 'Carla Mora', 'Femenino', 'Soltera', 'Estudiante', '678-901-2345'),
(7, 40, '2023-07-15', 'Avenida Libertad 505, Ciudad G', 'sergio.rios@email.com', 'Sergio Ríos', 'Masculino', 'Casado', 'Arquitecto', '789-012-3456'),
(8, 29, '2023-08-01', 'Calle Reforma 808, Ciudad H', 'laura.sanchez@email.com', 'Laura Sánchez', 'Femenino', 'Soltera', 'Médica', '890-123-4567'),
(9, 50, '2023-09-05', 'Calle Norte 909, Ciudad I', 'jose.perez@email.com', 'José Pérez', 'Masculino', 'Casado', 'Contador', '901-234-5678'),
(10, 38, '2023-10-12', 'Calle Sur 101, Ciudad J', 'elena.rivera@email.com', 'Elena Rivera', 'Femenino', 'Divorciada', 'Psicóloga', '012-345-6789');

INSERT INTO pet (id, age, breed, color, date_ingresion, name, nickname, type) VALUES
(1, '3 años', 'Labrador', 'Amarillo', '2023-05-10', 'Max', 'Maxi', 'Perro'),
(2, '2 años', 'Persa', 'Blanco', '2024-01-15', 'Mía', 'Mimosa', 'Gato'),
(3, '5 años', 'Bulldog', 'Atigrado', '2022-08-20', 'Rocco', 'Rocky', 'Perro'),
(4, '1 año', 'Chihuahua', 'Café', '2023-11-01', 'Lola', 'Lolita', 'Perro'),
(5, '4 años', 'Siames', 'Gris', '2021-06-30', 'Oliver', 'Oli', 'Gato');

INSERT INTO shelter (id, date_foundation, direction, locality, name, nickname, opening_hours, owner_id, phone, services) VALUES
(1, '2015-03-12', 'Calle Ficticia 123', 'Ciudad Central', 'Refugio Animal', 'Refugio Feliz', '09:00-18:00', 1, '555-1234', 'Adopciones, Vacunación, Esterilización'),
(2, '2018-07-22', 'Av. Petalos 456', 'Villa Verde', 'Hogar Canino', 'Perros Felices', '08:00-17:00', 2, '555-5678', 'Adopciones, Entrenamiento, Vacunación'),
(3, '2020-11-05', 'Callejón de los Gatos 789', 'Pueblo Alegre', 'Refugio Gatuno', 'Los Felinos', '10:00-19:00', 3, '555-8765', 'Adopciones, Esterilización, Atención Veterinaria'),
(4, '2016-06-10', 'Calle Amor 321', 'Barrio Soleado', 'Refugio de Amigos', 'Compañeros de Vida', '09:00-18:00', 4, '555-2345', 'Vacunación, Esterilización, Rehabilitación'),
(5, '2017-01-18', 'Calle del Árbol 852', 'Santa Teresa', 'Rescate Animal', 'Héroes Peludos', '08:00-16:00', 5, '555-3456', 'Adopciones, Esterilización, Control de Plagas');

INSERT INTO shelter_owner (id, age, direction, email, full_name, gender, locality, marital_state, neighborhood, ocupation, phone) VALUES
(1, 42, 'Calle Ficticia 123', 'jose.perez@email.com', 'José Pérez', 'Masculino', 'Ciudad Central', 'Casado', 'Centro', 'Veterinario', '555-1234'),
(2, 35, 'Av. Petalos 456', 'maria.gomez@email.com', 'María Gómez', 'Femenino', 'Villa Verde', 'Soltera', 'Norte', 'Bióloga', '555-5678'),
(3, 50, 'Callejón de los Gatos 789', 'juan.smith@email.com', 'Juan Smith', 'Masculino', 'Pueblo Alegre', 'Divorciado', 'Este', 'Veterinario', '555-8765'),
(4, 38, 'Calle Amor 321', 'ana.martinez@email.com', 'Ana Martínez', 'Femenino', 'Barrio Soleado', 'Casada', 'Oeste', 'Trabajadora Social', '555-2345'),
(5, 29, 'Calle del Árbol 852', 'pedro.rodriguez@email.com', 'Pedro Rodríguez', 'Masculino', 'Santa Teresa', 'Soltero', 'Sur', 'Abogado', '555-3456');
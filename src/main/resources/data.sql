-- Insertar Paquetes (Asegura que los IDs 1, 2, 3, 4 existan en la tabla 'paquetes')

-- Paquete 1 (ID: 1) -> Detalle: pagina16, Form: pagina5
INSERT INTO paquetes (nombre, descripcion, precio, duracion_dias, imagen_url) 
VALUES 
('Ruta Sur Andina', 'Recorrido épico por volcanes, historia Inca y el Lago Titicaca.', 150.00, 6, '/images/ImagenRutaSur.png');

-- Paquete 2 (ID: 2) -> Detalle: pagina17, Form: pagina6
INSERT INTO paquetes (nombre, descripcion, precio, duracion_dias, imagen_url) 
VALUES 
('Ruta Cordillera y Naturaleza', 'Trekking, aire puro y paisajes naturales del centro del país.', 140.00, 6, '/images/ImagenRutaCordillera.jpg');

-- Paquete 3 (ID: 3) -> Detalle: pagina18, Form: pagina7
INSERT INTO paquetes (nombre, descripcion, precio, duracion_dias, imagen_url) 
VALUES 
('Ruta Pacífico Sur', 'Desiertos costeros, valles y la gastronomía del sur peruano.', 130.00, 5, '/images/ImagenRutaPacificoSur.jpg');

-- Paquete 4 (ID: 4) -> Detalle: pagina19, Form: pagina8
INSERT INTO paquetes (nombre, descripcion, precio, duracion_dias, imagen_url) 
VALUES 
('Ruta Aventura Amazónica', 'Exploración de la selva, cascadas y turismo vivencial.', 160.00, 6, '/images/ImagenRutaAventuraAmazonica.jpg');
-- Limpieza segura con FK desactivadas para evitar conflictos
SET FOREIGN_KEY_CHECKS = 0;

DELETE FROM producto;
DELETE FROM categoria;

-- Opcional: reiniciar auto-incrementos (por prolijidad)
ALTER TABLE producto AUTO_INCREMENT = 1;
ALTER TABLE categoria AUTO_INCREMENT = 1;

SET FOREIGN_KEY_CHECKS = 1;

-- CATEGORÍAS (dos activas, una inactiva)
INSERT INTO categoria (id, descripcion, activo) VALUES
(1,'Electrónica',1),
(2,'Hogar',1),
(3,'Juguetes',0);

-- PRODUCTOS
INSERT INTO producto (id, nombre, precio, existencias, activo, categoria_id) VALUES
(1,'Audífonos',25.99,50,1,1),
(2,'Smartphone',399.00,10,1,1),
(3,'Cafetera',49.99,5,1,2),
(4,'Pelota',9.99,100,1,3),          -- NO debe salir (cat. inactiva)
(5,'Batería portátil',19.99,80,0,1); -- NO debe salir (inactivo)
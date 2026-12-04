-- CUIDADOOOOO
--Se tiene que correr uno por uno
-- Puede llegar a fallar los demas (los que siempre sirven son Usuarios y Categorias)

-- Creación de Usuarios
INSERT INTO usuario (nombre, nombre_usuario, contrasena, rol, activo)
VALUES
('Cristian Flores', 'Cristian', '6864', 'ADMIN', TRUE),
('Hector Arce', 'Hector', '1234', 'ADMIN', TRUE),
('Jose Chan', 'Chan', '0987', 'ADMIN', TRUE),
('Alan Sanchez', 'Alan', '6864', 'VENDEDOR', TRUE);

-- Categorias
INSERT INTO categoria (nombre)
VALUES
('Electronica'),
('Papeleria');

-- Productos
INSERT INTO producto (nombre, precio_venta, costo, existencia, limite_inferior, activo, id_categoria)
VALUES
('Laptop', 15000.00, 12000.00, 10, 2, TRUE, 5),
('Cuaderno', 45.00, 25.00, 50, 10, TRUE, 6);

-- Ventas
INSERT INTO venta (total, id_usuario)
VALUES
(15000.00, 12),
(90.00, 12);

-- Compras
INSERT INTO compra (total, id_usuario)
VALUES
(12000.00, 1),
(500.00, 1);

-- Detalle Venta
INSERT INTO detalle_venta (id_venta, id_producto, cantidad, precio_unitario)
VALUES
(1, 1, 1, 15000.00),
(2, 2, 2, 45.00);

-- Detalle Compra
INSERT INTO detalle_compra (id_compra, id_producto, cantidad, costo_unitario)
VALUES
(1, 1, 1, 12000.00),
(2, 2, 20, 25.00);

-- Para cambios en el inventarios
INSERT INTO movimiento_inventario (id_producto, tipo, cantidad, id_detalle_venta, id_detalle_compra)
VALUES
(1, 'SALIDA', 1, 1, NULL),
(2, 'ENTRADA', 20, NULL, 2);

-- Para cambios en el inventarios
INSERT INTO movimiento_inventario (id_producto, tipo, cantidad, id_detalle_venta, id_detalle_compra)
VALUES
(1, 'SALIDA', 1, 1, NULL),
(2, 'ENTRADA', 20, NULL, 2);
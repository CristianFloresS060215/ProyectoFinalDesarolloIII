-- C Agregar (usuario)
CREATE OR REPLACE PROCEDURE sp_insert_usuario(
    p_nombre VARCHAR(100),
    p_nombre_usuario VARCHAR(50),
    p_contrasena VARCHAR(255),
    p_rol VARCHAR(20),
    p_activo BOOLEAN
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO usuario (nombre, nombre_usuario, contrasena, rol, activo)
    VALUES (p_nombre, p_nombre_usuario, p_contrasena, p_rol, p_activo);
END;
$$;

-- R Leer (usuario)
CREATE OR REPLACE PROCEDURE sp_listar_usuarios(
    INOUT p_cursor REFCURSOR
)
LANGUAGE plpgsql
AS $$
BEGIN
OPEN p_cursor FOR
SELECT *
FROM usuario
ORDER BY id_usuario;
END;
$$;


-- UD Actualizar y Eliminar (Usuario) (No se eliminan los usuarios, solo se cambia su estatus a inactivo)
CREATE OR REPLACE PROCEDURE sp_actualizar_usuario(
    p_id_usuario INT,
    p_nombre VARCHAR(100),
    p_nombre_usuario VARCHAR(50),
    p_contrasena VARCHAR(255),
    p_rol VARCHAR(20),
    p_activo BOOLEAN
)
LANGUAGE plpgsql
AS $$
BEGIN
UPDATE usuario
SET nombre = p_nombre,
    nombre_usuario = p_nombre_usuario,
    contrasena = p_contrasena,
    rol = p_rol,
    activo = p_activo
WHERE id_usuario = p_id_usuario;
END;
$$;

CREATE OR REPLACE PROCEDURE sp_insert_categoria(
    p_nombre VARCHAR(100)
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO categoria (nombre)
    VALUES (p_nombre);
END;
$$;


--C (Producto)
CREATE OR REPLACE PROCEDURE sp_insert_producto(
    p_nombre VARCHAR(100),
    p_precio_venta DECIMAL(10,2),
    p_costo DECIMAL(10,2),
    p_existencia INT,
    p_limite_inferior INT,
    p_activo BOOLEAN,
    p_id_categoria INT
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO producto (
        nombre, precio_venta, costo, existencia,
        limite_inferior, activo, id_categoria
    )
    VALUES (
        p_nombre, p_precio_venta, p_costo, p_existencia,
        p_limite_inferior, p_activo, p_id_categoria
    );
END;
$$;


--C Venta
CREATE OR REPLACE PROCEDURE sp_insert_venta(
    p_total DECIMAL(12,2),
    p_id_usuario INT
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO venta (total, id_usuario)
    VALUES (p_total, p_id_usuario);
END;
$$;


CREATE OR REPLACE PROCEDURE sp_insert_compra(
    p_total DECIMAL(12,2),
    p_id_usuario INT
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO compra (total, id_usuario)
    VALUES (p_total, p_id_usuario);
END;
$$;

--Detalle Venta
CREATE OR REPLACE PROCEDURE sp_insert_detalle_venta(
    p_id_venta INT,
    p_id_producto INT,
    p_cantidad INT,
    p_precio_unitario DECIMAL(10,2)
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO detalle_venta (
        id_venta, id_producto, cantidad, precio_unitario
    )
    VALUES (
        p_id_venta, p_id_producto, p_cantidad, p_precio_unitario
    );
END;
$$;

-- detalle compra
CREATE OR REPLACE PROCEDURE sp_insert_detalle_compra(
    p_id_compra INT,
    p_id_producto INT,
    p_cantidad INT,
    p_costo_unitario DECIMAL(10,2)
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO detalle_compra (
        id_compra, id_producto, cantidad, costo_unitario
    )
    VALUES (
        p_id_compra, p_id_producto, p_cantidad, p_costo_unitario
    );
END;
$$;

--U Inentario
CREATE OR REPLACE PROCEDURE sp_insert_movimiento_inventario(
    p_id_producto INT,
    p_tipo VARCHAR(10),
    p_cantidad INT,
    p_id_detalle_venta INT,
    p_id_detalle_compra INT
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO movimiento_inventario (
        id_producto, tipo, cantidad,
        id_detalle_venta, id_detalle_compra
    )
    VALUES (
        p_id_producto, p_tipo, p_cantidad,
        p_id_detalle_venta, p_id_detalle_compra
    );
END;
$$;
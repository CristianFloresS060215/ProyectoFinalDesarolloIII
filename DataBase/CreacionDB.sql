-- Para Hacer a la Tabla Usuarios
CREATE TABLE usuario (
    id_usuario INT GENERATED ALWAYS AS IDENTITY,
    nombre VARCHAR(100) NOT NULL,
    nombre_usuario VARCHAR(50) NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT pk_usuario PRIMARY KEY(id_usuario),
    CONSTRAINT uk_usuario_nombre UNIQUE(nombre_usuario),
    CONSTRAINT ck_usuario_rol CHECK(rol IN ('ADMIN', 'VENDEDOR'))
);

-- Para Crear la Tabla Categoria
CREATE TABLE categoria (
    id_categoria INT GENERATED ALWAYS AS IDENTITY,
    nombre VARCHAR(100) NOT NULL,
    CONSTRAINT pk_categoria PRIMARY KEY(id_categoria),
    CONSTRAINT uk_categoria_nombre UNIQUE(nombre)
);

-- Para Hacer la Tabla Producto
CREATE TABLE producto (
    id_producto INT GENERATED ALWAYS AS IDENTITY,
    nombre VARCHAR(100) NOT NULL,
    precio_venta DECIMAL(10, 2) NOT NULL,
    costo DECIMAL(10, 2) NOT NULL,
    existencia INT NOT NULL DEFAULT 0,
    limite_inferior INT NOT NULL DEFAULT 0,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    id_categoria INT NOT NULL,
    CONSTRAINT pk_producto PRIMARY KEY(id_producto),
    CONSTRAINT fk_producto_categoria FOREIGN KEY(id_categoria)
        REFERENCES categoria(id_categoria),
    CONSTRAINT ck_producto_precio CHECK(precio_venta >= 0),
    CONSTRAINT ck_producto_costo CHECK(costo >= 0),
    CONSTRAINT ck_producto_exist CHECK(existencia >= 0),
    CONSTRAINT ck_producto_limite CHECK(limite_inferior >= 0)
);

-- Tabla Ventas
CREATE TABLE venta (
    id_venta INT GENERATED ALWAYS AS IDENTITY,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total DECIMAL(12, 2) NOT NULL DEFAULT 0,
    id_usuario INT NOT NULL,
    CONSTRAINT pk_venta PRIMARY KEY(id_venta),
    CONSTRAINT fk_venta_usuario FOREIGN KEY(id_usuario)
        REFERENCES usuario(id_usuario),
    CONSTRAINT ck_venta_total CHECK(total >= 0)
);

CREATE INDEX idx_venta_fecha ON venta(fecha);

-- Compra
CREATE TABLE compra (
    id_compra INT GENERATED ALWAYS AS IDENTITY,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total DECIMAL(12, 2) NOT NULL DEFAULT 0,
    id_usuario INT NOT NULL,
    CONSTRAINT pk_compra PRIMARY KEY(id_compra),
    CONSTRAINT fk_compra_usuario FOREIGN KEY(id_usuario)
        REFERENCES usuario(id_usuario),
    CONSTRAINT ck_compra_total CHECK(total >= 0)
);

CREATE INDEX idx_compra_fecha ON compra(fecha);

-- Detalle Venta
CREATE TABLE detalle_venta (
    id_detalle_venta INT GENERATED ALWAYS AS IDENTITY,
    id_venta INT NOT NULL,
    id_producto INT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10, 2) NOT NULL,
    CONSTRAINT pk_detalle_venta PRIMARY KEY(id_detalle_venta),
    CONSTRAINT fk_detventa_venta FOREIGN KEY(id_venta)
        REFERENCES venta(id_venta) ON DELETE CASCADE,
    CONSTRAINT fk_detventa_producto FOREIGN KEY(id_producto)
        REFERENCES producto(id_producto),
    CONSTRAINT ck_detventa_cantidad CHECK(cantidad > 0),
    CONSTRAINT ck_detventa_precio CHECK(precio_unitario >= 0)
);

-- Detalle Compra
CREATE TABLE detalle_compra (
    id_detalle_compra INT GENERATED ALWAYS AS IDENTITY,
    id_compra INT NOT NULL,
    id_producto INT NOT NULL,
    cantidad INT NOT NULL,
    costo_unitario DECIMAL(10, 2) NOT NULL,
    CONSTRAINT pk_detalle_compra PRIMARY KEY(id_detalle_compra),
    CONSTRAINT fk_detcompra_compra FOREIGN KEY(id_compra)
        REFERENCES compra(id_compra) ON DELETE CASCADE,
    CONSTRAINT fk_detcompra_producto FOREIGN KEY(id_producto)
        REFERENCES producto(id_producto),
    CONSTRAINT ck_detcompra_cantidad CHECK(cantidad > 0),
    CONSTRAINT ck_detcompra_costo CHECK(costo_unitario >= 0)
);

-- Para cambios en el inventarios
CREATE TABLE movimiento_inventario (
    id_movimiento INT GENERATED ALWAYS AS IDENTITY,
    id_producto INT NOT NULL,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    tipo VARCHAR(10) NOT NULL,
    cantidad INT NOT NULL,
    id_detalle_venta INT NULL,
    id_detalle_compra INT NULL,
    CONSTRAINT pk_movimiento PRIMARY KEY(id_movimiento),
    CONSTRAINT fk_mov_producto FOREIGN KEY(id_producto)
        REFERENCES producto(id_producto),
    CONSTRAINT fk_mov_detalle_venta FOREIGN KEY(id_detalle_venta)
        REFERENCES detalle_venta(id_detalle_venta),
    CONSTRAINT fk_mov_detalle_compra FOREIGN KEY(id_detalle_compra)
        REFERENCES detalle_compra(id_detalle_compra),
    CONSTRAINT ck_mov_tipo CHECK(tipo IN ('ENTRADA', 'SALIDA')),
    CONSTRAINT ck_mov_cantidad CHECK(cantidad > 0),
    CONSTRAINT ck_mov_origen CHECK(id_detalle_venta IS NULL OR id_detalle_compra IS NULL)
);

CREATE INDEX idx_mov_fecha ON movimiento_inventario(fecha);
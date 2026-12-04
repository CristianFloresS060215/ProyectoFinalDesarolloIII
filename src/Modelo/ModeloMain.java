package Modelo;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ModeloMain {

    // C - Create Usuario
    public static void insertarUsuario(Connection conn, String nombre, String nombreUsuario, String contrasena, String rol, boolean activo) throws SQLException {
        CallableStatement cs = conn.prepareCall("{call sp_insert_usuario(?, ?, ?, ?, ?)}");

        cs.setString(1, nombre);
        cs.setString(2, nombreUsuario);
        cs.setString(3, contrasena);
        cs.setString(4, rol);
        cs.setBoolean(5, activo);

        cs.execute();
        cs.close();
    }

    // R - Leer Usuarios
    public List<Object[]> listarUsuarios() throws SQLException {
        List<Object[]> filas = new ArrayList<>();

        String sql = "SELECT id_usuario, nombre, nombre_usuario, rol, activo " + "FROM usuario ORDER BY id_usuario";

        try (Connection conn = ModeloLogin.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5)});
                }
            }
        }
        return filas;
    }

    // UD - Actualizar y Eliminar (cambiar usuario a inactivo) (usuarios)
    public static void actualizarUsuario(Connection conn, int idUsuario, String nombre, String nombreUsuario, String contrasena, String rol, boolean activo) throws SQLException {
        try (CallableStatement cs = conn.prepareCall(
                "{call sp_actualizar_usuario(?, ?, ?, ?, ?, ?)}")) {
            cs.setInt(1, idUsuario);
            cs.setString(2, nombre);
            cs.setString(3, nombreUsuario);
            cs.setString(4, contrasena);
            cs.setString(5, rol);
            cs.setBoolean(6, activo);
            cs.execute();
        }
    }

    // C - Crear (Categoria)
    public static void insertarCategoria(Connection conn, String nombre) throws SQLException {
        CallableStatement cs = conn.prepareCall("{call sp_insert_categoria(?)}");

        cs.setString(1, nombre);
        cs.execute();
        cs.close();
    }

    // C - Agregar (Producto)
    public static void insertarProducto(Connection conn, String nombre, BigDecimal precioVenta, BigDecimal costo, int existencia, int limiteInferior, boolean activo, int idCategoria) throws SQLException {
        CallableStatement cs = conn.prepareCall("{call sp_insert_producto(?, ?, ?, ?, ?, ?, ?)}");
        cs.setString(1, nombre);
        cs.setBigDecimal(2, precioVenta);
        cs.setBigDecimal(3, costo);
        cs.setInt(4, existencia);
        cs.setInt(5, limiteInferior);
        cs.setBoolean(6, activo);
        cs.setInt(7, idCategoria);

        cs.execute();
        cs.close();
    }

    // U - Actualizar (Producto) | C de Agregar (Compra)
    public static void insertarCompra(Connection conn, BigDecimal total, int idUsuario) throws SQLException {
        CallableStatement cs = conn.prepareCall("{call sp_insert_compra(?, ?)}");

        cs.setBigDecimal(1, total);
        cs.setInt(2, idUsuario);
        cs.execute();

        cs.close();
    }

    // Detalle de la compra
    public static void insertarDetalleCompra(Connection conn, int idCompra, int idProducto, int cantidad, BigDecimal costoUnitario) throws SQLException {
        CallableStatement cs = conn.prepareCall("{call sp_insert_detalle_compra(?, ?, ?, ?)}");

        cs.setInt(1, idCompra);
        cs.setInt(2, idProducto);
        cs.setInt(3, cantidad);
        cs.setBigDecimal(4, costoUnitario);
        cs.execute();
        cs.close();
    }

    // D - Eliminar Producto | C - Crear (Venta)
    public static void insertarVenta(Connection conn, BigDecimal total, int idUsuario) throws SQLException {
        CallableStatement cs = conn.prepareCall("{call sp_insert_venta(?, ?)}");

        cs.setBigDecimal(1, total);
        cs.setInt(2, idUsuario);
        cs.execute();
        cs.close();
    }

    //R - Ver (Productos)
    public List<Object[]> obtenerTodosLosProductos() throws SQLException {
        List<Object[]> filas = new ArrayList<>();

        String sql = "SELECT id_producto, nombre, precio_venta, costo, " + "existencia, limite_inferior, activo, id_categoria " + "FROM producto ORDER BY id_producto";

        try (Connection conn = ModeloLogin.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                filas.add(new Object[]{
                        rs.getInt("id_producto"),
                        rs.getString("nombre"),
                        rs.getBigDecimal("precio_venta"),
                        rs.getBigDecimal("costo"),
                        rs.getInt("existencia"),
                        rs.getInt("limite_inferior"),
                        rs.getBoolean("activo"),
                        rs.getInt("id_categoria")
                });
            }
        }
        return filas;
    }

    //Detalle Venta
    public static void insertarDetalleVenta(Connection conn, int idVenta, int idProducto, int cantidad, BigDecimal precioUnitario) throws SQLException {
        CallableStatement cs = conn.prepareCall("{call sp_insert_detalle_venta(?, ?, ?, ?)}");

        cs.setInt(1, idVenta);
        cs.setInt(2, idProducto);
        cs.setInt(3, cantidad);
        cs.setBigDecimal(4, precioUnitario);
        cs.execute();
        cs.close();
    }

    //R - Ver (ventas)
    public List<Object[]> obtenerTodasLasVentas() throws SQLException {
        List<Object[]> filas = new ArrayList<>();

        String sql = "SELECT id_venta, fecha, total, id_usuario " + "FROM venta ORDER BY id_venta";

        try (Connection conn = ModeloLogin.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                filas.add(new Object[]{
                        rs.getInt("id_venta"),
                        rs.getTimestamp("fecha"),
                        rs.getBigDecimal("total"),
                        rs.getInt("id_usuario")
                });
            }
        }
        return filas;
    }

    // U - Actualizar Inventario

    public static void insertarMovimientoInventario(
            Connection conn,
            int idProducto,
            String tipo,
            int cantidad,
            Integer idDetalleVenta,
            Integer idDetalleCompra) throws SQLException {

        String sql = "{call sp_insert_movimiento_inventario(?, ?, ?, ?, ?)}";

        try (CallableStatement cs = conn.prepareCall(sql)) {

            cs.setInt(1, idProducto);
            cs.setString(2, tipo);
            cs.setInt(3, cantidad);

            if (idDetalleVenta == null) {
                cs.setNull(4, Types.INTEGER);
            } else {
                cs.setInt(4, idDetalleVenta);
            }

            if (idDetalleCompra == null) {
                cs.setNull(5, Types.INTEGER);
            } else {
                cs.setInt(5, idDetalleCompra);
            }

            cs.execute();
        }
    }


    //R - Ver (Categorias)
    public List<Object[]> obtenerCategorias() throws SQLException {
        List<Object[]> filas = new ArrayList<>();

        String sql = "SELECT id_categoria, nombre " + "FROM categoria ORDER BY id_categoria";

        try (Connection conn = ModeloLogin.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                filas.add(new Object[]{
                        rs.getInt("id_categoria"),
                        rs.getString("nombre")
                });
            }
        }
        return filas;
    }

    public int obtenerIdCategoria(String nombreCategoria) throws SQLException {
        String sql = "SELECT id_categoria FROM categoria WHERE nombre = ?";

        try (Connection conn = ModeloLogin.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombreCategoria);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_categoria");
                }
            }
        }

        throw new SQLException("No se encontró la categoría: " + nombreCategoria);
    }

    //Busqueda Ids
    private List<Integer> obtenerIds(String sql) throws SQLException {
        List<Integer> ids = new ArrayList<>();

        try (Connection conn = ModeloLogin.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ids.add(rs.getInt(1));
            }
        }
        return ids;
    }

    public List<Integer> obtenerIdsUsuarios() throws SQLException {
        return obtenerIds("SELECT id_usuario FROM usuario ORDER BY id_usuario");
    }

    public List<Integer> obtenerIdsCompras() throws SQLException {
        return obtenerIds("SELECT id_compra FROM compra ORDER BY id_compra");
    }

    public List<Integer> obtenerIdsVentas() throws SQLException {
        return obtenerIds("SELECT id_venta FROM venta ORDER BY id_venta");
    }

    public List<Integer> obtenerIdsProductos() throws SQLException {
        return obtenerIds("SELECT id_producto FROM producto ORDER BY id_producto");
    }

    public List<Integer> obtenerIdsCategorias() throws SQLException {
        return obtenerIds("SELECT id_categoria FROM categoria ORDER BY id_categoria");
    }

    public List<Integer> obtenerIdsDetallesVenta() throws SQLException {
        return obtenerIds("SELECT id_detalle_venta FROM detalle_venta ORDER BY id_detalle_venta");
    }

    public List<Integer> obtenerIdsDetallesCompra() throws SQLException {
        return obtenerIds("SELECT id_detalle_compra FROM detalle_compra ORDER BY id_detalle_compra");
    }
}

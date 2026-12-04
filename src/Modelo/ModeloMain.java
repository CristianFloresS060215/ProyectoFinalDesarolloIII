package Modelo;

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
    public static void actualizarUsuario(Connection conexion, int idUsuario, String nombre, String nombreUsuario, String contrasena, String rol, boolean activo) throws SQLException {
        try (CallableStatement cs = conexion.prepareCall(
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
    public static void insertarCategoria(Connection conexion, String nombre) throws SQLException {
        CallableStatement cs = conexion.prepareCall("{call sp_insert_categoria(?)}");

        cs.setString(1, nombre);
        cs.execute();
        cs.close();
    }
}

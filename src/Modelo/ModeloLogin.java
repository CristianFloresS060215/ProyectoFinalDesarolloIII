package Modelo;

import java.sql.*;

public class ModeloLogin {

    private static final String DB_URL = "jdbc:postgresql://localhost:5432/gestion_db?escapeSyntaxCallMode=callIfNoReturn";


    private static String DB_user;
    private static String DB_password;

    public static boolean ValidarConnection(String user, String password) throws SQLException {
        try (Connection conn = DriverManager.getConnection(DB_URL, user, password)) {
            DB_user = user;
            DB_password = password;
            return true;
        }
    }

    public static Connection getConnection() throws SQLException {
        if (DB_user == null || DB_password == null) {
            throw new SQLException("No se ha establecido la conexión a PostgreSQL");
        }
        return DriverManager.getConnection(DB_URL, DB_user, DB_password);
    }

    public static boolean validarUsuario(
            String usuario, String contrasena) throws SQLException {

        String sql = "SELECT COUNT(*) FROM usuario " + "WHERE nombre_usuario = ? AND contrasena = ? AND activo = TRUE";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public static String obtenerRolUsuario(String usuario) throws SQLException {
        String sql = "SELECT rol FROM usuario " + "WHERE nombre_usuario = ? AND activo = TRUE";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("rol");
                }
            }
        }
        return null;
    }
}


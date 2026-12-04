package Modelo;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.math.BigDecimal;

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
}

package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ModeloLogin {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/hospital_db";
    private static String DB_user;
    private static String DB_password;

    public static Boolean ValidarConnection(String user, String password) throws SQLException {
        try {
            DriverManager.getConnection(DB_URL, user, password);
            DB_user = user;
            DB_password = password;
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_user, DB_password);
    }
}

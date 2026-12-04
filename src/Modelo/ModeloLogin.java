package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ModeloLogin {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/hospital_db";// <-- Coloca tu contraseña real

    public static Connection getConnection(String user, String password) throws SQLException {
        return DriverManager.getConnection(DB_URL, user, password);
    }
}

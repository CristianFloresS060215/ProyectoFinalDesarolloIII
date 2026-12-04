package Principal;

import Modelo.ModeloLogin;
import Vista.VistaLogin;
import Controlador.ControladorLogin;

import javax.swing.*;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                String usuarioBD = "postgres";
                String contrasenaBD = "6864";

                ModeloLogin.ValidarConnection(usuarioBD, contrasenaBD);

                VistaLogin vista = new VistaLogin();

                new ControladorLogin(vista);

                vista.setVisible(true);

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "No se pudo conectar con PostgreSQL:\n" + e.getMessage(), "Error de conexión", JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}

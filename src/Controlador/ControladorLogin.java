package Controlador;

import Modelo.ModeloLogin;
import Vista.VistaLogin;
import Vista.VistaAdministrador;
import Vista.VistaVentas;

import javax.swing.*;
import java.sql.SQLException;

public class ControladorLogin {

    private VistaLogin vista;

    public ControladorLogin(VistaLogin vista) {
        this.vista = vista;
        this.vista.addLoginListener(e -> iniciarSesion());
    }

    private void iniciarSesion() {

        String usuario = vista.getUsuario();
        String contrasena = vista.getContrasena();

        if (usuario.trim().isEmpty() || contrasena.isEmpty()) {
            vista.mostrarMensaje("Ingrese usuario y contraseña", "Error", 0);
            return;
        }

        try {
            if (!ModeloLogin.validarUsuario(usuario, contrasena)) {
                vista.mostrarMensaje("Usuario o contraseña incorrectos", "Error", 0);
                vista.cleanUsuario();
                vista.cleanContrasena();
                vista.focusUsuario();
                return;
            }

            String rol = ModeloLogin.obtenerRolUsuario(usuario);

            if ("ADMIN".equals(rol)) {

                VistaAdministrador admin = new VistaAdministrador();
                new ControladorAdministrador(admin);
                admin.setVisible(true);

            } else if ("VENDEDOR".equals(rol)) {

                VistaVentas ventas = new VistaVentas();

                // El controlador de ventas debe recibir también
                // el ID del usuario que inició sesión.
                // Se conectará cuando terminemos el flujo de ventas.

                ventas.setVisible(true);

            } else {
                vista.mostrarMensaje("El rol del usuario no es válido", "Error", 0);
                return;
            }

            vista.dispose();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Error al iniciar sesión:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}

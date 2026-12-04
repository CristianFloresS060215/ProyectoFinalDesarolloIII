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

        if (usuario == null || usuario.trim().isEmpty()
                || contrasena == null || contrasena.isEmpty()) {

            vista.mostrarMensaje("Ingrese usuario y contraseña");
            return;
        }

        try {
            if (ModeloLogin.validarUsuario(usuario, contrasena)) {

                String rol = ModeloLogin.obtenerRolUsuario(usuario);

                if ("ADMIN".equals(rol)) {
                    VistaAdministrador vistaAdmin = new VistaAdministrador();
                    new ControladorAdministrador(vistaAdmin);
                    vistaAdmin.setVisible(true);

                } else if ("VENDEDOR".equals(rol)) {
                    VistaVentas vistaVentas = new VistaVentas();
                    new ControladorVentas(vistaVentas);
                    vistaVentas.setVisible(true);

                } else {
                    vista.mostrarMensaje("El usuario no tiene un rol válido");
                    return;
                }

                vista.dispose();

            } else {
                vista.mostrarMensaje("Usuario o contraseña incorrectos");
                vista.limpiarCampos();
                vista.enfocarUsuario();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Error al iniciar sesión: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}

package Controlador;

import Modelo.ModeloLogin;
import Modelo.ModeloMain;
import Vista.VistaAdministrador;
import Vista.VistaUsuarios;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;

public class ControladorUsuarios {

    private VistaUsuarios vista;
    private VistaAdministrador vistaAdmin;
    private ModeloMain modelo;

    public ControladorUsuarios(VistaUsuarios vista, VistaAdministrador vistaAdmin) {
        this.vista = vista;
        this.vistaAdmin = vistaAdmin;
        this.modelo = new ModeloMain();

        this.vista.addGuardarListener(e -> guardarUsuario());
        this.vista.addRegresarListener(e -> regresar());
    }

    private void guardarUsuario() {
        String nombre = vista.getTxtNombre();
        String usuario = vista.getTxtUsuario();
        String contrasena = vista.getTxtContrasena();
        String confirmar = vista.getTxtConfirmar();
        String rol = String.valueOf(vista.getCBXROL().getSelectedItem());

        if (nombre.trim().isEmpty() || usuario.trim().isEmpty()
                || contrasena.isEmpty() || confirmar.isEmpty()) {

            JOptionPane.showMessageDialog(vista, "Complete todos los campos");
            return;
        }

        if (!contrasena.equals(confirmar)) {
            JOptionPane.showMessageDialog(vista, "Las contraseñas no coinciden");
            return;
        }

        try (Connection conn = ModeloLogin.getConnection()) {

            ModeloMain.insertarUsuario(
                    conn,
                    nombre,
                    usuario,
                    contrasena,
                    rol,
                    true
            );

            JOptionPane.showMessageDialog(vista, "Usuario registrado correctamente");

            vista.limpiarCampos();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    vista,
                    "No se pudo registrar el usuario: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void regresar() {
        vistaAdmin.setVisible(true);
        vista.dispose();
    }
}

package Controlador;

import Modelo.ModeloLogin;
import Modelo.ModeloMain;
import Vista.VistaUsuarios;
import Vista.VistaAdministrador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class ControladorUsuarios {

    private VistaUsuarios vista;
    private VistaAdministrador vistaAdmin;
    private ModeloMain modelo;

    public ControladorUsuarios(
            VistaUsuarios vista,
            VistaAdministrador vistaAdmin) {

        this.vista = vista;
        this.vistaAdmin = vistaAdmin;
        this.modelo = new ModeloMain();

        this.vista.addGuardarListener(e -> guardarUsuario());
        this.vista.addRegresarListener(e -> regresar());

        cargarUsuarios();
    }

    private void cargarUsuarios() {

        try {
            List<Object[]> usuarios = modelo.listarUsuarios();

            DefaultTableModel tabla = new DefaultTableModel(
                    new String[]{
                            "ID", "Nombre", "Usuario", "Rol", "Activo"
                    }, 0
            );

            for (Object[] usuario : usuarios) {
                tabla.addRow(usuario);
            }

            vista.setModeloTabla(tabla);

        } catch (SQLException e) {
            mostrarError("No se pudieron cargar los usuarios", e);
        }
    }

    private void guardarUsuario() {

        String nombre = vista.getTxtNombre();
        String usuario = vista.getTxtUsuario();
        String contrasena = vista.getTxtContrasena();
        String confirmar = vista.getTxtConfirmar();
        String rol = vista.getCBXROL();

        if (nombre.trim().isEmpty()
                || usuario.trim().isEmpty()
                || contrasena.isEmpty()
                || confirmar.isEmpty()) {

            JOptionPane.showMessageDialog(
                    vista, "Complete todos los campos"
            );
            return;
        }

        if (!contrasena.equals(confirmar)) {
            JOptionPane.showMessageDialog(
                    vista, "Las contraseñas no coinciden"
            );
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

            JOptionPane.showMessageDialog(
                    vista, "Usuario registrado correctamente"
            );

            vista.cleanTxtNombre();
            vista.cleanTxtUsuario();
            vista.cleanTxtContrsena();
            vista.cleanTxtConfirmar();

            cargarUsuarios();

        } catch (SQLException e) {
            mostrarError("No se pudo registrar el usuario", e);
        }
    }

    private void regresar() {
        vistaAdmin.setVisible(true);
        vista.dispose();
    }

    private void mostrarError(String mensaje, SQLException e) {
        JOptionPane.showMessageDialog(
                vista,
                mensaje + ":\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

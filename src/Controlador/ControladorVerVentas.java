package Controlador;

import Modelo.ModeloMain;
import Vista.VistaAdministrador;
import Vista.VistaVerVentas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.util.List;

public class ControladorVerVentas {

    private VistaVerVentas vista;
    private VistaAdministrador vistaAdmin;
    private ModeloMain modelo;

    public ControladorVerVentas(
            VistaVerVentas vista,
            VistaAdministrador vistaAdmin) {

        this.vista = vista;
        this.vistaAdmin = vistaAdmin;
        this.modelo = new ModeloMain();

        this.vista.addRegresarListener(e -> regresar());

        cargarVentas();
    }

    private void cargarVentas() {

        try {
            List<Object[]> ventas = modelo.obtenerTodasLasVentas();

            DefaultTableModel tabla = new DefaultTableModel(
                    new String[]{
                            "ID venta", "Fecha", "Total", "ID usuario"
                    }, 0
            );

            for (Object[] venta : ventas) {
                tabla.addRow(venta);
            }

            vista.setModeloTabla(tabla);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    vista,
                    "No se pudieron cargar las ventas:\n" + e.getMessage(),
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

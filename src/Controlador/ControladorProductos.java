package Controlador;

import Modelo.ModeloLogin;
import Modelo.ModeloMain;
import Vista.VistaProductos;
import Vista.VistaAdministrador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class ControladorProductos {

    private VistaProductos vista;
    private VistaAdministrador vistaAdmin;
    private ModeloMain modelo;

    public ControladorProductos(
            VistaProductos vista,
            VistaAdministrador vistaAdmin) {

        this.vista = vista;
        this.vistaAdmin = vistaAdmin;
        this.modelo = new ModeloMain();

        this.vista.addGuardarListener(e -> guardarProducto());
        this.vista.addVerRegresarListener(e -> regresar());

        cargarProductos();
    }

    private void cargarProductos() {

        try {
            List<Object[]> productos = modelo.obtenerTodosLosProductos();

            DefaultTableModel tabla = new DefaultTableModel(
                    new String[]{
                            "ID", "Nombre", "Precio venta", "Costo",
                            "Existencia", "Límite inferior", "Activo",
                            "ID categoría"
                    }, 0
            );

            for (Object[] producto : productos) {
                tabla.addRow(producto);
            }

            vista.setModeloTabla(tabla);

        } catch (SQLException e) {
            mostrarError("No se pudieron cargar los productos", e);
        }
    }

    private void guardarProducto() {

        try {
            String nombre = vista.getNombre();
            BigDecimal precioVenta =
                    new BigDecimal(String.valueOf(vista.getPrecioVenta()));
            BigDecimal costo =
                    new BigDecimal(String.valueOf(vista.getCosto()));
            int existencia =
                    Integer.parseInt(String.valueOf(vista.getExistencia()));
            int limiteInferior =
                    Integer.parseInt(String.valueOf(vista.getLimiteInferio()));
            String categoria = String.valueOf(vista.getCategoria());

            if (nombre == null || nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Ingrese el nombre");
                return;
            }

            if (precioVenta.signum() < 0 || costo.signum() < 0
                    || existencia < 0 || limiteInferior < 0) {
                JOptionPane.showMessageDialog(
                        vista, "Los valores no pueden ser negativos"
                );
                return;
            }

            int idCategoria = modelo.obtenerIdCategoria(categoria);

            try (Connection conn = ModeloLogin.getConnection()) {

                ModeloMain.insertarProducto(
                        conn,
                        nombre,
                        precioVenta,
                        costo,
                        existencia,
                        limiteInferior,
                        true,
                        idCategoria
                );
            }

            JOptionPane.showMessageDialog(
                    vista, "Producto registrado correctamente"
            );

            vista.cleanTxtNombre();
            vista.cleanTxTPrecioVenta();
            vista.cleanTxtCosto();
            vista.cleanTxtExistencia();
            vista.cleanTxtLimiteInferior();

            cargarProductos();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Verifique que los precios y cantidades sean números válidos"
            );
        } catch (SQLException e) {
            mostrarError("No se pudo registrar el producto", e);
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

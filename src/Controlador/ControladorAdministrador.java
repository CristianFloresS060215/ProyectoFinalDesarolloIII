package Controlador;

import Vista.*;

public class ControladorAdministrador {

    private VistaAdministrador vista;

    public ControladorAdministrador(VistaAdministrador vista) {
        this.vista = vista;

        this.vista.addLogOutListener(e -> cerrarSesion());

        this.vista.addUsuariosListener(e -> abrirUsuarios());

        this.vista.addProductoListener(e -> abrirProductos());

        this.vista.addVentasListener(e -> abrirVentas());

        this.vista.addCategoriasListener(e -> abrirCategorias());
    }

    private void cerrarSesion() {
        VistaLogin login = new VistaLogin();
        new ControladorLogin(login);
        login.setVisible(true);

        vista.dispose();
    }

    private void abrirUsuarios() {
        VistaUsuarios usuarios = new VistaUsuarios();
        new ControladorUsuarios(usuarios, vista);
        usuarios.setVisible(true);

        vista.setVisible(false);
    }

    private void abrirProductos() {
        VistaProductos productos = new VistaProductos();
        new ControladorProductos(productos, vista);
        productos.setVisible(true);

        vista.setVisible(false);
    }

    private void abrirVentas() {
        VistaVerVentas ventas = new VistaVerVentas();
        new ControladorVerVentas(ventas, vista);
        ventas.setVisible(true);

        vista.setVisible(false);
    }

    private void abrirCategorias() {
        // Falta la clase VistaCategorias en el código que compartiste.
    }
}
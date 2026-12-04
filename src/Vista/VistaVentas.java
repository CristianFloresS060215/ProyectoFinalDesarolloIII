package Vista;

import javax.swing.*;
import java.awt.*;

public class VistaVentas extends JFrame{
    private JButton BtnLogOut;
    private JLabel LBVentasMain;
    private JComboBox CBXProducto;
    private JComboBox CBXCategoria;
    private JFormattedTextField TxtCantidad;
    private JLabel LBFiltro;
    private JLabel LBProducto;
    private JLabel LBCantidad;
    private JPanel frameVentas;
    private JLabel LBPrecio;
    private JLabel LBPrecioProducto;
    private JLabel LBSub;
    private JLabel LBSubProductos;
    private JButton BtnVerDisponibilidad;
    private JButton BtnTerminar;
    private JButton BtnAgregarProducto;

    public VistaVentas() {
        super("Admisiones Hospitalarias — VistaMain (Swing + PostgreSQL)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1060, 720);
        setMinimumSize(new Dimension(940, 620));
        setLocationRelativeTo(null);
        setContentPane(frameVentas);
        setVisible(true);
    }

    static void main() {
        VistaVentas VL = new VistaVentas();
    }
}

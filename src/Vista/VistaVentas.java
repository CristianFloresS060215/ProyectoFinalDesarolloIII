package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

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

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }

    //Getters
    public String getCBXProducto(){return CBXProducto.getSelectedItem().toString();}
    public String getCBXCategoria(){return CBXCategoria.getSelectedItem().toString();}
    public String getTxtCantidad(){return TxtCantidad.getText();}

    //Setters
    public void setCBXProducto(String opcion){CBXProducto.addItem(opcion);}
    public void setLBPrecioProducto(String precio){LBPrecioProducto.setText(precio + " $");}
    public void setLBSubProductos(String subtotal){LBSubProductos.setText(subtotal + " $");}

    //Cleanes
    public void cleanTextCantidad(){TxtCantidad.setText("");}
    public void cleanCBXCategoria(){CBXCategoria.setSelectedIndex(0);}
    public void cleanCBXProducto(){CBXProducto.setSelectedIndex(0);}
    public void cleanLBPrecioProducto(){LBPrecioProducto.setText("");}
    public void cleanLBSubProducto(){LBSubProductos.setText("");}

    //Focus
    public void focusTxtCantidad(){TxtCantidad.requestFocus();}

    //Listeners
    public void addLogOutListener(ActionListener comando) {BtnLogOut.addActionListener(comando);}
    public void addVerDisponibilidadListener(ActionListener comando) {BtnVerDisponibilidad.addActionListener(comando);}
    public void addAgregarProductoListener(ActionListener comando) {BtnAgregarProducto.addActionListener(comando);}
    public void addTerminarListener(ActionListener comando) {BtnTerminar.addActionListener(comando);}
}

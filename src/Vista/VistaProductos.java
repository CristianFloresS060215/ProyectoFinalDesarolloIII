package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class VistaProductos extends JFrame{
    private JPanel frameProductos;
    private JLabel LBMain;
    private JTextField TxtNombre;
    private JComboBox CBXCAtegoria;
    private JButton BtnGuardar;
    private JLabel LBNombre;
    private JLabel LBPrecioVenta;
    private JLabel LBContasena;
    private JLabel LBConfirmar;
    private JLabel LBROL;
    private JButton BtnRegresar;
    private JTable table1;
    private JFormattedTextField TxTPrecioVenta;
    private JFormattedTextField TxtCosto;
    private JFormattedTextField TxtExistencia;
    private JCheckBox CBActivo;
    private JFormattedTextField TxtLimiteInferior;
    private JLabel LBLimiteInferior;
    private JScrollPane TablaProductos;

    public VistaProductos() {
        super("Admisiones Hospitalarias — VistaMain (Swing + PostgreSQL)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1060, 720);
        setMinimumSize(new Dimension(940, 620));
        setLocationRelativeTo(null);
        setContentPane(frameProductos);
        setVisible(true);
    }

    static void main() {
        VistaProductos VL = new VistaProductos();
    }

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }

    //Getters
    public String getNombre(){return TxtNombre.getText();}
    public String getPrecioVenta(){return TxTPrecioVenta.getText();}
    public String getCosto(){return  TxtCosto.getText();}
    public  String getExistencia(){return TxtExistencia.getText();}
    public String getLimiteInferio(){return TxtLimiteInferior.getText();}
    public String getCategoria (){return  CBXCAtegoria.getSelectedItem().toString();}

    //Setters
    public void setTxtNombre(String dato){TxtNombre.setText(dato);}
    public void setTxTPrecioVenta(String dato){TxTPrecioVenta.setText(dato);}
    public void setTxtCosto(String dato){TxtCosto.setText(dato);}
    public void setTxtExistencia(String dato){TxtExistencia.setText(dato);}
    public void setTxtLimiteInferior(String dato){TxtLimiteInferior.setText(dato);}
    public void setCBXCategoria(int dato){CBXCAtegoria.setSelectedIndex(dato);}

    //Cleaners
    public void cleanTxtNombre(){TxtNombre.setText("");}
    public void cleanTxTPrecioVenta(){TxTPrecioVenta.setText("");}
    public void cleanTxtCosto(){TxtCosto.setText("");}
    public void cleanTxtExistencia(){TxtExistencia.setText("");}
    public void cleanTxtLimiteInferior(){TxtLimiteInferior.setText("");}
    public void cleanCBXCategoria(){CBXCAtegoria.setSelectedIndex(0);}

    //Focus
    public void focusTxtNombre(){TxtNombre.requestFocus();}
    public void focusTxTPrecioVenta(){TxTPrecioVenta.requestFocus();}
    public void focusTxtCosto(){TxtCosto.requestFocus();}
    public void focusTxtExistencia(){TxtExistencia.requestFocus();}
    public void focusTxtLimiteInferior(){TxtLimiteInferior.requestFocus();}

    //Listener
    public void addVerRegresarListener(ActionListener comando) {BtnRegresar.addActionListener(comando);}
    public void addGuardarListener(ActionListener comando) {BtnGuardar.addActionListener(comando);}

    //Tabla
    public void setModeloTabla(DefaultTableModel modelo) {table1.setModel(modelo);}
}

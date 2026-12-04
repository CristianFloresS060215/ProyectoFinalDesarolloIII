package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class VistaVerVentas extends JFrame{
    private JButton BtnRegresar;
    private JTable table1;
    private JLabel LBMain;
    private JPanel frameVerVentas;

    public VistaVerVentas() {
        super("Admisiones Hospitalarias — VistaMain (Swing + PostgreSQL)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1060, 720);
        setMinimumSize(new Dimension(940, 620));
        setLocationRelativeTo(null);
        setContentPane(frameVerVentas);
        setVisible(true);
    }

    static void main() {
        VistaVerVentas VL = new VistaVerVentas();
    }

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }

    //AddListener
    public void addRegresarListener(ActionListener comando){BtnRegresar.addActionListener(comando);}

    //Tabla
    public void setModeloTabla(DefaultTableModel modelo) {table1.setModel(modelo);}
}

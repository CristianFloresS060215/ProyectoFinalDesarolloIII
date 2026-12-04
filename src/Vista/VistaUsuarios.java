package Vista;

import javax.swing.*;
import java.awt.*;

public class VistaUsuarios extends JFrame{
    private JTable table1;
    private JTextField textField1;
    private JLabel LBMain;
    private JTextField textField2;
    private JTextField textField3;
    private JTextField textField4;
    private JComboBox comboBox1;
    private JButton BtnGuardar;
    private JButton BtnActualizar;
    private JLabel LBNombre;
    private JLabel LBUsuario;
    private JLabel LBContasena;
    private JLabel LBConfirmar;
    private JLabel LBROL;
    private JPanel frameUsuarios;
    private JButton BtnRegresar;

    public VistaUsuarios() {
        super("Admisiones Hospitalarias — VistaMain (Swing + PostgreSQL)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1060, 720);
        setMinimumSize(new Dimension(940, 620));
        setLocationRelativeTo(null);
        setContentPane(frameUsuarios);
        setVisible(true);
    }

    static void main() {
        VistaUsuarios VL = new VistaUsuarios();
    }
}

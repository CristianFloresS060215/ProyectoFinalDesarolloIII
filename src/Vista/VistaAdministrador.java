package Vista;

import javax.swing.*;
import java.awt.*;

public class VistaAdministrador extends JFrame{
    private JLabel LBMain;
    private JButton BtnLogOut;
    private JButton BtnUsuarios;
    private JButton BtnProductos;
    private JButton BtnVentas;
    private JButton BtnCategorias;
    private JPanel frameAdminstrador;

    public VistaAdministrador() {
        super("Admisiones Hospitalarias — VistaMain (Swing + PostgreSQL)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1060, 720);
        setMinimumSize(new Dimension(940, 620));
        setLocationRelativeTo(null);
        setContentPane(frameAdminstrador);
        setVisible(true);
    }

    static void main() {
        VistaAdministrador VL = new VistaAdministrador();
    }
}

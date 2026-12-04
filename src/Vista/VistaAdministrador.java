package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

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

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }

    //Listeners
    public void addLogOutListener(ActionListener comando) {BtnLogOut.addActionListener(comando);}
    public void addUsuariosListener(ActionListener comando) {BtnUsuarios.addActionListener(comando);}
    public void addProductoListener(ActionListener comando) {BtnProductos.addActionListener(comando);}
    public void addCategoriasListener(ActionListener comando) {BtnCategorias.addActionListener(comando);}
    public void addVentasListener(ActionListener comando) {BtnVentas.addActionListener(comando);}
}

package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VistaLogin extends JFrame{
    private JLabel LBLoginMain;
    private JTextField TxtUsuario;
    private JPasswordField TxtContrasena;
    private JButton BtnLogin;
    private JLabel LBUsuario;
    private JLabel LBContrasena;
    private JComboBox CBXRol;
    private JLabel LBRol;
    private JPanel PanelMain;

    public VistaLogin() {
        super("Admisiones Hospitalarias — VistaMain (Swing + PostgreSQL)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1060, 720);
        setMinimumSize(new Dimension(940, 620));
        setLocationRelativeTo(null);
        setContentPane(PanelMain);
        setVisible(true);
    }

    static void main() {
        VistaLogin VL = new VistaLogin();
    }

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }

    //Getters
    public String getUsuario(){return TxtUsuario.getText();}
    public String getContrasena(){return TxtContrasena.getText();}
    public String getROL(){return CBXRol.getSelectedItem().toString();}

    //Setter
    public void setCBXRol(String ROL){CBXRol.addItem(ROL);}

    //Cleaners
    public void cleanUsuario(){TxtUsuario.setText("");}
    public void cleanContrasena(){TxtContrasena.setText("");}
    public void cleanROL(){CBXRol.setSelectedIndex(0);}

    //Focus
    public void focusUsuario(){TxtUsuario.requestFocus();}
    public void focusContrasena(){TxtContrasena.requestFocus();}

    //ActionListener
    public void addLoginListener(ActionListener comando) {BtnLogin.addActionListener(comando);}
}

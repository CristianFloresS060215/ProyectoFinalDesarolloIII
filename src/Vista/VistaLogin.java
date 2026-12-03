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

    //Getters
    public String getUsuario(){return TxtUsuario.getText();}
    public String getContrasena(){return TxtContrasena.getText();}

    //Setter
    public void BtnLoginAddActionListener(ActionListener comando){BtnLoginAddActionListener(comando);}

    //Cleaners
    public void CleanUsuario(){TxtUsuario.setText("");}
    public void CleanContrasena(){TxtContrasena.setText("");}

    //Focus
    public void FocusUsuario(){TxtUsuario.requestFocus();}
    public void FocusContrasena(){TxtContrasena.requestFocus();}
}

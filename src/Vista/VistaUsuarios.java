package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class VistaUsuarios extends JFrame{
    private JTable table1;
    private JTextField TxtNombre;
    private JLabel LBMain;
    private JTextField TxtUsuario;
    private JTextField TxtContrsena;
    private JTextField TxtConfirmar;
    private JComboBox CBXROL;
    private JButton BtnGuardar;
    private JLabel LBNombre;
    private JLabel LBUsuario;
    private JLabel LBContasena;
    private JLabel LBConfirmar;
    private JLabel LBROL;
    private JPanel frameUsuarios;
    private JButton BtnRegresar;
    private JCheckBox CBActivo;
    private JScrollPane TablaUsuarios;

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

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }

    //Getters
    public String getTxtNombre(){return TxtNombre.getText();}
    public String getTxtUsuario(){return TxtUsuario.getText();}
    public String getTxtContrasena(){return TxtContrsena.getText();}
    public String getTxtConfirmar(){return TxtConfirmar.getText();}
    public String getCBXROL(){return CBXROL.getSelectedItem().toString();}

    //Setters
    public void setTxtNombre(String nombre){TxtNombre.setText(nombre);}
    public void setTxtUsuario(String usuario){TxtUsuario.setText(usuario);}
    public void setTxtContrsena(String contrasena){TxtContrsena.setText(contrasena);}
    public void setTxtConfirmar(String confirmar){TxtConfirmar.setText(confirmar);}
    public void setCBXROL(int ROL){CBXROL.setSelectedIndex(ROL);}

    //Cleaners
    public void cleanTxtNombre(){TxtNombre.setText("");}
    public void cleanTxtUsuario(){TxtUsuario.setText("");}
    public void cleanTxtContrsena(){TxtContrsena.setText("");}
    public void cleanTxtConfirmar(){TxtConfirmar.setText("");}
    public void cleanCBXROL(){CBXROL.setSelectedIndex(0);}

    //Focus
    public void focusTxtNombre(){TxtNombre.requestFocus();}
    public void focusTxtUsuario(){TxtUsuario.requestFocus();}
    public void focusTxtContrsena(){TxtContrsena.requestFocus();}
    public void focusTxtConfirmar(){TxtConfirmar.requestFocus();}

    //Action Listener
    public void addRegresarListener(ActionListener comando) {BtnRegresar.addActionListener(comando);}
    public void addGuardarListener(ActionListener comando) {BtnGuardar.addActionListener(comando);}

    //Tabla
    public void setModeloTabla(DefaultTableModel modelo) {table1.setModel(modelo);}
}

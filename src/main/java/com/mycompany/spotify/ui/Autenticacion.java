
package com.mycompany.spotify.ui;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Autenticacion extends JDialog {
    private int valido = 0; // 0 = sin verificar, 1 = correcto, -1 = incorrecto
    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private JButton btnAceptar;

    public Autenticacion(JFrame parent) {
        super(parent, "Verificación", true); // true = modal
        setSize(300, 180);
        setLayout(null);
        setLocationRelativeTo(parent);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(20, 20, 80, 25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(100, 20, 150, 25);
        add(txtUsuario);

        JLabel lblClave = new JLabel("Clave:");
        lblClave.setBounds(20, 50, 80, 25);
        add(lblClave);

        txtClave = new JPasswordField();
        txtClave.setBounds(100, 50, 150, 25);
        add(txtClave);

        btnAceptar = new JButton("Aceptar");
        btnAceptar.setBounds(100, 90, 100, 25);
        add(btnAceptar);

        btnAceptar.addActionListener(e -> verificar());
    }

    private void verificar() {
        String usuarioCorrecto = "Admin123";
        String claveCorrecta = "Bolsi25/";

        String usuarioIngresado = txtUsuario.getText();
        String claveIngresada = new String(txtClave.getPassword());

        if(usuarioIngresado.equals(usuarioCorrecto) && claveIngresada.equals(claveCorrecta)) {
            valido = 1;
            dispose(); // cierra el diálogo
        } else {
            valido = -1;
            JOptionPane.showMessageDialog(this, "Usuario o clave incorrectos");
        }
    }

    public int getValido() {
        return valido;
    }
}
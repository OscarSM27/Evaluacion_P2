package SourcePackages.Interfaces;

import SourcePackages.Integradora.main;
import java.awt.GridLayout;
import javax.swing.*;

public class Login extends javax.swing.JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar, btnLimpiar;

    public Login() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Login - Sistema de Ventas");
        setSize(350, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        // JLabels y JTextFields solicitados
        add(new JLabel("   Usuario:"));
        txtUsuario = new JTextField();
        add(txtUsuario);

        add(new JLabel("   Contraseña:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        btnIngresar = new JButton("Ingresar");
        btnLimpiar = new JButton("Limpiar");
        add(btnIngresar);
        add(btnLimpiar);

        // Acción del botón Limpiar
        btnLimpiar.addActionListener(evt -> {
            txtUsuario.setText("");
            txtPassword.setText("");
        });

        // Acción del botón Ingresar
        btnIngresar.addActionListener(evt -> btnIngresarActionPerformed(evt));
    }

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {
        String usuario = txtUsuario.getText();
        String password = new String(txtPassword.getPassword());

        if (usuario.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete ambos campos.");
            return;
        }

        // Instanciamos la clase de lógica principal según tu manual
        main m = new main();
        String rol = m.consultarTipoUsuario(usuario, password);

        if (rol != null) {
            JOptionPane.showMessageDialog(this, "Bienvenido.\nTipo de usuario: " + rol);
            
            // Abre el Menú Principal y cierra el Login
            new MenuPrincipal().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
        }
    }
}

package SourcePackages.Interfaces;

import javax.swing.*;
import java.awt.FlowLayout;

public class MenuPrincipal extends javax.swing.JFrame {

    public MenuPrincipal() {
        setTitle("Menú Principal - Sistema de Control");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        // Botones del menú para los módulos integradores del semestre
        JButton btnUsuarios = new JButton("Administrar Usuarios");
        JButton btnClientes = new JButton("Clientes");
        JButton btnCategorias = new JButton("Categorías");
        JButton btnProductos = new JButton("Productos (Inventario)");
        JButton btnVentas = new JButton("Nueva Venta");

        add(btnUsuarios);
        add(btnClientes);
        add(btnCategorias);
        add(btnProductos);
        add(btnVentas);

        // Aquí vincularías cada botón a su correspondiente interfaz del CRUD
        btnProductos.addActionListener(e -> {
             JOptionPane.showMessageDialog(this, "Abriendo CRUD de Productos con JTable y JComboBox...");
             // new CRUDProductos().setVisible(true);
        });
        // Acción para abrir Categorías
        btnCategorias.addActionListener(e -> {
            new SourcePackages.Interfaces.CRUDCategorias().setVisible(true);
        });

        // Acción para abrir Clientes
        btnClientes.addActionListener(e -> {
            new SourcePackages.Interfaces.CRUDClientes().setVisible(true);
        });

        // Acción para abrir Productos
        btnProductos.addActionListener(e -> {
            new SourcePackages.Interfaces.CRUDProductos().setVisible(true);
        });
    }
}
package SourcePackages.Interfaces;

import SourcePackages.Integradora.MetodosClientes;
import javax.swing.*;
import java.awt.*;

public class CRUDClientes extends JFrame {
    private JTextField txtId, txtNombre, txtTelefono, txtCorreo;
    private JTable tabla;
    private JButton btnGuardar, btnActualizar, btnEliminar, btnLimpiar;
    private final MetodosClientes mc = new MetodosClientes();

    public CRUDClientes() {
        setTitle("Administración de Clientes");
        setSize(650, 360);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 5));
        panelForm.add(new JLabel("  ID:"));
        txtId = new JTextField();
        txtId.setEditable(false);
        panelForm.add(txtId);

        panelForm.add(new JLabel("  Nombre:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("  Teléfono:"));
        txtTelefono = new JTextField();
        panelForm.add(txtTelefono);

        panelForm.add(new JLabel("  Correo:"));
        txtCorreo = new JTextField();
        panelForm.add(txtCorreo);
        add(panelForm, BorderLayout.NORTH);

        tabla = new JTable();
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());
        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        add(panelBotones, BorderLayout.SOUTH);

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    txtId.setText(tabla.getValueAt(fila, 0).toString());
                    txtNombre.setText(tabla.getValueAt(fila, 1).toString());
                    txtTelefono.setText(tabla.getValueAt(fila, 2).toString());
                    txtCorreo.setText(tabla.getValueAt(fila, 3).toString());
                }
            }
        });

        btnGuardar.addActionListener(e -> {
            if (mc.guardar(txtNombre.getText(), txtTelefono.getText(), txtCorreo.getText())) {
                refresh();
                limpiar();
            }
        });

        btnActualizar.addActionListener(e -> {
            if (!txtId.getText().isEmpty() && mc.actualizar(Integer.parseInt(txtId.getText()), txtNombre.getText(), txtTelefono.getText(), txtCorreo.getText())) {
                refresh();
                limpiar();
            }
        });

        btnEliminar.addActionListener(e -> {
            if (!txtId.getText().isEmpty() && mc.eliminar(Integer.parseInt(txtId.getText()))) {
                refresh();
                limpiar();
            }
        });

        btnLimpiar.addActionListener(e -> limpiar());

        refresh();
    }

    private void refresh() {
        tabla.setModel(mc.listar());
    }

    private void limpiar() {
        txtId.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
    }
}
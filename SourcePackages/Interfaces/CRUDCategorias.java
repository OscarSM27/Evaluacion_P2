package SourcePackages.Interfaces;

import SourcePackages.Integradora.MetodosCategorias;
import javax.swing.*;
import java.awt.*;

public class CRUDCategorias extends JFrame {
    private JTextField txtId, txtNombreCategoria;
    private JTable tabla;
    private JButton btnGuardar, btnActualizar, btnEliminar, btnLimpiar;
    private final MetodosCategorias mc = new MetodosCategorias();

    public CRUDCategorias() {
        setTitle("Administración de Categorías");
        setSize(650, 320);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelForm = new JPanel(new GridLayout(2, 2, 5, 5));
        panelForm.add(new JLabel("  ID:"));
        txtId = new JTextField();
        txtId.setEditable(false);
        panelForm.add(txtId);

        panelForm.add(new JLabel("  Nombre de categoría:"));
        txtNombreCategoria = new JTextField();
        panelForm.add(txtNombreCategoria);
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
                    txtNombreCategoria.setText(tabla.getValueAt(fila, 1).toString());
                }
            }
        });

        btnGuardar.addActionListener(e -> {
            if (mc.guardar(txtNombreCategoria.getText())) {
                refresh();
                limpiar();
            }
        });

        btnActualizar.addActionListener(e -> {
            if (!txtId.getText().isEmpty() && mc.actualizar(Integer.parseInt(txtId.getText()), txtNombreCategoria.getText())) {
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
        txtNombreCategoria.setText("");
    }
}

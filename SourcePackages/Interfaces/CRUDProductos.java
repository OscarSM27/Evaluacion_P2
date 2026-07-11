package SourcePackages.Interfaces;

import SourcePackages.Integradora.ComboItem;
import SourcePackages.Integradora.MetodosProductos;
import javax.swing.*;
import java.awt.*;

public class CRUDProductos extends JFrame {
    private JTextField txtId, txtNombre, txtPrecio, txtExistencia;
    private JComboBox<ComboItem> comboCategorias;
    private JTable tabla;
    private JButton btnGuardar, btnActualizar, btnEliminar, btnLimpiar;
    private final MetodosProductos mp = new MetodosProductos();

    public CRUDProductos() {
        setTitle("Inventario de Productos");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelForm = new JPanel(new GridLayout(5, 2, 5, 5));
        panelForm.add(new JLabel("  ID:"));
        txtId = new JTextField();
        txtId.setEditable(false);
        panelForm.add(txtId);

        panelForm.add(new JLabel("  Nombre del Producto:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("  Precio ($):"));
        txtPrecio = new JTextField();
        panelForm.add(txtPrecio);

        panelForm.add(new JLabel("  Existencia:"));
        txtExistencia = new JTextField();
        panelForm.add(txtExistencia);

        panelForm.add(new JLabel("  Categoría:"));
        comboCategorias = new JComboBox<>();
        panelForm.add(comboCategorias);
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
                    txtPrecio.setText(tabla.getValueAt(fila, 2).toString());
                    txtExistencia.setText(tabla.getValueAt(fila, 3).toString());
                    String catNombre = tabla.getValueAt(fila, 4).toString();
                    for (int i = 0; i < comboCategorias.getItemCount(); i++) {
                        if (comboCategorias.getItemAt(i).toString().equals(catNombre)) {
                            comboCategorias.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            }
        });

        btnGuardar.addActionListener(e -> {
            ComboItem item = (ComboItem) comboCategorias.getSelectedItem();
            if (item != null && mp.guardar(txtNombre.getText(), Double.parseDouble(txtPrecio.getText()), Integer.parseInt(txtExistencia.getText()), item.getId())) {
                refresh();
                limpiar();
            }
        });

        btnActualizar.addActionListener(e -> {
            ComboItem item = (ComboItem) comboCategorias.getSelectedItem();
            if (!txtId.getText().isEmpty() && item != null && mp.actualizar(Integer.parseInt(txtId.getText()), txtNombre.getText(), Double.parseDouble(txtPrecio.getText()), Integer.parseInt(txtExistencia.getText()), item.getId())) {
                refresh();
                limpiar();
            }
        });

        btnEliminar.addActionListener(e -> {
            if (!txtId.getText().isEmpty() && mp.eliminar(Integer.parseInt(txtId.getText()))) {
                refresh();
                limpiar();
            }
        });

        btnLimpiar.addActionListener(e -> limpiar());

        refresh();
    }

    private void refresh() {
        tabla.setModel(mp.listar());
        mp.cargarCategoriasCombo(comboCategorias);
    }

    private void limpiar() {
        txtId.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtExistencia.setText("");
    }
}
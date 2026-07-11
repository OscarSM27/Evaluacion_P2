package SourcePackages.Integradora;

import SourcePackages.database.conexion;
import java.sql.*;
import javax.swing.JComboBox;
import javax.swing.table.DefaultTableModel;

public class MetodosProductos {
    private final conexion c = new conexion();

    public boolean guardar(String nombreProducto, double precio, int existencia, int idCategoria) {
        String sql = "INSERT INTO Productos (nombre_producto, precio, existencia, id_caegoria) VALUES (?, ?, ?, ?)";
        try (Connection con = c.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombreProducto);
            ps.setDouble(2, precio);
            ps.setInt(3, existencia);
            ps.setInt(4, idCategoria);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar producto: " + e.getMessage());
            return false;
        }
    }

    public DefaultTableModel listar() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Producto", "Precio", "Existencia", "Categoría"}, 0);
        String sql = "SELECT p.id_producto, p.nombre_producto, p.precio, p.existencia, c.nombre_categoria AS categoria " +
                     "FROM Productos p INNER JOIN Categorias c ON p.id_caegoria = c.id_categoria";
        try (Connection con = c.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("id_producto"), rs.getString("nombre_producto"), rs.getDouble("precio"), rs.getInt("existencia"), rs.getString("categoria")});
            }
        } catch (SQLException e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        }
        return modelo;
    }

    public void cargarCategoriasCombo(JComboBox<ComboItem> combo) {
        combo.removeAllItems();
        String sql = "SELECT id_categoria, nombre_categoria FROM Categorias";
        try (Connection con = c.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                combo.addItem(new ComboItem(rs.getInt("id_categoria"), rs.getString("nombre_categoria")));
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar categorías: " + e.getMessage());
        }

        if (combo.getItemCount() > 0) {
            combo.setSelectedIndex(0);
        }
    }

    public boolean actualizar(int id, String nombreProducto, double precio, int existencia, int idCategoria) {
        String sql = "UPDATE Productos SET nombre_producto=?, precio=?, existencia=?, id_caegoria=? WHERE id_producto=?";
        try (Connection con = c.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombreProducto);
            ps.setDouble(2, precio);
            ps.setInt(3, existencia);
            ps.setInt(4, idCategoria);
            ps.setInt(5, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM Productos WHERE id_producto=?";
        try (Connection con = c.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }
}
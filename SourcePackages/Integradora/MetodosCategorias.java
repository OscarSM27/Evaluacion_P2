package SourcePackages.Integradora;

import SourcePackages.database.conexion;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class MetodosCategorias {
    private final conexion c = new conexion();

    public boolean guardar(String nombreCategoria) {
        String sql = "INSERT INTO Categorias (nombre_categoria) VALUES (?)";
        try (Connection con = c.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombreCategoria);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar categoría: " + e.getMessage());
            return false;
        }
    }

    public DefaultTableModel listar() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Nombre"}, 0);
        String sql = "SELECT id_categoria, nombre_categoria FROM Categorias";
        try (Connection con = c.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("id_categoria"), rs.getString("nombre_categoria")});
            }
        } catch (SQLException e) {
            System.out.println("Error al listar categorías: " + e.getMessage());
        }
        return modelo;
    }

    public boolean actualizar(int id, String nombreCategoria) {
        String sql = "UPDATE Categorias SET nombre_categoria=? WHERE id_categoria=?";
        try (Connection con = c.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombreCategoria);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar categoría: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM Categorias WHERE id_categoria=?";
        try (Connection con = c.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar categoría: " + e.getMessage());
            return false;
        }
    }
}
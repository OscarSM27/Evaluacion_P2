package SourcePackages.Integradora;

import SourcePackages.database.conexion;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class MetodosClientes {
    private final conexion c = new conexion();

    public boolean guardar(String nombre, String telefono, String correo) {
        String sql = "INSERT INTO Clientes (nombre, telefono, correo) VALUES (?, ?, ?)";
        try (Connection con = c.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, telefono);
            ps.setString(3, correo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar cliente: " + e.getMessage());
            return false;
        }
    }

    public DefaultTableModel listar() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Teléfono", "Correo"}, 0);
        String sql = "SELECT id_cliente, nombre, telefono, correo FROM Clientes";
        try (Connection con = c.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("id_cliente"), rs.getString("nombre"), rs.getString("telefono"), rs.getString("correo")});
            }
        } catch (SQLException e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
        }
        return modelo;
    }

    public boolean actualizar(int id, String nombre, String telefono, String correo) {
        String sql = "UPDATE Clientes SET nombre=?, telefono=?, correo=? WHERE id_cliente=?";
        try (Connection con = c.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, telefono);
            ps.setString(3, correo);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM Clientes WHERE id_cliente=?";
        try (Connection con = c.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente: " + e.getMessage());
            return false;
        }
    }
}
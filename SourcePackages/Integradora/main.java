package SourcePackages.Integradora;

import SourcePackages.database.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class main {
    
    // Método para arrancar la aplicación abriendo el Login directamente
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new SourcePackages.Interfaces.Login().setVisible(true);
        });
    }

    public String consultarTipoUsuario(String usuario, String password) {
        String tipo = null;
        try {
            conexion c = new conexion();
            Connection con = c.getConnection();
            
            String sql = "SELECT t.descripcion FROM USUARIOS u " +
                         "INNER JOIN TipoUsuarios t ON u.id_tipo=t.id_tipo " +
                         "WHERE u.usuario=? AND u.contrasenia=?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                tipo = rs.getString("descripcion");
            }
            
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
        return tipo;
    }
}
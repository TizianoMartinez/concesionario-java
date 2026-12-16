package dao;

import conexion.Conexion;
import modelos.marca;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MarcaDAO {
    // LISTAR MARCAS
    public List<marca> listar() {

        List<marca> lista = new ArrayList<>();

      String sql = "SELECT * FROM marcas ORDER BY id ASC";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                marca marca = new marca(
                    rs.getInt("id"),
                    rs.getString("nombre")
                );

                lista.add(marca);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar marcas: " + e.getMessage());
        }

        return lista;
    }

    // REGISTRAR MARCA
    public boolean registrar(marca marca) {

        String sql = "INSERT INTO marcas (nombre) VALUES (?)";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, marca.getNombre());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar marca: " + e.getMessage());
            return false;
        }
    }
    
    public boolean actualizar(marca marca) {

    String sql = "UPDATE marcas SET nombre = ? WHERE id = ?";

    try (Connection cn = Conexion.conectar();
         PreparedStatement ps = cn.prepareStatement(sql)) {

        ps.setString(1, marca.getNombre());
        ps.setInt(2, marca.getId());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error al actualizar marca: " + e.getMessage());
        return false;
    }
}
    public boolean eliminar(int id) {

    String sql = "DELETE FROM marcas WHERE id = ?";

    try (Connection cn = Conexion.conectar();
         PreparedStatement ps = cn.prepareStatement(sql)) {

        ps.setInt(1, id);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error al eliminar marca: " + e.getMessage());
        return false;
    }
}
    
    public int obtenerIdPorNombre(String nombre) {

    String sql = "SELECT id FROM marcas WHERE nombre = ?";

    try (Connection cn = Conexion.conectar();
         PreparedStatement ps = cn.prepareStatement(sql)) {

        ps.setString(1, nombre);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("id");
            }
        }

    } catch (SQLException e) {
        System.out.println("Error al buscar marca: " + e.getMessage());
    }

    return -1;
}
    
}

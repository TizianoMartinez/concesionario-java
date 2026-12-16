package dao;

import conexion.Conexion;
import modelos.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    // LISTAR VEHICULOS
    public List<Vehiculo> listar() {

        List<Vehiculo> lista = new ArrayList<>();

        String sql = "SELECT * FROM vehiculos ORDER BY id ASC";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Vehiculo vehiculo = new Vehiculo(
                    rs.getInt("id"),
                    rs.getString("modelo"),
                    rs.getString("version"),
                    rs.getInt("anio"),
                    rs.getInt("kilometraje"),
                    rs.getDouble("precio"),
                    rs.getString("estado"),
                    rs.getInt("marca_id")
                );

                lista.add(vehiculo);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar vehículos: " + e.getMessage());
        }

        return lista;
    }

    // REGISTRAR VEHICULO
    public boolean registrar(Vehiculo vehiculo) {

        String sql = "INSERT INTO vehiculos "
                + "(modelo, version, anio, kilometraje, precio, estado, marca_id) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, vehiculo.getModelo());
            ps.setString(2, vehiculo.getVersion());
            ps.setInt(3, vehiculo.getAnio());
            ps.setInt(4, vehiculo.getKilometraje());
            ps.setDouble(5, vehiculo.getPrecio());
            ps.setString(6, vehiculo.getEstado());
            ps.setInt(7, vehiculo.getMarcaId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar vehículo: " + e.getMessage());
            return false;
        }
    }
    
    public List<Object[]> listarConMarca() {

    List<Object[]> lista = new ArrayList<>();

    String sql = "SELECT v.id, v.modelo, v.version, "
            + "v.anio, v.kilometraje, v.precio, "
            + "v.estado, m.nombre AS marca "
            + "FROM vehiculos v "
            + "INNER JOIN marcas m ON v.marca_id = m.id "
            + "ORDER BY v.id ASC";

    try (Connection cn = Conexion.conectar();
         PreparedStatement ps = cn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Object[] fila = {
                rs.getInt("id"),
                rs.getString("modelo"),
                rs.getString("version"),
                rs.getInt("anio"),
                rs.getInt("kilometraje"),
                rs.getBigDecimal("precio"),
                rs.getString("estado"),
                rs.getString("marca")
            };

            lista.add(fila);
        }

    } catch (SQLException e) {
        System.out.println("Error al listar vehículos: " + e.getMessage());
    }

    return lista;
}
    // Metodo update!
    public boolean actualizar(Vehiculo vehiculo) {

        // Codigo SQL actualizar vehiculo de la tabla
    String sql = "UPDATE vehiculos SET "
            + "modelo = ?, "
            + "version = ?, "
            + "anio = ?, "
            + "kilometraje = ?, "
            + "precio = ?, "
            + "estado = ?, "
            + "marca_id = ? "
            + "WHERE id = ?";

    try (Connection cn = Conexion.conectar();
         PreparedStatement ps = cn.prepareStatement(sql)) {

        ps.setString(1, vehiculo.getModelo());
        ps.setString(2, vehiculo.getVersion());
        ps.setInt(3, vehiculo.getAnio());
        ps.setInt(4, vehiculo.getKilometraje());
        ps.setDouble(5, vehiculo.getPrecio());
        ps.setString(6, vehiculo.getEstado());
        ps.setInt(7, vehiculo.getMarcaId());
        ps.setInt(8, vehiculo.getId());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error al actualizar vehículo: " + e.getMessage());
        return false;
    }
}
    
    public boolean eliminar(int id) {
    String sql = "DELETE FROM vehiculos WHERE id = ?";

    try (Connection cn = Conexion.conectar();
         PreparedStatement ps = cn.prepareStatement(sql)) {

        ps.setInt(1, id);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error al eliminar vehículo: " + e.getMessage());
        return false;
    }
}
    // Metodo para busqueda de Vehiculos
public List<Object[]> buscar(String texto, String marca) {

    List<Object[]> lista = new ArrayList<>();

    String sql = "SELECT v.id, v.modelo, v.version, "
            + "v.anio, v.kilometraje, v.precio, "
            + "v.estado, m.nombre AS marca "
            + "FROM vehiculos v "
            + "INNER JOIN marcas m ON v.marca_id = m.id "
            + "WHERE (v.modelo LIKE ? OR m.nombre LIKE ?) "
            + "AND (? = 'Todas las marcas' OR m.nombre = ?) "
            + "ORDER BY v.id ASC";

    try (Connection cn = Conexion.conectar();
         PreparedStatement ps = cn.prepareStatement(sql)) {

        ps.setString(1, "%" + texto + "%");
        ps.setString(2, "%" + texto + "%");
        ps.setString(3, marca);
        ps.setString(4, marca);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Object[] fila = {
                rs.getInt("id"),
                rs.getString("modelo"),
                rs.getString("version"),
                rs.getInt("anio"),
                rs.getInt("kilometraje"),
                rs.getBigDecimal("precio"),
                rs.getString("estado"),
                rs.getString("marca")
            };

            lista.add(fila);
        }

    } catch (SQLException e) {
        System.out.println("Error al buscar vehículos: " + e.getMessage());
    }

    return lista;
}
    
    
}
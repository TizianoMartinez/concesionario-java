
package conexion;

import java.sql.Connection;
import java.sql.SQLException;

public class ProbarConexion {

    public void main(String[] args) {

        Connection cn = Conexion.conectar();

        if (cn != null) {
            System.out.println("Base de datos conectada correctamente");

            try {
                cn.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("No se pudo conectar");
        }
    }
}

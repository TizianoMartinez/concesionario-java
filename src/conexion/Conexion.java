package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL =
        "jdbc:mysql://localhost:3306/concesionaria";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection conectar() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conexion = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("Conexion exitosa con MySQL");

            return conexion;

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Error al conectar: " + e.getMessage());

            return null;
        }
    }
}
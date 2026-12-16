import dao.VehiculoDAO;
import modelos.Vehiculo;

public class ProbarVehiculo {

    public void main(String[] args) {

        VehiculoDAO dao = new VehiculoDAO();

        for (Vehiculo v : dao.listar()) {

            System.out.println(
                "ID: " + v.getId()
                + " - Modelo: " + v.getModelo()
                + " - Año: " + v.getAnio()
                + " - Precio: " + v.getPrecio()
            );
        }
    }
}
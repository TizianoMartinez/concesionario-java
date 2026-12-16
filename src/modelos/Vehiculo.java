package modelos;

public class Vehiculo {

    private int id;
    private String modelo;
    private String version;
    private int anio;
    private int kilometraje;
    private double precio;
    private String estado;
    private int marcaId;

    public Vehiculo() {
    }

    public Vehiculo(int id, String modelo, String version,
                    int anio, int kilometraje, double precio,
                    String estado, int marcaId) {

        this.id = id;
        this.modelo = modelo;
        this.version = version;
        this.anio = anio;
        this.kilometraje = kilometraje;
        this.precio = precio;
        this.estado = estado;
        this.marcaId = marcaId;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getMarcaId() {
        return marcaId;
    }

    public void setMarcaId(int marcaId) {
        this.marcaId = marcaId;
    }
}
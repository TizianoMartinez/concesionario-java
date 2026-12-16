package modelos;

public class marca {
    private int id;
    private String nombre;

    public marca(){
        
    }
    public marca(int id, String nombre){
        this.id = id;
        this.nombre = nombre;
    }
    
    public marca(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
    
    
}

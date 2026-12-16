import dao.MarcaDAO;
import modelos.marca;

public class ProbarMarca {
    public void main (String[] args){
        MarcaDAO dao = new MarcaDAO();
        for (marca marca : dao.listar()){
            System.out.println(
            "ID: " + marca.getId()
            + " - Marca: " + marca.getNombre()
            
            );
        }
    }
}

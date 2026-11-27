package proyectofinal;

import java.util.List;

public interface IMaterialDAO {
    boolean registrarMaterial(Material m);
    List<Material> listarMateriales();
    List<Material> buscarCatalogo(String texto, String tipo);
    boolean eliminarMaterial(int codigo);
}
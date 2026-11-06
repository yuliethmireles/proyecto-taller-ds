package datos.interfacesdaos;

import infraestructura.dtos.ProductoDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IProductoDAO {

    public void guardarProducto(ProductoDTO producto);

    public ProductoDTO consultarPorCodigo(int codigo);

    public List<ProductoDTO> buscarPorNombre(String nombre);

    public void actualizarProducto(ProductoDTO producto);
}

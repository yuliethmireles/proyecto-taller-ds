package producto;

import infraestructura.dtos.ProductoDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IProductoBO {
    public ProductoDTO obtenerCodigoProducto(String codigo) throws Exception;
    public List<ProductoDTO> buscarProductoNombre(String nombre) throws Exception;
    public void registrarProducto(ProductoDTO producto) throws Exception;
    public void eliminarProducto(String codigo) throws Exception;
    public void actualizarProducto(ProductoDTO producto)throws Exception;
    public List<ProductoDTO> consultarTodos();
    
}

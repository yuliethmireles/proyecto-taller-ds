package producto;

import infraestructura.dtos.ProductoDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IFachadaProducto {
    public ProductoDTO obtenerProductoCodigo(String codigo)throws Exception;
    public List<ProductoDTO> buscarProductoNombre(String nombre)throws Exception;
    public void registrarProducto(ProductoDTO dto)throws Exception;
    public void actualizarProducto(ProductoDTO dto)throws Exception;
    public void eliminarProducto(String codigo)throws Exception;
    public List<ProductoDTO> consultarTodos();
    
}

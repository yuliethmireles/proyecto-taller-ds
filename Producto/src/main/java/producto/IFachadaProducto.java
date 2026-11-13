package producto;

import infraestructura.dtos.ProductoDTO;

/**
 *
 * @author Gael Galaviz
 */
public interface IFachadaProducto {
    public ProductoDTO obtenerProductoCodigo(Long codigo)throws Exception;
    public ProductoDTO buscarProductoNombre(String nombre)throws Exception;
    public void registrarProducto(ProductoDTO dto)throws Exception;
    public void actualizarProducto(ProductoDTO dto)throws Exception;
    public void eliminarProducto(Long idProducto)throws Exception;
    
}

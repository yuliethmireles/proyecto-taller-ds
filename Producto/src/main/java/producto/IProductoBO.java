package producto;

import infraestructura.dtos.ProductoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IProductoBO {
    public ProductoDTO obtenerCodigoProducto(Long codigo) throws Exception;
    public ProductoDTO buscarProductoNombre(String nombre) throws Exception;
    public void registrarProducto(ProductoDTO producto) throws Exception;
    public void eliminarProducto(Long codigo) throws Exception;
    public void actualizarProducto(ProductoDTO producto)throws Exception;
    
}

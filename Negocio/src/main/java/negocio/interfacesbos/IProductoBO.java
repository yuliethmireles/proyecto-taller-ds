package negocio.interfacesbos;

import infraestructura.dtos.ProductoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IProductoBO {
    public ProductoDTO obtenerCodigoProducto(int codigo);
    public ProductoDTO buscarProductoNombre(String nombre);
    public void registrarProducto(ProductoDTO producto);
    public void eliminarProducto(int codigo);
    public void actualizarProducto(ProductoDTO producto);
    
}

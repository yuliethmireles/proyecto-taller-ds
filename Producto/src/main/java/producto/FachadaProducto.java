package producto;

import infraestructura.dtos.ProductoDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FachadaProducto implements IFachadaProducto{

    private final IProductoBO productos;

    public FachadaProducto() {
        this.productos = new ProductoBO();
    }
    
    public FachadaProducto(IProductoBO productos) {
        this.productos = productos;
    }

    @Override
    public ProductoDTO obtenerProductoCodigo(String codigo) throws Exception{
        return productos.obtenerCodigoProducto(codigo);
    }

    @Override
    public List<ProductoDTO> buscarProductoNombre(String nombre) throws Exception{
        return productos.buscarProductoNombre(nombre);
    }

    @Override
    public void registrarProducto(ProductoDTO dto)throws Exception {
        productos.registrarProducto(dto);
    }

    @Override
    public void actualizarProducto(ProductoDTO dto)throws Exception {
        productos.actualizarProducto(dto);
    }

    @Override
    public void eliminarProducto(String idProducto) throws Exception{
        productos.eliminarProducto(idProducto);
    }
    
    @Override
    public List<ProductoDTO> consultarTodos() {
        return productos.consultarTodos();
    }

  
}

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

    /**
     * Permite consultar un producto en base a su codigo
     * @param codigo recibe el codigo del producto 
     * @return el producto si es que se encontro
     * @throws Exception 
     */
    @Override
    public ProductoDTO obtenerProductoCodigo(String codigo) throws Exception{
        return productos.obtenerCodigoProducto(codigo);
    }

    /**
     * Permite buscar un producto en base a su nombre
     * @param nombre recibe el nombre del producto a buscar 
     * @return una lista de productos
     * @throws Exception 
     */
    @Override
    public List<ProductoDTO> buscarProductoNombre(String nombre) throws Exception{
        return productos.buscarProductoNombre(nombre);
    }

    /**
     * Permite registrar un nuevo producto 
     * @param dto recibe el producto con sus respectivos valores a guardar
     * @throws Exception 
     */
    @Override
    public void registrarProducto(ProductoDTO dto)throws Exception {
        productos.registrarProducto(dto);
    }

    /**
     * Permite actualizar un producto 
     * @param dto recibe un producto con sus respectivos valores nuevos
     * @throws Exception 
     */
    @Override
    public void actualizarProducto(ProductoDTO dto)throws Exception {
        productos.actualizarProducto(dto);
    }

    /**
     * Permite eliminar un producto en base a su codigo
     * @param idProducto recibe el codigo del producto
     * @throws Exception 
     */
    @Override
    public void eliminarProducto(String idProducto) throws Exception{
        productos.eliminarProducto(idProducto);
    }
    
    /**
     * Permite consultar todos los productos registrados
     * @return 
     */
    @Override
    public List<ProductoDTO> consultarTodos() {
        return productos.consultarTodos();
    }

  
}

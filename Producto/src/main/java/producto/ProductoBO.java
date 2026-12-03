package producto;

import datos.daos.ProductoDAO;
import datos.dominio.Producto;
import datos.interfacesdaos.IProductoDAO;
import infraestructura.dtos.ProductoDTO;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ProductoBO implements IProductoBO {
    private final IProductoDAO productoDAO;
    
    public ProductoBO() {
        this.productoDAO = new ProductoDAO();
    }

    /**
     * Permite consultar un producto en base a su codigo
     * @param codigo recibe el codigo del producto 
     * @return el producto si es que se encontro
     * @throws Exception 
     */
    @Override
    public ProductoDTO obtenerCodigoProducto(String codigo) throws Exception{
        Producto entidad = productoDAO.consultarPorCodigo(codigo);
        if(entidad==null) {
            throw new Exception("No se encontro ningun producto con el codigo: "+codigo);
        }
        return ProductoMapper.toDTO(entidad);
    }
    
    /**
     * Permite buscar un producto en base a su nombre
     * @param nombre recibe el nombre del producto a buscar 
     * @return una lista de productos
     * @throws Exception 
     */
    @Override
    public List<ProductoDTO> buscarProductoNombre(String nombre)throws Exception {
        List<Producto> productos = productoDAO.buscarPorNombre(nombre.trim());
        return productos.stream().map(ProductoMapper::toDTO).collect(Collectors.toList());
    }

    /**
     * Permite registrar un nuevo producto 
     * @param producto recibe el producto con sus respectivos valores a guardar
     * @throws Exception 
     */
    @Override
    public void registrarProducto(ProductoDTO producto) throws Exception{
        validarProducto(producto);
        Producto entidad = ProductoMapper.toEntity(producto);
        productoDAO.guardarProducto(entidad);
    }

    /**
     * Permite eliminar un producto en base a su codigo
     * @param codigo recibe el codigo del producto
     * @throws Exception 
     */
    @Override
    public void eliminarProducto(String codigo) throws Exception{
        Producto entidad = productoDAO.consultarPorCodigo(codigo);
        if(entidad==null) {
            throw new Exception("El producto que desear eliminar no existe");
        }
        productoDAO.eliminarProducto(codigo);
    }

    /**
     * Permite actualizar un producto 
     * @param producto recibe un producto con sus respectivos valores nuevos
     * @throws Exception 
     */
    @Override
    public void actualizarProducto(ProductoDTO producto)throws Exception {
        validarProducto(producto);
        if(producto==null || producto.id()==null) {
            throw new Exception("El producto que estas intentando actualizar no existe");
        }
        Producto entidad = ProductoMapper.toEntity(producto);
        productoDAO.actualizarProducto(entidad);
    }
    
    /**
     * Permite consultar todos los productos registrados
     * @return 
     */
    @Override
    public List<ProductoDTO> consultarTodos() {
        List<Producto> productos = productoDAO.consultarTodos();
        return productos.stream()
                .map(ProductoMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Permite validar que todos los campos necesarios sean ingresados
     * @param dto recibe un producto con sus valores 
     * @throws Exception 
     */
    private void validarProducto(ProductoDTO dto) throws Exception {
        if(dto==null) {
            throw new IllegalArgumentException("Los datos del producto no pueden ser nulos");
        }
        if(dto.codigoProducto()==null || dto.codigoProducto().trim().isEmpty()) {
            throw new Exception("El codigo del producto es obligatorio");
        }
        if(dto.nombre()==null || dto.nombre().trim().isEmpty()) {
            throw new Exception("El nombre del producto es obligatorio");
        }
        if(dto.precio()<=0) {
            throw new Exception("El precio del producto no puede ser menor a 0");
        }
        if(dto.tipoProducto()==null) {
            throw new Exception("El tipo del producto es obligatorio");
        }
    }

}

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

    @Override
    public ProductoDTO obtenerCodigoProducto(String codigo) throws Exception{
        Producto entidad = productoDAO.consultarPorCodigo(codigo);
        if(entidad==null) {
            throw new Exception("No se encontro ningun producto con el codigo: "+codigo);
        }
        return ProductoMapper.toDTO(entidad);
    }
    
    @Override
    public List<ProductoDTO> buscarProductoNombre(String nombre)throws Exception {
        List<Producto> productos = productoDAO.buscarPorNombre(nombre.trim());
        return productos.stream().map(ProductoMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public void registrarProducto(ProductoDTO producto) throws Exception{
        validarProducto(producto);
        Producto entidad = ProductoMapper.toEntity(producto);
        productoDAO.guardarProducto(entidad);
    }

    @Override
    public void eliminarProducto(String codigo) throws Exception{
        Producto entidad = productoDAO.consultarPorCodigo(codigo);
        if(entidad==null) {
            throw new Exception("El producto que desear eliminar no existe");
        }
        productoDAO.eliminarProducto(codigo);
    }

    @Override
    public void actualizarProducto(ProductoDTO producto)throws Exception {
        validarProducto(producto);
        if(producto==null || producto.id()==null) {
            throw new Exception("El producto que estas intentando actualizar no existe");
        }
        Producto entidad = ProductoMapper.toEntity(producto);
        productoDAO.actualizarProducto(entidad);
    }
    
    @Override
    public List<ProductoDTO> consultarTodos() {
        List<Producto> productos = productoDAO.consultarTodos();
        return productos.stream()
                .map(ProductoMapper::toDTO)
                .collect(Collectors.toList());
    }
    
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

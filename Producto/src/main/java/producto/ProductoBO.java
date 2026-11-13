package producto;

import datos.daos.ProductoDAO;
import datos.dominio.Producto;
import datos.interfacesdaos.IProductoDAO;
import infraestructura.dtos.ProductoDTO;
import java.util.List;
import java.util.Objects;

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
    public ProductoDTO obtenerCodigoProducto(Long codigo) throws Exception{
        Producto entidad = productoDAO.consultarPorCodigo(codigo);
        if(entidad==null) {
            throw new Exception("No se encontro ningun producto con el codigo: "+codigo);
        }
        return ProductoMapper.toDTO(entidad);
    }
    
    @Override
    public ProductoDTO buscarProductoNombre(String nombre)throws Exception {
        List<Producto> productos = productoDAO.buscarPorNombre(nombre.trim());
        for (Producto p : productos) {
            if(Objects.equals(p.getNombre(), nombre)) {
                return ProductoMapper.toDTO(p);
            }
        }
        return null;
    }

    @Override
    public void registrarProducto(ProductoDTO producto) throws Exception{
        Producto entidad = ProductoMapper.toEntity(producto);
        productoDAO.guardarProducto(entidad);
    }

    @Override
    public void eliminarProducto(Long codigo) throws Exception{
        Producto entidad = productoDAO.consultarPorCodigo(codigo);
        if(entidad==null) {
            throw new Exception("El producto que desear eliminar no existe");
        }
        productoDAO.eliminarProducto(codigo);
    }

    @Override
    public void actualizarProducto(ProductoDTO producto)throws Exception {
        Producto productoActualizar = productoDAO.consultarPorCodigo(producto.codigoProducto());
        if(productoActualizar==null) {
            throw new Exception("El producto que estas intentando actualizar no existe");
        }
        Producto entidad = ProductoMapper.toEntity(producto);
        productoDAO.actualizarProducto(entidad);
    }

}

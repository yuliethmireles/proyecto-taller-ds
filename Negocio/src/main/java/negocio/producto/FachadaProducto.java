package negocio.producto;

import infraestructura.dtos.ProductoDTO;
import negocio.interfacesbos.IProductoBO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FachadaProducto {

    private final IProductoBO productos;

    public FachadaProducto(IProductoBO productos) {
        this.productos = productos;
    }

    public ProductoDTO obtenerProductoCodigo(int codigo) {
        return productos.obtenerCodigoProducto(codigo);
    }

    public ProductoDTO buscarPorNombre(String nombre) {
        return productos.buscarProductoNombre(nombre);
    }

    public void registrarProducto(ProductoDTO producto) {
        productos.registrarProducto(producto);
    }

    public void actualizarProducto(ProductoDTO producto) {
        productos.actualizarProducto(producto);
    }

    public void eliminarProducto(int idProducto) {
        productos.eliminarProducto(idProducto);
    }
}

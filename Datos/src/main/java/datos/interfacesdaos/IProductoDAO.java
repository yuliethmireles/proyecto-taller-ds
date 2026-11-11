package datos.interfacesdaos;

import datos.dominio.Producto;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IProductoDAO {

    public void guardarProducto(Producto producto);

    public Producto consultarPorCodigo(int codigo);

    public List<Producto> buscarPorNombre(String nombre);

    public void actualizarProducto(Producto producto);
}

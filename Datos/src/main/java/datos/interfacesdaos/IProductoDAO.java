package datos.interfacesdaos;

import datos.dominio.Producto;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IProductoDAO {

    public void guardarProducto(Producto producto)throws Exception;
    public Producto consultarPorCodigo(String codigo)throws Exception;
    public List<Producto> buscarPorNombre(String nombre)throws Exception;
    public void eliminarProducto(String codigo)throws Exception;
    public void actualizarProducto(Producto producto)throws Exception;
    public List<Producto> consultarTodos();
}

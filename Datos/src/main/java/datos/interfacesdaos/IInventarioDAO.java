package datos.interfacesdaos;

import datos.dominio.Inventario;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IInventarioDAO {

    public void guardarInventario(Inventario inventario);
    public Inventario consultarPorCodigo(Long codigoInventario);
    public Inventario consultarPorCodigoProducto(Long codigoProducto);
    public void actualizarInventario(Inventario inventario);
    public List<Inventario> consultarTodos();
}

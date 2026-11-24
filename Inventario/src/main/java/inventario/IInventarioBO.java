package inventario;

import infraestructura.dtos.InventarioDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IInventarioBO {
    
    public void registrarOrden(InventarioDTO inventario)throws Exception;
    public InventarioDTO consultarPorCodigoProducto(Long codigoProducto) throws Exception;
    public List<InventarioDTO> consultarTodos();
}

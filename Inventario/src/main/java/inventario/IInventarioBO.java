package inventario;

import infraestructura.dtos.InventarioDTO;

/**
 *
 * @author Yulieth Mireles
 */
public interface IInventarioBO {
    
    public void registrarOrden(InventarioDTO inventario)throws Exception;
}

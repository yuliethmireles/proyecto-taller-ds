package inventario;

import infraestructura.dtos.InventarioDTO;

/**
 *
 * @author Yulieth Mireles
 */
public interface IFachadaInventario {
    public void registrarOrden(InventarioDTO inventario)throws Exception;
}

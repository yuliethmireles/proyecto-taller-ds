package inventario;

import infraestructura.dtos.InventarioDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FachadaInventario implements IFachadaInventario{
    private final IInventarioBO inventariBO;

    public FachadaInventario() {
        this.inventariBO = new InventarioBO();
    }

    public FachadaInventario(IInventarioBO inventario) {
        this.inventariBO = inventario;
    }
    
    @Override
    public void registrarOrden(InventarioDTO inventario) throws Exception {
        inventariBO.registrarOrden(inventario);
    }

    @Override
    public InventarioDTO consultarPorCodigoProducto(Long codigoProducto) throws Exception {
        return inventariBO.consultarPorCodigoProducto(codigoProducto);
    }

    @Override
    public List<InventarioDTO> consultarTodos() {
        return inventariBO.consultarTodos();
    }
    
}

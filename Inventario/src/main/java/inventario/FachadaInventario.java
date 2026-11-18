package inventario;

import infraestructura.dtos.InventarioDTO;

/**
 *
 * @author Yulieth Mireles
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
    
}

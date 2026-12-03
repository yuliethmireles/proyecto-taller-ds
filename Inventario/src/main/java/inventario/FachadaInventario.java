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
    
    /**
     * Permite registrar una nueva orden de inventario
     * @param inventario recibe el inventario con sus respectivos valores
     * @throws Exception 
     */
    @Override
    public void registrarOrden(InventarioDTO inventario) throws Exception {
        inventariBO.registrarOrden(inventario);
    }

    /**
     * Permite consultar iel inventario en base al codigo de producto registrados
     * @param codigoProducto recibe el codigo del producto a buscar
     * @return el inventario de dicho producto
     * @throws Exception 
     */
    @Override
    public InventarioDTO consultarPorCodigoProducto(Long codigoProducto) throws Exception {
        return inventariBO.consultarPorCodigoProducto(codigoProducto);
    }

    /**
     * Permite consultar todo el inventario
     * @return una lista del inventario
     */
    @Override
    public List<InventarioDTO> consultarTodos() {
        return inventariBO.consultarTodos();
    }
    
}

package inventario;

import datos.daos.InventarioDAO;
import datos.dominio.Inventario;
import datos.interfacesdaos.IInventarioDAO;
import infraestructura.dtos.InventarioDTO;

/**
 *
 * @author Yulieth Mireles
 */
public class InventarioBO implements IInventarioBO{
    private final IInventarioDAO inventarioDAO;
    
    public InventarioBO() {
        this.inventarioDAO = new InventarioDAO();
    }
    
    @Override
    public void registrarOrden(InventarioDTO inventario) throws Exception {
        Inventario entidad = InventarioMapper.toEntity(inventario);
        inventarioDAO.guardarInventario(entidad);
    }
    
}

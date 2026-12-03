package inventario;

import datos.daos.InventarioDAO;
import datos.dominio.Inventario;
import datos.interfacesdaos.IInventarioDAO;
import infraestructura.dtos.InventarioDTO;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class InventarioBO implements IInventarioBO{
    private final IInventarioDAO inventarioDAO;
    
    public InventarioBO() {
        this.inventarioDAO = new InventarioDAO();
    }
    
    /**
     * Permite registrar una nueva orden de inventario
     * @param inventario recibe el inventario con sus respectivos valores
     * @throws Exception 
     */
    @Override
    public void registrarOrden(InventarioDTO inventario) throws Exception {
        validarInventario(inventario);
        Long codigoProducto = inventario.producto().id();
        Inventario existente = inventarioDAO.consultarPorCodigoProducto(codigoProducto);
        if(existente!=null) {
            int cantidadProducto = existente.getCantidadProducto() + inventario.cantidadProducto();
            existente.setCantidadProducto(cantidadProducto);
            existente.setTotal(existente.getTotal()+inventario.total());
            existente.setNoFactura(inventario.noFactura());
            existente.setProveedor(inventario.proveedor());
            inventarioDAO.actualizarInventario(existente);
        } else {
            Inventario entidad = InventarioMapper.toEntity(inventario);
            inventarioDAO.guardarInventario(entidad);
        }
    }

    /**
     * Permite consultar iel inventario en base al codigo de producto registrados
     * @param codigoProducto recibe el codigo del producto a buscar
     * @return el inventario de dicho producto
     * @throws Exception 
     */
    @Override
    public InventarioDTO consultarPorCodigoProducto(Long codigoProducto)throws Exception {
        Inventario entidad = inventarioDAO.consultarPorCodigoProducto(codigoProducto);
        if(entidad==null) {
            return null;
        }
        return InventarioMapper.toDTO(entidad);
    }
    
    /**
     * Permite consultar todo el inventario
     * @return una lista del inventario
     */
    @Override
    public List<InventarioDTO> consultarTodos() {
        List<Inventario> inventario = inventarioDAO.consultarTodos();
        return inventario.stream()
                .map(InventarioMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Permite validar que todos los campos necesarios sean llenados 
     * @param dto recibe el inventario con sus respectivos valores
     * @throws Exception 
     */
    private void validarInventario(InventarioDTO dto) throws Exception {
        if(dto==null) {
            throw new IllegalArgumentException("Los datos del inventario no pueden ser nulos");
        }
        if(dto.cantidadProducto()==null) {
            throw new Exception("La cantidad del producto es obligatorio");
        }
        if(dto.cantidadProducto()<=0) {
            throw new Exception("La cantidad del producto tiene que ser mayor a 0");
        }
        if(dto.noFactura()==null || dto.noFactura().trim().isEmpty()) {
            throw new Exception("El numero de factura es obligatorio");
        }
        if(dto.proveedor()==null) {
            throw new Exception("El proveedor es obligatorio");
        }
        if(dto.producto()==null) {
            throw new Exception("Seleccione un producto, es obligatorio");
        }
        if(dto.total()<=0) {
            throw new Exception("El total tiene que ser mayor a 0");
        }
    }
}

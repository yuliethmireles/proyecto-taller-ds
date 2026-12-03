package inventario;
import datos.dominio.Inventario;
import infraestructura.dtos.InventarioDTO;
import producto.ProductoMapper;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class InventarioMapper {
    
    /**
     * Convenierte un instancia de la entidad de Inventario en un objeto InventarioDTO
     * @param entidad recibe una entidad que contiene los datos del Inventario
     * @return una nueva instancia de InventarioDTO con los datos mapeados 
     */
    public static InventarioDTO toDTO(Inventario entidad){
        if (entidad == null) {
            return null;
        }
        InventarioDTO dto = new InventarioDTO.Builder()
                .codigoInventario(entidad.getCodigoInventario())
                .producto(ProductoMapper.toDTO(entidad.getProducto()))
                .cantidadProducto(entidad.getCantidadProducto())
                .proveedor(entidad.getProveedor())
                .noFactura(entidad.getNoFactura())
                .total(entidad.getTotal())
                .build();
        return dto;
    }
    
    /**
     * Convenierte un objeto InventarioDTO a un instancia de la entidad de Inventario 
     * @param dto recibe un objeto que contiene los datos del Inventario
     * @return una nueva instancia de Inventario con los datos asignados 
     */
    public static Inventario toEntity(InventarioDTO dto){
        if (dto == null) {
            return null;
        }
        Inventario entidad = new Inventario();
        entidad.setCodigoInventario(dto.codigoInventario());
        entidad.setProducto(ProductoMapper.toEntity(dto.producto()));
        entidad.setCantidadProducto(dto.cantidadProducto());
        entidad.setProveedor(dto.proveedor());
        entidad.setNoFactura(dto.noFactura());
        entidad.setTotal(dto.total());
        return entidad;
    }
    
}

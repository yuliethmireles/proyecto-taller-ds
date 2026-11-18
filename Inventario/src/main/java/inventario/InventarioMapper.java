package inventario;
import datos.dominio.Inventario;
import infraestructura.dtos.InventarioDTO;
import producto.ProductoMapper;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class InventarioMapper {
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

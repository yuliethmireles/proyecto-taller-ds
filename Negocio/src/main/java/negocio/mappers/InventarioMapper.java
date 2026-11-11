package negocio.mappers;
import datos.dominio.Inventario;
import infraestructura.dtos.InventarioDTO;
import infraestructura.dtos.ProductoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class InventarioMapper {
    public static InventarioDTO toDTO(Inventario entidad){
        if (entidad == null) {
            return null;
        }
        
        ProductoDTO producto = (entidad.getProducto()!=null)
                ? ProductoMapper.toDTO(entidad.getProducto()):null;
        
        InventarioDTO dto = new InventarioDTO.Builder()
                .codigoInventario(entidad.getCodigoInventario())
                .producto(producto)
                .cantidadProducto(entidad.getCantidadProducto())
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
        return entidad;
    }
    
}

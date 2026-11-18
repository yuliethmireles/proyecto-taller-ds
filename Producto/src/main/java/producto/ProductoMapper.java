package producto;

import datos.dominio.Producto;
import infraestructura.dtos.ProductoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ProductoMapper {
    public static ProductoDTO toDTO(Producto entidad){
        if (entidad == null) {
            return null;
        }
        
        ProductoDTO dto = new ProductoDTO.Builder()
                .id(entidad.getId())
                .codigoProducto(entidad.getCodigoProducto())
                .nombre(entidad.getNombre())
                .precio(entidad.getPrecio())
                .tipoProducto(entidad.getTipoProducto())
                .build();
        
        return dto;
    }
    
    public static Producto toEntity(ProductoDTO dto){
        if (dto == null) {
            return null;
        }
        Producto entidad = new Producto();
        entidad.setId(dto.id());
        entidad.setCodigoProducto(dto.codigoProducto());
        entidad.setNombre(dto.nombre());
        entidad.setPrecio(dto.precio());
        entidad.setTipoProducto(dto.tipoProducto());
        return entidad;
    }
    
}

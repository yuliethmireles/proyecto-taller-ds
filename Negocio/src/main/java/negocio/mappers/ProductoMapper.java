package negocio.mappers;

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
                .codigoProducto(entidad.getCodigoProducto())
                .nombre(entidad.getNombre())
                .precio(entidad.getPrecio())
                .build();
        
        return dto;
    }
    
    public static Producto toEntity(ProductoDTO dto){
        if (dto == null) {
            return null;
        }
        Producto entidad = new Producto();
        entidad.setCodigoProducto(dto.codigoProducto());
        entidad.setNombre(dto.nombre());
        entidad.setPrecio(dto.precio());
        return entidad;
    }
    
}

package negocio.mappers;
import datos.dominio.Venta;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.VentaDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class VentaMapper {
    public static VentaDTO toDTO(Venta entidad){
        if (entidad == null) {
            return null;
        }
        
        OrdenServicioDTO ordenServicio = (entidad.getOrden()!=null)
                ? OrdenServicioMapper.toDTO(entidad.getOrden()):null;
        
        VentaDTO dto = new VentaDTO.Builder()
                .idVenta(entidad.getIdVenta())
                .fecha(entidad.getFecha())
                .metodoPago(entidad.getMetodoPago())
                .total(entidad.getTotal())
                .ordenServicio(ordenServicio)
                .build();
        
        return dto;
    }
    
    public static Venta toEntity(VentaDTO dto){
        if (dto == null) {
            return null;
        }
        Venta entidad = new Venta();
        entidad.setIdVenta(dto.idVenta());
        entidad.setFecha(dto.fecha());
        entidad.setMetodoPago(dto.metodoPago());
        entidad.setTotal(dto.total());
        entidad.setOrden(OrdenServicioMapper.toEntity(dto.orden()));
        return entidad;
    }
    
}

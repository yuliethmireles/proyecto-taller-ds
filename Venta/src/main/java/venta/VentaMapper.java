package venta;

import datos.dominio.Venta;
import infraestructura.dtos.VentaDTO;


/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
import orden.OrdenServicioMapper;
public class VentaMapper {
    public static VentaDTO toDTO(Venta entidad){
        if (entidad == null) {
            return null;
        }
        double total = 0.0;
        if (entidad.getTotal() != null) {
            total = entidad.getTotal();
        }
        
        VentaDTO dto = new VentaDTO.Builder()
                .idVenta(entidad.getIdVenta())
                .fecha(entidad.getFecha())
                .metodoPago(entidad.getMetodoPago())
                .total(total)
                .ordenServicio(OrdenServicioMapper.toDTO(entidad.getOrden()))
                .build();
        return dto;
    }
    
    public static Venta toEntity(VentaDTO dto){
        if (dto == null) {
            return null;
        }
        Venta entidad = new Venta();
        if (dto.idVenta() != null && dto.idVenta() > 0) {
            entidad.setIdVenta(dto.idVenta());
            
        }else{
            entidad.setIdVenta(null);
        }
        entidad.setFecha(dto.fecha());
        entidad.setMetodoPago(dto.metodoPago());
        entidad.setTotal(dto.total());
        entidad.setOrden(OrdenServicioMapper.toEntity(dto.orden()));
        return entidad;
    }
            
    
}

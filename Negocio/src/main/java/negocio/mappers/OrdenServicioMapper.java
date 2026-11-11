package negocio.mappers;

import datos.dominio.OrdenServicio;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.UsuarioDTO;
import infraestructura.dtos.VehiculoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenServicioMapper {
    
    public static OrdenServicioDTO toDTO(OrdenServicio entidad){
        if (entidad == null) {
            return null;
        }
        
        VehiculoDTO vehiculo = (entidad.getVehiculo()!=null)
                ? VehiculoMapper.toDTO(entidad.getVehiculo()):null;
        
        UsuarioDTO user = (entidad.getUsuario()!=null)
                ? UsuarioMapper.toDTO(entidad.getUsuario()):null;

        OrdenServicioDTO dto = new OrdenServicioDTO.Builder()
                .idOrden(entidad.getIdOrden())
                .tipoOrden(entidad.getTipoOrden())
                .fechaHora(entidad.getFechaHora())
                .diagnostico(entidad.getDiagnostico())
                .estado(entidad.getEstado())
                .vehiculo(vehiculo)
                .usuario(user)
                .build();
        return dto;
        
    }
    public static OrdenServicio toEntity(OrdenServicioDTO dto){
        if (dto == null) {
            return null;
        }
        OrdenServicio entidad = new OrdenServicio();
        entidad.setIdOrden(dto.idOrden());
        entidad.setFechaHora(dto.fechaHora());
        entidad.setTipoOrden(dto.tipoOrden());
        entidad.setEstado(dto.estado());
        entidad.setDiagnostico(dto.diagnostico());
        entidad.setVehiculo(VehiculoMapper.toEntity(dto.vehiculo()));
        entidad.setUsuario(UsuarioMapper.toEntity(dto.usuario()));
        return entidad;
    }
    
}

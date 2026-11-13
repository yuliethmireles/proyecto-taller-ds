package orden;

import datos.dominio.OrdenServicio;
import datos.dominio.Usuario;
import datos.dominio.Vehiculo;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.UsuarioDTO;
import infraestructura.dtos.VehiculoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenServicioMapper {
    public static OrdenServicioDTO toDTO(OrdenServicio entidad) {
        return toDTO(entidad, null, null);
    }
    
    public static OrdenServicioDTO toDTO(OrdenServicio entidad,VehiculoDTO vehiculo,UsuarioDTO user){
        if (entidad == null) {
            return null;
        }
        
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
        if (dto.vehiculo() != null && dto.vehiculo().idVehiculo() > 0) {
            Vehiculo vehiculo = new Vehiculo();
            vehiculo.setIdVehiculo(dto.vehiculo().idVehiculo());
            entidad.setVehiculo(vehiculo);
        }
        if (dto.usuario() != null && dto.usuario().idUsuario() > 0) {
            Usuario usuario = new Usuario();
            usuario.setIdUsuario(dto.usuario().idUsuario());
            entidad.setUsuario(usuario);
        }
        return entidad;
    }
    
}

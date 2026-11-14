package orden;

import cliente.ClienteMapper;
import datos.dominio.Cliente;
import datos.dominio.OrdenServicio;
import datos.dominio.Usuario;
import datos.dominio.Vehiculo;
import infraestructura.dtos.OrdenServicioDTO;
import iniciarsesion.UsuarioMapper;
import vehiculo.VehiculoMapper;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenServicioMapper {
    
    public static OrdenServicioDTO toDTO(OrdenServicio entidad){
        if (entidad == null) {
            return null;
        }
        
        OrdenServicioDTO dto = new OrdenServicioDTO.Builder()
                .idOrden(entidad.getIdOrden())
                .telefono(entidad.getTelefono())
                .tipoOrden(entidad.getTipoOrden())
                .fechaHora(entidad.getFechaHora())
                .diagnostico(entidad.getDiagnostico())
                .estado(entidad.getEstado())
                .vehiculo(VehiculoMapper.toDTO(entidad.getVehiculo()))
                .usuario(UsuarioMapper.toDTO(entidad.getUsuario()))
                .cliente(ClienteMapper.toDTO(entidad.getCliente()))
                .build();
        return dto;
        
    }
    public static OrdenServicio toEntity(OrdenServicioDTO dto){
        if (dto == null) {
            return null;
        }
        OrdenServicio entidad = new OrdenServicio();
        if (dto.idOrden()!=null&&dto.idOrden()>0) {
            entidad.setIdOrden(dto.idOrden());
        } else {
            entidad.setIdOrden(null);
        }
        entidad.setFechaHora(dto.fechaHora());
        entidad.setTelefono(dto.telefono());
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
        if (dto.cliente()!= null && dto.cliente().id()> 0) {
            Cliente cliente = new Cliente();
            cliente.setId(dto.cliente().id());
            entidad.setCliente(cliente);
        }
        return entidad;
    }
    
}

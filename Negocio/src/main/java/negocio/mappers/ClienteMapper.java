package negocio.mappers;

import datos.dominio.Cliente;
import infraestructura.dtos.ClienteDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ClienteMapper {
    public static ClienteDTO toDTO(Cliente entidad){
        if (entidad == null) {
            return null;
        }
        
        ClienteDTO dto = new ClienteDTO.Builder()
                .idCliente(entidad.getId())
                .nombre(entidad.getNombre())
                .telefono(entidad.getTelefono())
                .correo(entidad.getCorreo())
                .direccion(entidad.getDireccion())
                .build();
        return dto;
        
    }
    
    public static Cliente toEntity(ClienteDTO dto){
        if (dto == null) {
            return null;
        }
        Cliente entidad = new Cliente();
        entidad.setId(dto.id());
        entidad.setNombre(dto.nombre());
        entidad.setTelefono(dto.telefono());
        entidad.setCorreo(dto.correo());
        entidad.setDireccion(dto.direccion());
        return entidad;
        
    }
}

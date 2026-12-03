package cliente;

import datos.dominio.Cliente;
import infraestructura.dtos.ClienteDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ClienteMapper {
    
    /**
     * Convenierte un instancia de la entidad de cliente en un objeto ClienteDTO
     * @param entidad recibe una entidad que contiene los datos del cliente
     * @return una nueva instancia de ClienteDTO con los datos mapeados 
     */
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
    
    /**
     * Convenierte un objeto ClienteDTO a un instancia de la entidad de cliente 
     * @param dto recibe un objeto que contiene los datos del cliente
     * @return una nueva instancia de Cliente con los datos asignados 
     */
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

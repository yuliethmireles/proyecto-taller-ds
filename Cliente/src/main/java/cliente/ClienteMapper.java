package cliente;

import datos.dominio.Cliente;
import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.VehiculoDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ClienteMapper {
    public static ClienteDTO toDTO(Cliente entidad) {
        return toDTO(entidad, List.of());
    }
//    
    public static ClienteDTO toDTO(Cliente entidad, List<VehiculoDTO> vehiculos){
        if (entidad == null) {
            return null;
        }
        
        ClienteDTO dto = new ClienteDTO.Builder()
                .idCliente(entidad.getId())
                .nombre(entidad.getNombre())
                .telefono(entidad.getTelefono())
                .correo(entidad.getCorreo())
                .direccion(entidad.getDireccion())
                .vehiculos(vehiculos != null ? vehiculos:List.of())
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

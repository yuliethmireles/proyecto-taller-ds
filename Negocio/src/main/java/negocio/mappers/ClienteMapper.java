package negocio.mappers;

import datos.dominio.Cliente;
import datos.dominio.Vehiculo;
import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.VehiculoDTO;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ClienteMapper {
    public static ClienteDTO toDTO(Cliente entidad){
        if (entidad == null) {
            return null;
        }
        
        List<VehiculoDTO> vehiculoDTO = (entidad.getVehiculos()!=null)
                ? entidad.getVehiculos().stream()
                        .map(VehiculoMapper::toDTO)
                        .toList()
                :List.of();
        
        ClienteDTO dto = new ClienteDTO.Builder()
                .idCliente(entidad.getId())
                .nombre(entidad.getNombre())
                .telefono(entidad.getTelefono())
                .correo(entidad.getCorreo())
                .direccion(entidad.getDireccion())
                .vehiculos(vehiculoDTO)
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
        if (dto.vehiculos() != null) {
            List<Vehiculo> vehiculos = new ArrayList<>();
            for (VehiculoDTO vdto : dto.vehiculos()) {
                vehiculos.add(VehiculoMapper.toEntity(vdto));
            }
            entidad.setVehiculos(vehiculos);
        }
        return entidad;
        
    }
}

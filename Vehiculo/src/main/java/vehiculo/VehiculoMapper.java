package vehiculo;

import datos.dominio.Cliente;
import datos.dominio.Vehiculo;
import infraestructura.dtos.VehiculoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class VehiculoMapper {

    /**
     * Convenierte un instancia de la entidad de Vehiculo en un objeto VehiculoDTO
     * @param entidad recibe una entidad que contiene los datos del vehiculo
     * @return una nueva instancia de VehiculoDTO con los datos mapeados 
     */
    public static VehiculoDTO toDTO(Vehiculo entidad) {
        if (entidad == null) {
            return null;
        }
        
        VehiculoDTO dto = new VehiculoDTO.Builder()
                .idVehiculo(entidad.getIdVehiculo())
                .marca(entidad.getMarca())
                .modelo(entidad.getModelo())
                .anio(entidad.getAnio())
                .placa(entidad.getPlaca())
                .condicionVehiculo(entidad.getCondicionVehiculo())
                .idCliente(entidad.getCliente().getId()!=null ? entidad.getCliente().getId():0)
                .build();
        
        return dto;
    }

    /**
     * Convenierte un objeto VehiculoDTO a un instancia de la entidad de vehiculo 
     * @param dto recibe un objeto que contiene los datos del vehiculo
     * @return una nueva instancia de vehiculo con los datos asignados 
     */
    public static Vehiculo toEntity(VehiculoDTO dto) {
        if (dto == null) {
            return null;
        }
        Vehiculo entidad = new Vehiculo();
        if (dto.idVehiculo()!=null&&dto.idVehiculo()>0) {
            entidad.setIdVehiculo(dto.idVehiculo());
        }else {
            entidad.setIdVehiculo(null);
        }
        entidad.setMarca(dto.marca());
        entidad.setModelo(dto.modelo());
        entidad.setAnio(dto.anio());
        entidad.setPlaca(dto.placa());
        entidad.setCondicionVehiculo(dto.condicionVehiculo());
        if(dto.idCliente()!=null && dto.idCliente()>0){
            Cliente c = new Cliente();
            c.setId(dto.idCliente());
            entidad.setCliente(c);
        }
        return entidad;
    }

}

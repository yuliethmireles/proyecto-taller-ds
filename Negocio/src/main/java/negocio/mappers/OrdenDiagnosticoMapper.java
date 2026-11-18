package negocio.mappers;

import datos.dominio.OrdenDiagnostico;
import infraestructura.dtos.OrdenDiagnosticoDTO;
import infraestructura.dtos.VehiculoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenDiagnosticoMapper {
    public static OrdenDiagnosticoDTO toDTO (OrdenDiagnostico entidad){
        if (entidad == null) {
            return null;
            
        }
        
//        VehiculoDTO vehiculo = (entidad.getVehiculo()!=null)
//                ? VehiculoMapper.toDTO(entidad.getVehiculo()):null;
        
        OrdenDiagnosticoDTO dto = new OrdenDiagnosticoDTO.Builder()
                .idDiagnostico(entidad.getIdDiagnostico())
////                .vehiculo(vehiculo)
//                .fecha(entidad.getFecha())
//                .diagnostico(entidad.getDiagnostico())
//                .estado(entidad.getEstado())
                .build();
        return dto;
    } 
    
    public static OrdenDiagnostico toEntity(OrdenDiagnosticoDTO dto){
        if (dto == null) {
            return null;
        }
        OrdenDiagnostico entidad = new OrdenDiagnostico();
        entidad.setIdDiagnostico(dto.idDiagnostico());
//        entidad.setVehiculo(VehiculoMapper.toEntity(dto.vehiculo()));
//        entidad.setFecha(dto.fecha());
//        entidad.setDiagnostico(dto.diagnostico());
//        entidad.setEstado(dto.estado());
        return entidad;
    }
    
}

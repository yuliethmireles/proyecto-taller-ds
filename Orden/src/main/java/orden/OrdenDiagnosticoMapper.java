package orden;

import datos.dominio.OrdenDiagnostico;
import datos.dominio.OrdenServicio;
import infraestructura.dtos.OrdenDiagnosticoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenDiagnosticoMapper {
    
    /**
     * Convenierte un instancia de la entidad de OrdenDiagnostico en un objeto OrdenDiagnosticoDTO
     * @param entidad recibe una entidad que contiene los datos del OrdenDiagnostico
     * @return una nueva instancia de OrdenDiagnosticoDTO con los datos mapeados 
     */
    public static OrdenDiagnosticoDTO toDTO (OrdenDiagnostico entidad){
        if (entidad == null) {
            return null;
            
        }
        
        OrdenDiagnosticoDTO dto = new OrdenDiagnosticoDTO.Builder()
                .idDiagnostico(entidad.getIdDiagnostico())
                .fecha(entidad.getFecha())
                .estadoElectrico(entidad.getEstadoElectrico())
                .estadoFrenos(entidad.getEstadoFrenos())
                .estadoMotor(entidad.getEstadoMotor())
                .estadoSuspension(entidad.getEstadoSuspension())
                .ordenServicio(OrdenServicioMapper.toDTO(entidad.getOrdenServicio()))
                .build();
        return dto;
    } 
    
    
    /**
     * Convenierte un objeto OrdenDiagnosticoDTO a un instancia de la entidad de OrdenDiagnostico 
     * @param dto recibe un objeto que contiene los datos del OrdenDiagnostico
     * @return una nueva instancia de OrdenDiagnostico con los datos asignados 
     */
    public static OrdenDiagnostico toEntity(OrdenDiagnosticoDTO dto){
        if (dto == null) {
            return null;
        }
        OrdenDiagnostico entidad = new OrdenDiagnostico();
        entidad.setIdDiagnostico(dto.idDiagnostico());
        entidad.setFecha(dto.fecha());
        entidad.setEstadoElectrico(dto.estadoElectrico());
        entidad.setEstadoFrenos(dto.estadoFrenos());
        entidad.setEstadoMotor(dto.estadoMotor());
        entidad.setEstadoSuspension(dto.estadoSuspension());
        if (dto.ordenServicio() != null && dto.ordenServicio().idOrden() != null) {
            OrdenServicio ordenServicio = new OrdenServicio();
            ordenServicio.setIdOrden(dto.ordenServicio().idOrden());
            entidad.setOrdenServicio(ordenServicio);
        }
        return entidad;
    }
    
}

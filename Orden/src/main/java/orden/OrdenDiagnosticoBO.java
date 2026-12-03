package orden;

import datos.daos.OrdenDiagnosticoDAO;
import datos.dominio.OrdenDiagnostico;
import datos.interfacesdaos.IOrdenDiagnosticoDAO;
import infraestructura.dtos.OrdenDiagnosticoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenDiagnosticoBO implements IOrdenDiagnosticoBO{

    private final IOrdenDiagnosticoDAO ordenDiagnosticoDAO;
    
    public OrdenDiagnosticoBO() {
        this.ordenDiagnosticoDAO = new OrdenDiagnosticoDAO();
    }
    
    /**
     * Permite registrar un nuevo diagnostico a una orden de servicio ya existente
     * @param orden recibe una orden de servicio 
     * @throws Exception 
     */
    @Override
    public void procesarNuevaOrden(OrdenDiagnosticoDTO orden) throws Exception {
        validarOrden(orden);
        OrdenDiagnostico entidad = OrdenDiagnosticoMapper.toEntity(orden);
        ordenDiagnosticoDAO.guardarDiagnostico(entidad);
    }
    
    /**
     * Permite validar que todos los campos que son necesarios este llenados 
     * @param dto recibe la orden de servicio con sus respectivos datos
     * @throws Exception 
     */
    private void validarOrden(OrdenDiagnosticoDTO dto) throws Exception {
        if(dto==null) {
            throw new IllegalArgumentException("Los datos de las ordenes no pueden ser nulos");
        }
        if(dto.estadoSuspension()==null) {
            throw new Exception("Es obligatorio seleccionar al estado de la suspension");
        }
        if(dto.estadoElectrico()==null) {
            throw new Exception("Es obligatorio seleccionar al estado de el sistema electrico");
        }
        if(dto.estadoFrenos()==null) {
            throw new Exception("Es obligatorio seleccionar al estado de los frenos");
        }
        if(dto.estadoMotor()==null) {
            throw new Exception("Es obligatorio seleccionar el estado del motor");
        }
        if(dto.ordenServicio()==null) {
            throw new Exception("Es obligatorio seleccionar la orden a diagnosticar");
        }
        
    }
    
    
}

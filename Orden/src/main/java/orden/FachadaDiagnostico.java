package orden;

import infraestructura.dtos.OrdenDiagnosticoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FachadaDiagnostico implements IFachadaDiagnostico{

    private final IOrdenDiagnosticoBO ordenes;
    
    public FachadaDiagnostico() {
        this.ordenes = new OrdenDiagnosticoBO();
    }

    public FachadaDiagnostico(IOrdenServicioBO ordenes) {
        this.ordenes = new OrdenDiagnosticoBO();
    }
    
    /**
     * Permite registrar un nuevo diagnostico a una orden de servicio ya existente
     * @param orden recibe una orden de servicio 
     * @throws Exception 
     */
    @Override
    public void registrarOrdenDiagnostico(OrdenDiagnosticoDTO orden) throws Exception {
        ordenes.procesarNuevaOrden(orden);
    }

}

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
    
    @Override
    public void registrarOrdenDiagnostico(OrdenDiagnosticoDTO orden) throws Exception {
        ordenes.procesarNuevaOrden(orden);
    }

}

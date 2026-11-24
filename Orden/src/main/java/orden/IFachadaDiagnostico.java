package orden;

import infraestructura.dtos.OrdenDiagnosticoDTO;

/**
 *
 * @author Yulieth Mireles
 */
public interface IFachadaDiagnostico {
    public void registrarOrdenDiagnostico(OrdenDiagnosticoDTO orden)throws Exception;
}

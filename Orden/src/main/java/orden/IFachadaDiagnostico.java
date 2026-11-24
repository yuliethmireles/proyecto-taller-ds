package orden;

import infraestructura.dtos.OrdenDiagnosticoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IFachadaDiagnostico {
    public void registrarOrdenDiagnostico(OrdenDiagnosticoDTO orden)throws Exception;
}

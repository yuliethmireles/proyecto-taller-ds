package orden;

import infraestructura.dtos.OrdenDiagnosticoDTO;
/**
 *
 * @author Yulieth Mireles
 */
public interface IOrdenDiagnosticoBO {
    public void procesarNuevaOrden(OrdenDiagnosticoDTO orden) throws Exception;
}

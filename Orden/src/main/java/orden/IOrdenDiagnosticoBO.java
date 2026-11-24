package orden;

import infraestructura.dtos.OrdenDiagnosticoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IOrdenDiagnosticoBO {
    public void procesarNuevaOrden(OrdenDiagnosticoDTO orden) throws Exception;
}

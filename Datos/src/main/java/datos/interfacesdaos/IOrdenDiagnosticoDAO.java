package datos.interfacesdaos;

import datos.dominio.OrdenDiagnostico;


/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IOrdenDiagnosticoDAO {

    public void guardarDiagnostico(OrdenDiagnostico diagnostico);
    public OrdenDiagnostico consultarPorId(Long idDiagnostico);
    public void actualizarDiagnostico(OrdenDiagnostico diagnostico);
}

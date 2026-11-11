package datos.interfacesdaos;

import datos.dominio.OrdenDiagnostico;


/**
 *
 * @author Pirown
 */
public interface IOrdenDiagnosticoDAO {

    public void guardarDiagnostico(OrdenDiagnostico diagnostico);

    public OrdenDiagnostico consultarPorId(int idDiagnostico);

    public void actualizarDiagnostico(OrdenDiagnostico diagnostico);
}

package datos.interfacesdaos;

import datos.dominio.OrdenServicio;
import java.util.List;



/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IOrdenServicioDAO {

    public void guardarOrden(OrdenServicio ordenServicio)throws Exception;
    public OrdenServicio consultarPorCodigo(Long codigo);
    public void actualizarOrden(OrdenServicio ordenServicio);
    public void eliminarOrden(Long idOrdenServicio);
    public List<OrdenServicio> consultarPorVehiculo(Long idVehiculo);
    public List<OrdenServicio> consultarTodos();
}

package orden;

import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.enumeradores.Estado;
import java.util.List;
/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IOrdenServicioBO {
    public void procesarNuevaOrden(OrdenServicioDTO orden) throws Exception;
    public void actualizarEstadoOrden(Long idOrden, Estado estadoOrdenServicio) throws Exception;
    public List<OrdenServicioDTO> obtenerHistorial(Long idVehiculo) throws Exception;
    public void cancelarOrdenServicio(Long idOrden) throws Exception;
    public List<OrdenServicioDTO> consultarTodos();
    public void actualizarOrden(OrdenServicioDTO ordenServicio)throws Exception;
}


package orden;

import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.VehiculoDTO;
import infraestructura.enumeradores.Estado;
import java.util.List;
/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IOrdenServicioBO {
    public void procesarNuevaOrden(OrdenServicioDTO orden, VehiculoDTO vehiculo, ClienteDTO cliente) throws Exception;
    public void actualizarEstadoOrden(Long idOrden, Estado estadoOrdenServicio) throws Exception;
    public List<OrdenServicioDTO> obtenerHistorial(Long idVehiculo) throws Exception;
    public void cancelarOrdenServicio(Long idOrden) throws Exception;
}


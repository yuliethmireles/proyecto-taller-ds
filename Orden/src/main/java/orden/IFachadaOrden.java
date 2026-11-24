package orden;

import infraestructura.dtos.*;
import infraestructura.enumeradores.Estado;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IFachadaOrden {
    public List<ClienteDTO> obtenerClientes(String nombre) throws Exception;
    public List<VehiculoDTO> obtenerVehiculosCliente(Long idCliente)throws Exception;
    public List<OrdenServicioDTO> obtenerHistorial(Long idVehiculo)throws Exception;
    public void registrarOrden(OrdenServicioDTO orden)throws Exception;
    public void actualizarEstadoOrden(Long idOrden, Estado estadoOrdenServicio)throws Exception;
    public void cancelarOrdenServicio(Long idOrden)throws Exception;
    public List<OrdenServicioDTO> consultarTodos();
    public void actualizarOrden(OrdenServicioDTO ordenServicio)throws Exception;
            
}

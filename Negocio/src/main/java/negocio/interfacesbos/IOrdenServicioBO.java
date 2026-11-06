package negocio.interfacesbos;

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
    public void procesarNuevaOrden(OrdenServicioDTO orden, VehiculoDTO vehiculo, ClienteDTO cliente);
    public void actualizarEstadoOrden(int idOrden, Estado estadoOrdenServicio);
//    public float calcularTotalOrden(int idOrden);
    public List<OrdenServicioDTO> obtenerHistorial(int idVehiculo);
    public void cancelarOrdenServicio(int idOrden);
}


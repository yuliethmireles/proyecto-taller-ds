package orden;

import cliente.FachadaCliente;
import cliente.IFachadaCliente;
import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.VehiculoDTO;
import infraestructura.enumeradores.Estado;
import java.util.List;
import vehiculo.FachadaVehiculo;
import vehiculo.IFachadaVehiculo;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FachadaOrden implements IFachadaOrden{

    private final IOrdenServicioBO ordenes;
    private final IFachadaCliente clientes;
    private final IFachadaVehiculo vehiculos;
    
    public FachadaOrden() {
        this.ordenes = new OrdenServicioBO();
        this.clientes = new FachadaCliente();
        this.vehiculos = new FachadaVehiculo();
    }

    public FachadaOrden(IOrdenServicioBO ordenes, IFachadaCliente clientes, IFachadaVehiculo vehiculos) {
        this.ordenes = ordenes;
        this.clientes = clientes;
        this.vehiculos = vehiculos;
    }

    /**
     * Permite obtener los clientes
     * @param nombre recibe como parametro el nombre del cliente
     * @return una lista de clientes
     * @throws Exception 
     */
    @Override
    public List<ClienteDTO> obtenerClientes(String nombre) throws Exception{
        return clientes.buscarCliente(nombre);
    }

    /**
     * Permite consultar los vehiculos en base al cliente que estan asociados
     * @param idCliente recibe el id del cliente
     * @return una lista de vehiculos
     * @throws Exception 
     */
    @Override
    public List<VehiculoDTO> obtenerVehiculosCliente(Long idCliente) throws Exception {
        return vehiculos.obtenerVehiculoCliente(idCliente);
    }

    /**
     * Permite registrar una nueva orden 
     * @param orden recibe una orden con sus respectivos valores
     * @throws Exception 
     */
    @Override 
    public void registrarOrden(OrdenServicioDTO orden) throws Exception{ 
        ordenes.procesarNuevaOrden(orden);
    }

    /**
     * Permite obtener el historial de servicios de un vehiculo en base al id del vehiculo
     * @param idVehiculo recibe el id de vehiculo
     * @return una lista de ordenes de servicio asociadas a dicho vehiculo
     */
    @Override
    public List<OrdenServicioDTO> obtenerHistorial(Long idVehiculo) throws Exception{
        return ordenes.obtenerHistorial(idVehiculo);
    }

    /**
     * Permite actualizar el estado de la orden 
     * @param idOrden recibe el id de la orden a actualizar
     * @param estadoOrdenServicio recibe el nuevo estado de la orden
     * @throws Exception 
     */
    @Override
    public void actualizarEstadoOrden(Long idOrden, Estado estadoOrdenServicio)throws Exception {
        ordenes.actualizarEstadoOrden(idOrden, estadoOrdenServicio);
    }

    /**
     * Permite cancelar una orden de servicio en base al id con la que fue registrada
     * @param idOrden recibe el id de la orden
     */
    @Override
    public void cancelarOrdenServicio(Long idOrden) throws Exception{
        ordenes.cancelarOrdenServicio(idOrden);
    }
    
    /**
     * Permite consultar todas las ordenes de servicio
     * @return una lista de ordenes
     */
    @Override
    public List<OrdenServicioDTO> consultarTodos() {
        return ordenes.consultarTodos();
    }

    /**
     * Permite actualizar un orden 
     * @param ordenServicio recibe la orden de servicio con sus valores nuevos 
     * @throws Exception 
     */
    @Override
    public void actualizarOrden(OrdenServicioDTO ordenServicio) throws Exception {
        ordenes.actualizarOrden(ordenServicio);
    }
}

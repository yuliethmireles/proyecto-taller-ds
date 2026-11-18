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

    @Override
    public List<ClienteDTO> obtenerClientes(String nombre) throws Exception{
        return clientes.buscarCliente(nombre);
    }

    @Override
    public List<VehiculoDTO> obtenerVehiculosCliente(Long idCliente) throws Exception {
        return vehiculos.obtenerVehiculoCliente(idCliente);
    }

    @Override 
    public void registrarOrden(OrdenServicioDTO orden) throws Exception{ 
        ordenes.procesarNuevaOrden(orden);
    }

    @Override
    public List<OrdenServicioDTO> obtenerHistorial(Long idVehiculo) throws Exception{
        
        return ordenes.obtenerHistorial(idVehiculo);
        
    }

    @Override
    public void actualizarEstadoOrden(Long idOrden, Estado estadoOrdenServicio)throws Exception {
        ordenes.actualizarEstadoOrden(idOrden, estadoOrdenServicio);
    }

    @Override
    public void cancelarOrdenServicio(Long idOrden) throws Exception{
        ordenes.cancelarOrdenServicio(idOrden);
    }
    
    @Override
    public List<OrdenServicioDTO> consultarTodos() {
        return ordenes.consultarTodos();
    }

    @Override
    public void actualizarOrden(OrdenServicioDTO ordenServicio) throws Exception {
        ordenes.actualizarOrden(ordenServicio);
    }
}

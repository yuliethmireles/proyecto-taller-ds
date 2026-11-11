package negocio.orden;

import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.VehiculoDTO;
import infraestructura.enumeradores.Estado;
import java.util.List;
import negocio.interfacesbos.IClienteBO;
import negocio.interfacesbos.IOrdenServicioBO;
import negocio.interfacesbos.IVehiculoBO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FachadaOrden {
//
//    private final IOrdenServicioBO ordenes;
//    private IClienteBO clientes;
//    private IVehiculoBO vehiculos;
//
//    public FachadaOrden(IOrdenServicioBO ordenes) {
//        this.ordenes = ordenes;
//    }
//
//    public List<ClienteDTO> obtenerClientes(String nombre) {
//        return clientes.buscarCliente(nombre);
//    }
//
//    public List<VehiculoDTO> obtenerVehiculoCliente(int idCliente) {
//        return vehiculos.obtenerVehiculoCliente(idCliente);
//    }
//
//    public void registrarOrden(OrdenServicioDTO orden, VehiculoDTO vehiculo, ClienteDTO cliente) {
//        ordenes.procesarNuevaOrden(orden, vehiculo, cliente);
//    }
//
//    public List<OrdenServicioDTO> obtenerHistorial(int idVehiculo) {
//        return ordenes.obtenerHistorial(idVehiculo);
//    }
//
//    public void actualizarEstado(Estado estadoOrdenServicio, int idOrden) {
//        ordenes.actualizarEstadoOrden(idOrden, estadoOrdenServicio);
//
//    }
//
//    public void cancelarOrden(int idOrden) {
//        ordenes.cancelarOrdenServicio(idOrden);
//    }
}

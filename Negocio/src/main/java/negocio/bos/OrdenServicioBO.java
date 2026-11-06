package negocio.bos;

import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.VehiculoDTO;
import infraestructura.enumeradores.Estado;
import java.util.List;
import negocio.interfacesbos.IOrdenServicioBO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenServicioBO implements IOrdenServicioBO {

    @Override
    public void procesarNuevaOrden(OrdenServicioDTO orden, VehiculoDTO vehiculo, ClienteDTO cliente) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void actualizarEstadoOrden(int idOrden, Estado estadoOrdenServicio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

//    @Override
//    public float calcularTotalOrden(int idOrden) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }
    @Override
    public List<OrdenServicioDTO> obtenerHistorial(int idVehiculo) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void cancelarOrdenServicio(int idOrden) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}

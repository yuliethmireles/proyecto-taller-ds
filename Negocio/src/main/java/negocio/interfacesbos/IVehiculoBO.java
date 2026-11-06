package negocio.interfacesbos;

import infraestructura.dtos.VehiculoDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IVehiculoBO {
    public VehiculoDTO obtenerVehiculoPlaca(String placa);
    public void registrarVehiculo(VehiculoDTO vehiculo);
    public void actualizarVehiculo(VehiculoDTO vehiculo);
    public void eliminarVehiculo(int idVehiculo);
    public List<VehiculoDTO> obtenerVehiculoCliente(int idCliente);
}


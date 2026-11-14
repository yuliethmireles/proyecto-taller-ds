package vehiculo;

import infraestructura.dtos.VehiculoDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IVehiculoBO {
    public VehiculoDTO obtenerVehiculoPlaca(String placa)throws Exception ;
    public void registrarVehiculo(VehiculoDTO vehiculo)throws Exception ;
    public void actualizarVehiculo(VehiculoDTO vehiculo)throws Exception ;
    public void eliminarVehiculo(String placa)throws Exception ;
    public List<VehiculoDTO> obtenerVehiculoCliente(Long idCliente)throws Exception ;
    public VehiculoDTO consultarPorId(Long id) throws Exception;
    public List<VehiculoDTO> consultarTodos(); 
}


package datos.interfacesdaos;

import datos.dominio.Vehiculo;
import java.util.List;


/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IVehiculoDAO {

    public void guardarVehiculo(Vehiculo vehiculo);
    public Vehiculo obtenerVehiculoPlaca(String placa);
    public void actualizarVehiculo(Vehiculo vehiculo);
    public void eliminarVehiculo(String placa);
    public List<Vehiculo> obtenerVehiculoCliente(Long idCliente);
    public Vehiculo consultarPorId(Long id);
    public List<Vehiculo> consultarTodos();
}

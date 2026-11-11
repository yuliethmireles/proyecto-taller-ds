package datos.interfacesdaos;

import datos.dominio.Vehiculo;


/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IVehiculoDAO {

    public void guardarVehiculo(Vehiculo vehiculo);

    public Vehiculo obtenerVehiculoPlaca(String placa);

    public void actualizarVehiculo(Vehiculo vehiculo);

    public void eliminarVehiculo(int idVehiculo);
}

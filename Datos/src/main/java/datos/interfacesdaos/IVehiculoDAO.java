package datos.interfacesdaos;

import infraestructura.dtos.VehiculoDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IVehiculoDAO {

    public void guardarVehiculo(VehiculoDTO vehiculo);

    public VehiculoDTO obtenerVehiculoPlaca(String placa);

    public void actualizarVehiculo(VehiculoDTO vehiculo);

    public void eliminarVehiculo(int idVehiculo);
}

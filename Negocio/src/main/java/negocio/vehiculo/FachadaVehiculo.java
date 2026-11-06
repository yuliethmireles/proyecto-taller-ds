package negocio.vehiculo;

import infraestructura.dtos.VehiculoDTO;
import negocio.interfacesbos.IVehiculoBO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FachadaVehiculo {

    private final IVehiculoBO vehiculos;

    public FachadaVehiculo(IVehiculoBO vehiculos) {
        this.vehiculos = vehiculos;
    }

    public VehiculoDTO obtenerVehiculoPlaca(String placa) {
        return vehiculos.obtenerVehiculoPlaca(placa);
    }

    public void registrarVehiculo(VehiculoDTO vehiculo) {
        vehiculos.registrarVehiculo(vehiculo);
    }

    public void actualizarVehiculo(VehiculoDTO vehiculo) {
        vehiculos.actualizarVehiculo(vehiculo);
    }

    public void eliminarVehiculo(int idVehiculo) {
        vehiculos.eliminarVehiculo(idVehiculo);
    }

}

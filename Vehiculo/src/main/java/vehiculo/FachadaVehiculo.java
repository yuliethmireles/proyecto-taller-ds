package vehiculo;

import infraestructura.dtos.VehiculoDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FachadaVehiculo implements IFachadaVehiculo{

    private final IVehiculoBO vehiculos;

    public FachadaVehiculo() {
        this.vehiculos = new VehiculoBO();
    }
    
    public FachadaVehiculo(IVehiculoBO vehiculos) {
        this.vehiculos = vehiculos;
    }

    @Override
    public VehiculoDTO obtenerVehiculoPlaca(String placa)throws Exception {
        return vehiculos.obtenerVehiculoPlaca(placa);
    }

    @Override
    public void registrarVehiculo(VehiculoDTO dto) throws Exception{
        vehiculos.registrarVehiculo(dto);
    }

    @Override
    public void actualizarVehiculo(VehiculoDTO dto)throws Exception {
        vehiculos.actualizarVehiculo(dto);
    }

    @Override
    public void eliminarVehiculo(String placa)throws Exception{
        vehiculos.eliminarVehiculo(placa);
    }

    @Override
    public List<VehiculoDTO> obtenerVehiculoCliente(Long idCliente) throws Exception {
        return vehiculos.obtenerVehiculoCliente(idCliente);
    }

    @Override
    public VehiculoDTO consultarPorId(Long id) throws Exception{
        return vehiculos.consultarPorId(id);
    }

    @Override
    public List<VehiculoDTO> consultarTodos() {
        return vehiculos.consultarTodos();
    }
    

}

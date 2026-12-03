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

    /**
     * Permite consultar un vehiculo en base a su placa
     * @param placa recibe la placa del vehiculo
     * @return el vehiculo si se encontro
     * @throws Exception 
     */
    @Override
    public VehiculoDTO obtenerVehiculoPlaca(String placa)throws Exception {
        return vehiculos.obtenerVehiculoPlaca(placa);
    }

    /**
     * Permite registrar un nuevo vehiculo
     * @param dto recibe un vehiculo con sus respectivos valores
     * @throws Exception 
     */
    @Override
    public void registrarVehiculo(VehiculoDTO dto) throws Exception{
        vehiculos.registrarVehiculo(dto);
    }

    /**
     * Permite actualizar los valores del vehiculo 
     * @param dto recibe un vehiculo con sus nuevos valores 
     * @throws Exception 
     */
    @Override
    public void actualizarVehiculo(VehiculoDTO dto)throws Exception {
        vehiculos.actualizarVehiculo(dto);
    }

    /**
     * Permite eliminar un vehiculo en base a su placa
     * @param dto recibe la placa como parametro
     * @throws Exception 
     */
    @Override
    public void eliminarVehiculo(String placa)throws Exception{
        vehiculos.eliminarVehiculo(placa);
    }

    /**
     * Permite obtener una lista de vehiculos en base al cliente con el que estan registrado
     * @param idCliente recibe el id del cliente al que estan relacionados
     * @return una lista de vehiculos
     * @throws Exception 
     */
    @Override
    public List<VehiculoDTO> obtenerVehiculoCliente(Long idCliente) throws Exception {
        return vehiculos.obtenerVehiculoCliente(idCliente);
    }

    /**
     * Permite consultar un vehiculo en base a el id con el que estan registrados 
     * @param id recibe como parametro el id del vehiculo 
     * @return el vehiculo si es que se encontro
     * @throws Exception 
     */
    @Override
    public VehiculoDTO consultarPorId(Long id) throws Exception{
        return vehiculos.consultarPorId(id);
    }

    /**
     * Permite consultar todos los vehiculos
     * @return una lista de vehiculos
     */
    @Override
    public List<VehiculoDTO> consultarTodos() {
        return vehiculos.consultarTodos();
    }
    

}

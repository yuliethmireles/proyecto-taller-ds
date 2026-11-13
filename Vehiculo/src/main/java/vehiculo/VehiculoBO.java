package vehiculo;

import datos.daos.VehiculoDAO;
import datos.dominio.Vehiculo;
import datos.interfacesdaos.IVehiculoDAO;
import infraestructura.dtos.VehiculoDTO;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class VehiculoBO implements IVehiculoBO {
    private final IVehiculoDAO vehiculoDAO;
    
    public VehiculoBO(){
        this.vehiculoDAO = new VehiculoDAO();
    }

    @Override
    public VehiculoDTO obtenerVehiculoPlaca(String placa)throws Exception {
        Vehiculo entidad = vehiculoDAO.obtenerVehiculoPlaca(placa);
        if(entidad==null) {
            throw new Exception("No se encontro ningun vehiculo con el placa: "+placa);
        }
        return VehiculoMapper.toDTO(entidad);
    }

    @Override
    public void registrarVehiculo(VehiculoDTO vehiculo) {
        Vehiculo entidad = VehiculoMapper.toEntity(vehiculo);
        vehiculoDAO.guardarVehiculo(entidad);
    }

    @Override
    public void actualizarVehiculo(VehiculoDTO vehiculo) throws Exception{
        Vehiculo clienteVehiculo = vehiculoDAO.obtenerVehiculoPlaca(vehiculo.placa());
        if(clienteVehiculo==null) {
            throw new Exception("El vehiculo que estas intentando actualizar no existe");
        }
        Vehiculo entidad = VehiculoMapper.toEntity(vehiculo);
        vehiculoDAO.actualizarVehiculo(entidad);
    }

    @Override
    public void eliminarVehiculo(String placa) throws Exception{
        Vehiculo entidad = vehiculoDAO.obtenerVehiculoPlaca(placa);
        if(entidad==null) {
            throw new Exception("El vehiculo que desear eliminar no existe");
        }
        vehiculoDAO.eliminarVehiculo(placa);
    }

    @Override
    public List<VehiculoDTO> obtenerVehiculoCliente(Long idCliente) throws Exception{
        List<Vehiculo> entidad = vehiculoDAO.obtenerVehiculoCliente(idCliente);
        if(entidad==null) {
            throw new Exception("No se encontro ningun vehiculo con el cliente: "+idCliente);
        }
        return entidad.stream().map(VehiculoMapper::toDTO).collect(Collectors.toList());
    }

}

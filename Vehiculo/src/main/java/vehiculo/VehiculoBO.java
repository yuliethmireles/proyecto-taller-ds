package vehiculo;

import datos.daos.VehiculoDAO;
import datos.dominio.Vehiculo;
import datos.interfacesdaos.IVehiculoDAO;
import infraestructura.dtos.VehiculoDTO;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase que interactua con los DAO
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class VehiculoBO implements IVehiculoBO {
    private final IVehiculoDAO vehiculoDAO;
    
    public VehiculoBO(){
        this.vehiculoDAO = new VehiculoDAO();
    }

    /**
     * Permite consultar un vehiculo en base a su placa
     * @param placa recibe la placa del vehiculo
     * @return el vehiculo si se encontro
     * @throws Exception 
     */
    @Override
    public VehiculoDTO obtenerVehiculoPlaca(String placa)throws Exception {
        Vehiculo entidad = vehiculoDAO.obtenerVehiculoPlaca(placa);
        if(entidad==null) {
            throw new Exception("No se encontro ningun vehiculo con el placa: "+placa);
        }
        return VehiculoMapper.toDTO(entidad);
    }

    /**
     * Permite registrar un nuevo vehiculo
     * @param vehiculo recibe un vehiculo con sus respectivos valores
     * @throws Exception 
     */
    @Override
    public void registrarVehiculo(VehiculoDTO vehiculo) throws Exception {
        validarVehiculo(vehiculo);
        Vehiculo entidad = VehiculoMapper.toEntity(vehiculo);
        vehiculoDAO.guardarVehiculo(entidad);
    }

    /**
     * Permite actualizar los valores del vehiculo 
     * @param vehiculo recibe un vehiculo con sus nuevos valores 
     * @throws Exception 
     */
    @Override
    public void actualizarVehiculo(VehiculoDTO vehiculo) throws Exception{
        validarVehiculo(vehiculo);
        Vehiculo vehiculoExistente = vehiculoDAO.consultarPorId(vehiculo.idCliente());
        if(vehiculoExistente==null) {
            throw new Exception("El vehiculo que estas intentando actualizar no existe");
        }
        
        Vehiculo entidadPlaca = vehiculoDAO.obtenerVehiculoPlaca(vehiculo.placa());
        if(entidadPlaca!=null && !entidadPlaca.getIdVehiculo().equals(vehiculo.idVehiculo())) {
            throw new Exception("Ya existe otro vehiculo registrado con esa paca");
        }
        Vehiculo entidad = VehiculoMapper.toEntity(vehiculo);
        vehiculoDAO.actualizarVehiculo(entidad);
    }

    /**
     * Permite eliminar un vehiculo en base a su placa
     * @param placa recibe la placa como parametro
     * @throws Exception 
     */
    @Override
    public void eliminarVehiculo(String placa) throws Exception{
        Vehiculo entidad = vehiculoDAO.obtenerVehiculoPlaca(placa);
        if(entidad==null) {
            throw new Exception("El vehiculo que desear eliminar no existe");
        }
        vehiculoDAO.eliminarVehiculo(placa);
    }

    /**
     * Permite obtener una lista de vehiculos en base al cliente con el que estan registrado
     * @param idCliente recibe el id del cliente al que estan relacionados
     * @return una lista de vehiculos
     * @throws Exception 
     */
    @Override
    public List<VehiculoDTO> obtenerVehiculoCliente(Long idCliente) throws Exception{
        List<Vehiculo> entidad = vehiculoDAO.obtenerVehiculoCliente(idCliente);
        if(entidad==null) {
            throw new Exception("No se encontro ningun vehiculo con el cliente: "+idCliente);
        }
        return entidad.stream().map(VehiculoMapper::toDTO).collect(Collectors.toList());
    }

    /**
     * Permite consultar un vehiculo en base a el id con el que estan registrados 
     * @param id recibe como parametro el id del vehiculo 
     * @return el vehiculo si es que se encontro
     * @throws Exception 
     */
    @Override
    public VehiculoDTO consultarPorId(Long id) throws Exception{
        Vehiculo entidad = vehiculoDAO.consultarPorId(id);
        if(entidad==null) {
            throw new Exception("No se encontro ningun vehiculo con el ID: "+id);
        }
        return VehiculoMapper.toDTO(entidad);
    }

    /**
     * Permite consultar todos los vehiculos
     * @return una lista de vehiculos
     */
    @Override
    public List<VehiculoDTO> consultarTodos() {
        List<Vehiculo> vehiculos = vehiculoDAO.consultarTodos();
        return vehiculos.stream()
                .map(VehiculoMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Permite validar que todos los campos necesarios sean llenados
     * @param dto recibe como parametro el vehiculo a registrar con sus respectivos datos
     * @throws Exception 
     */
    private void validarVehiculo(VehiculoDTO dto) throws Exception {
        if(dto==null) {
            throw new IllegalArgumentException("Los datos del vehiculo no pueden ser nulos");
        }
        if(dto.anio()<=1900 || dto.anio()>=2030) {
            throw new Exception("El año del vehiculo tiene que ser un año valido");
        }
        if(dto.idCliente()==null) {
            throw new Exception("Seleccionar el cliente es obligatorio");
        }
        if(dto.marca()==null || dto.marca().trim().isEmpty()) {
            throw new Exception("La marca del vehiculo es obligatorio");
        }
        if(dto.placa()==null || dto.placa().trim().isEmpty()) {
            throw new Exception("la placa del vehiculo es obligatorio");
        }
        if (!dto.placa().matches("^[A-Z]{3}-?\\\\d{3}(-?[A-Z]|\\\\d)?$")) {
            throw new Exception("la placa no cumple con el formato");
        }
    }
    
}

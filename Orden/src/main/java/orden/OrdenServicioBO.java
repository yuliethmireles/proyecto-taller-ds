package orden;

import datos.daos.OrdenServicioDAO;
import datos.dominio.OrdenServicio;
import datos.interfacesdaos.IOrdenServicioDAO;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.enumeradores.Estado;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenServicioBO implements IOrdenServicioBO {
    private final IOrdenServicioDAO ordenServicioDAO;
    
    public OrdenServicioBO() {
        this.ordenServicioDAO = new OrdenServicioDAO();
    }

    /**
     * Permite registrar una nueva orden 
     * @param orden recibe una orden con sus respectivos valores
     * @throws Exception 
     */
    @Override
    public void procesarNuevaOrden(OrdenServicioDTO orden) throws Exception {
        validarOrden(orden);
        OrdenServicio entidad = OrdenServicioMapper.toEntity(orden);
        ordenServicioDAO.guardarOrden(entidad);
    }

    /**
     * Permite actualizar el estado de la orden 
     * @param idOrden recibe el id de la orden a actualizar
     * @param estadoOrdenServicio recibe el nuevo estado de la orden
     * @throws Exception 
     */
    @Override
    public void actualizarEstadoOrden(Long idOrden, Estado estadoOrdenServicio) throws Exception{
        OrdenServicio entidad = ordenServicioDAO.consultarPorCodigo(idOrden);
        if(entidad==null) {
            throw new Exception("La orden que estas intentando actualizar no existe");
        }
        entidad.setEstado(estadoOrdenServicio);
        ordenServicioDAO.actualizarOrden(entidad);
    }

    /**
     * Permite obtener el historial de servicios de un vehiculo en base al id del vehiculo
     * @param idVehiculo recibe el id de vehiculo
     * @return una lista de ordenes de servicio asociadas a dicho vehiculo
     */
    @Override
    public List<OrdenServicioDTO> obtenerHistorial(Long idVehiculo) {
        List<OrdenServicio> historial = ordenServicioDAO.consultarPorVehiculo(idVehiculo);
        return historial.stream().map(OrdenServicioMapper::toDTO).collect(Collectors.toList());
    }

    /**
     * Permite cancelar una orden de servicio en base al id con la que fue registrada
     * @param idOrden recibe el id de la orden
     */
    @Override
    public void cancelarOrdenServicio(Long idOrden) {
        OrdenServicio entidad = ordenServicioDAO.consultarPorCodigo(idOrden);
        entidad.setEstado(Estado.CANCELADA);
        ordenServicioDAO.actualizarOrden(entidad);
    }
    
    /**
     * Permite consultar todas las ordenes de servicio
     * @return una lista de ordenes
     */
    @Override
    public List<OrdenServicioDTO> consultarTodos() {
        List<OrdenServicio> ordenesServicio = ordenServicioDAO.consultarTodos();
        return ordenesServicio.stream()
                .map(OrdenServicioMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Permite actualizar un orden 
     * @param ordenServicio recibe la orden de servicio con sus valores nuevos 
     * @throws Exception 
     */
    @Override
    public void actualizarOrden(OrdenServicioDTO ordenServicio) throws Exception{
        validarOrden(ordenServicio);
        OrdenServicio ordenActualizar = ordenServicioDAO.consultarPorCodigo(ordenServicio.idOrden());
        if(ordenActualizar==null) {
            throw new Exception("La orden que estas intentando actualizar no existe");
        }
        OrdenServicio entidad = OrdenServicioMapper.toEntity(ordenServicio);
        ordenServicioDAO.actualizarOrden(entidad);
    }
    
    /**
     * Permite validar que todos los campos que son necesarios vengan llenados
     * @param dto recibe la orden servicio con sus respectivos valores
     * @throws Exception 
     */
    private void validarOrden(OrdenServicioDTO dto) throws Exception {
        if(dto==null) {
            throw new IllegalArgumentException("Los datos de las ordenes no pueden ser nulos");
        }
        if(dto.cliente()==null) {
            throw new Exception("Es obligatorio seleccionar al cliente de la orden");
        }
        if(dto.telefono()==null || dto.telefono().trim().isEmpty()) {
            throw new Exception("El numero de telefono es obligatorio");
        }
        if(!dto.telefono().matches("^[0-9]{10}$")) {
            throw new Exception("El numero de telefono tiene que contener 10 digitos");
        }
        if(dto.vehiculo()==null) {
            throw new Exception("Es obligatorio seleccionar un vehiculo");
        }
        if(dto.tipoOrden()==null) {
            throw new Exception("Es obligatorio seleccionar el tipo de mantenimiento que se le va a hacer");
        }
        
    }

}

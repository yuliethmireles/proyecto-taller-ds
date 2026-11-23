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

    @Override
    public void procesarNuevaOrden(OrdenServicioDTO orden) throws Exception {
        validarOrden(orden);
        OrdenServicio entidad = OrdenServicioMapper.toEntity(orden);
        ordenServicioDAO.guardarOrden(entidad);
    }

    @Override
    public void actualizarEstadoOrden(Long idOrden, Estado estadoOrdenServicio) throws Exception{
        OrdenServicio entidad = ordenServicioDAO.consultarPorCodigo(idOrden);
        if(entidad==null) {
            throw new Exception("La orden que estas intentando actualizar no existe");
        }
        entidad.setEstado(estadoOrdenServicio);
        ordenServicioDAO.actualizarOrden(entidad);
    }

    @Override
    public List<OrdenServicioDTO> obtenerHistorial(Long idVehiculo) {
        List<OrdenServicio> historial = ordenServicioDAO.consultarPorVehiculo(idVehiculo);
        return historial.stream().map(OrdenServicioMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public void cancelarOrdenServicio(Long idOrden) {
        OrdenServicio entidad = ordenServicioDAO.consultarPorCodigo(idOrden);
        entidad.setEstado(Estado.CANCELADA);
        ordenServicioDAO.actualizarOrden(entidad);
    }
    
    @Override
    public List<OrdenServicioDTO> consultarTodos() {
        List<OrdenServicio> ordenesServicio = ordenServicioDAO.consultarTodos();
        return ordenesServicio.stream()
                .map(OrdenServicioMapper::toDTO)
                .collect(Collectors.toList());
    }
    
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

package orden;

import cliente.FachadaCliente;
import cliente.IFachadaCliente;
import datos.daos.OrdenServicioDAO;
import datos.dominio.OrdenServicio;
import datos.interfacesdaos.IOrdenServicioDAO;
import infraestructura.dtos.ClienteDTO;
import infraestructura.dtos.OrdenServicioDTO;
import infraestructura.dtos.VehiculoDTO;
import infraestructura.enumeradores.Estado;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenServicioBO implements IOrdenServicioBO {
    private final IOrdenServicioDAO ordenServicioDAO;
    private final IFachadaCliente cliente;
    
    public OrdenServicioBO() {
        this.ordenServicioDAO = new OrdenServicioDAO();
        this.cliente = new FachadaCliente();
    }

    @Override
    public void procesarNuevaOrden(OrdenServicioDTO orden, VehiculoDTO vehiculo, ClienteDTO cliente) {
        OrdenServicioDTO ordenCompleta = new OrdenServicioDTO.Builder()
                .idOrden(orden.idOrden())
                .tipoOrden(orden.tipoOrden().trim())
                .fechaHora(orden.fechaHora() != null ? orden.fechaHora() : LocalDateTime.now())
                .diagnostico(orden.diagnostico())
                .estado(orden.estado() != null ? orden.estado() : Estado.EN_PROCESO)
                .vehiculo(vehiculo)
                .usuario(orden.usuario())
                .build();
        OrdenServicio entidad = OrdenServicioMapper.toEntity(ordenCompleta);
        ordenServicioDAO.guardarOrden(entidad);
    }

    @Override
    public void actualizarEstadoOrden(Long idOrden, Estado estadoOrdenServicio) throws Exception{
        OrdenServicio entidad = ordenServicioDAO.consultarPorCodigo(idOrden);
        if(entidad==null) {
            throw new Exception("El cliente que estas intentando actualizar no existe");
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

}

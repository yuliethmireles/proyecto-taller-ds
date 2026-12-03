package orden;

import cliente.ClienteMapper;
import datos.dominio.Cliente;
import datos.dominio.DetalleOrden;
import datos.dominio.OrdenServicio;
import datos.dominio.Producto;
import datos.dominio.Usuario;
import datos.dominio.Vehiculo;
import infraestructura.dtos.DetalleOrdenDTO;
import infraestructura.dtos.OrdenServicioDTO;
import iniciarsesion.UsuarioMapper;
import java.util.ArrayList;
import java.util.List;
import producto.ProductoMapper;
import vehiculo.VehiculoMapper;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenServicioMapper {
    
    /**
     * Convenierte un instancia de la entidad de OrdenServicio en un objeto OrdenServicioDTO
     * @param entidad recibe una entidad que contiene los datos del OrdenServicio
     * @return una nueva instancia de OrdenServicioDTO con los datos mapeados 
     */
    public static OrdenServicioDTO toDTO(OrdenServicio entidad){
        if (entidad == null) {
            return null;
        }
        
        List<DetalleOrdenDTO> detallesDTO = new ArrayList<>();
        if (entidad.getDetalles() != null) {
            for (DetalleOrden d : entidad.getDetalles()) {
                detallesDTO.add(new DetalleOrdenDTO(
                        d.getIdDetalle(),
                        ProductoMapper.toDTO(d.getProducto()),
                        d.getCantidad()
                ));
            }
        }
        
        OrdenServicioDTO dto = new OrdenServicioDTO.Builder()
                .idOrden(entidad.getIdOrden())
                .telefono(entidad.getTelefono())
                .tipoOrden(entidad.getTipoOrden())
                .fechaHora(entidad.getFechaHora())
                .estado(entidad.getEstado())
                .vehiculo(VehiculoMapper.toDTO(entidad.getVehiculo()))
                .usuario(UsuarioMapper.toDTO(entidad.getUsuario()))
                .cliente(ClienteMapper.toDTO(entidad.getCliente()))
                .detalles(detallesDTO)
                .build();
        return dto;
        
    }
    
    /**
     * Convenierte un objeto OrdenServicioDTO a un instancia de la entidad de OrdenServicio 
     * @param dto recibe un objeto que contiene los datos del OrdenServicio
     * @return una nueva instancia de OrdenServicio con los datos asignados 
     */
    public static OrdenServicio toEntity(OrdenServicioDTO dto){
        if (dto == null) {
            return null;
        }
        OrdenServicio entidad = new OrdenServicio();
        if (dto.idOrden()!=null&&dto.idOrden()>0) {
            entidad.setIdOrden(dto.idOrden());
        } else {
            entidad.setIdOrden(null);
        }
        entidad.setFechaHora(dto.fechaHora());
        entidad.setTelefono(dto.telefono());
        entidad.setTipoOrden(dto.tipoOrden());
        entidad.setEstado(dto.estado());
        if (dto.vehiculo() != null && dto.vehiculo().idVehiculo() > 0) {
            Vehiculo vehiculo = new Vehiculo();
            vehiculo.setIdVehiculo(dto.vehiculo().idVehiculo());
            entidad.setVehiculo(vehiculo);
        }
        if (dto.usuario() != null && dto.usuario().idUsuario() != null && dto.usuario().idUsuario() > 0) {
            Usuario usuario = new Usuario();
            usuario.setIdUsuario(dto.usuario().idUsuario());
            entidad.setUsuario(usuario);
        }
        if (dto.cliente()!= null && dto.cliente().id()> 0) {
            Cliente cliente = new Cliente();
            cliente.setId(dto.cliente().id());
            entidad.setCliente(cliente);
        }
        
        if (dto.detalles() != null) {
            List<DetalleOrden> detalles = new ArrayList<>();
            for (DetalleOrdenDTO dDTO : dto.detalles()) {
                Producto producto = new Producto();
                producto.setId(dDTO.producto().id());
                detalles.add(new DetalleOrden(entidad, producto, dDTO.cantidad()));
                
            }
            entidad.setDetalles(detalles);
        }
        return entidad;
    }
    
}

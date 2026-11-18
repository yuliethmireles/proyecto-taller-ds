package venta;

import datos.daos.OrdenServicioDAO;
import datos.daos.VentaDAO;
import datos.dominio.OrdenServicio;
import datos.dominio.Venta;
import datos.interfacesdaos.IOrdenServicioDAO;
import datos.interfacesdaos.IVentaDAO;
import infraestructura.dtos.VentaDTO;
import java.util.List;

/**
 *
 * @author Gael Galaviz
 */
public class VentaBO implements IVentaBO{
    private final IVentaDAO ventaDAO = new VentaDAO(); 
    private final IOrdenServicioDAO ordenDAO = new OrdenServicioDAO();

    

    @Override
    public void registrarVenta(VentaDTO ventaDTO) throws Exception {
        if (ventaDTO == null || ventaDTO.orden()==null) {
            throw new IllegalArgumentException("La venta debe estar asociada"
                    + "a una orden valida.");
        }
        Venta entidad = VentaMapper.toEntity(ventaDTO);
        OrdenServicio orden = ordenDAO.consultarPorCodigo(Long.valueOf(ventaDTO.orden().idOrden()));
        entidad.setOrden(orden);
        ventaDAO.guardarVenta(entidad);
        
    }

    @Override
    public List<VentaDTO> consultarVentas() throws Exception {
        return ventaDAO.listarVentas()
                .stream()
                .map(VentaMapper::toDTO)
                .toList();
    }
    
}

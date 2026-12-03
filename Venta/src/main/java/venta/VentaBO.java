package venta;

import datos.daos.OrdenServicioDAO;
import datos.daos.VentaDAO;
import datos.dominio.OrdenServicio;
import datos.dominio.Venta;
import datos.interfacesdaos.IVentaDAO;
import infraestructura.dtos.VentaDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class VentaBO implements IVentaBO{
    private final IVentaDAO ventaDAO = new VentaDAO(); 

    

    @Override
    public void registrarVenta(VentaDTO ventaDTO) throws Exception {
        validarVenta(ventaDTO);
        Venta entidad = VentaMapper.toEntity(ventaDTO);
        ventaDAO.guardarVenta(entidad);
    }
//        validarVenta(ventaDTO);
//        if (ventaDTO == null || ventaDTO.orden()==null) {
//            throw new IllegalArgumentException("La venta debe estar asociada"
//                    + "a una orden valida.");
//        }
//        Venta entidad = VentaMapper.toEntity(ventaDTO);
//        OrdenServicio orden = ordenDAO.consultarPorCodigo(Long.valueOf(ventaDTO.orden().idOrden()));
//        entidad.setOrden(orden);
//        ventaDAO.guardarVenta(entidad);
//        
//    }

    @Override
    public List<VentaDTO> consultarVentas() throws Exception {
        return ventaDAO.listarVentas()
                .stream()
                .map(VentaMapper::toDTO)
                .toList();
    }
 
    private void validarVenta(VentaDTO dto) throws Exception {
        if(dto==null) {
            throw new IllegalArgumentException("Los datos de la venta no pueden ser nulos");
        }
        if(dto.fecha()==null) {
            throw new Exception("La fecha es obligatorio");
        }
        if(dto.metodoPago()==null) {
            throw new Exception("El metodo de pago es obligatorio");
        }
        if(dto.orden()==null) {
            throw new Exception("Es obligatorio seleccionar una orden");
        }
        if(dto.total()<=0) {
            throw new Exception("El total tiene que ser mayor a 0");
        }
    }
}

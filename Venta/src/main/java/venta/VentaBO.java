package venta;

import datos.daos.VentaDAO;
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
    
    /**
     * Permite registrar una nueva venta
     * @param ventaDTO recibe una venta con sus respectivos valores
     * @throws Exception 
     */
    @Override
    public void registrarVenta(VentaDTO ventaDTO) throws Exception {
        validarVenta(ventaDTO);
        Venta entidad = VentaMapper.toEntity(ventaDTO);
        ventaDAO.guardarVenta(entidad);
    }

    /**
     * Permite consultar todas las ventas
     * @return una lista con gtodas las ventas
     * @throws Exception 
     */
    @Override
    public List<VentaDTO> consultarVentas() throws Exception {
        return ventaDAO.listarVentas()
                .stream()
                .map(VentaMapper::toDTO)
                .toList();
    }
 
    /**
     * Permite validar que todos los campos de la venta esten llenados 
     * @param dto recibe una venta con sus respectivos valores
     * @throws Exception 
     */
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

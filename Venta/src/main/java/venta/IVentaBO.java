package venta;

import infraestructura.dtos.VentaDTO;
import java.util.List;

/**
 *
 * @author Gael Galaviz
 */
public interface IVentaBO {
    public void registrarVenta(VentaDTO ventaDTO) throws Exception;
    public List<VentaDTO> consultarVentas() throws Exception;

    
    
}

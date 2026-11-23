package venta;

import infraestructura.dtos.VentaDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class FachadaVenta implements IFachadaVenta{
    private final IVentaBO ventaBO;

    public FachadaVenta() {
        this.ventaBO = new VentaBO();
    }

    @Override
    public void registrarVenta(VentaDTO ventaDTO) throws Exception {
        ventaBO.registrarVenta(ventaDTO);
    }

    @Override
    public List<VentaDTO> consultarVentas() throws Exception {
        return ventaBO.consultarVentas();
    }
    
}

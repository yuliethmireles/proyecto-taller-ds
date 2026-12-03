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

    /**
     * Permite registrar una nueva venta
     * @param ventaDTO recibe una venta con sus respectivos valores
     * @throws Exception 
     */
    @Override
    public void registrarVenta(VentaDTO ventaDTO) throws Exception {
        ventaBO.registrarVenta(ventaDTO);
    }

    /**
     * Permite consultar todas las ventas
     * @return una lista con gtodas las ventas
     * @throws Exception 
     */
    @Override
    public List<VentaDTO> consultarVentas() throws Exception {
        return ventaBO.consultarVentas();
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package venta;

import infraestructura.dtos.VentaDTO;
import java.util.List;

/**
 *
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

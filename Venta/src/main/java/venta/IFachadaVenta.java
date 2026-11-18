/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package venta;

import infraestructura.dtos.VentaDTO;
import java.util.List;

/**
 *
 * @author Gael Galaviz
 */
public interface IFachadaVenta {
   public void registrarVenta(VentaDTO ventaDTO) throws Exception;
   public List<VentaDTO> consultarVentas() throws Exception;
}

package fachada;

import control.ControlCobroStripe;
import infraestructura.dtos.PeticionCobroDTO;
import infraestructura.dtos.RespuestaCobroDTO;

/**
 * 
 * @author Gael Galaviz
 */
public class FachadaCobroStripe implements ICobroStripe{
    private final ControlCobroStripe controlCobro;
    
    public FachadaCobroStripe() {
        this.controlCobro = new ControlCobroStripe();
    }
    
    /**
     * Permite procesar el cobro al cliente
     * @param peticionUI recibe un cobro con la informacion y sus respectivos valores
     * @return 
     */
    @Override
    public RespuestaCobroDTO procesarCobro(PeticionCobroDTO peticionUI) {
        return controlCobro.ejecutarCobro(peticionUI);
    }
    
}

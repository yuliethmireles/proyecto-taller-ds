package fachada;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.model.PaymentMethod;
import com.stripe.param.PaymentIntentCreateParams;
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
    
    @Override
    public RespuestaCobroDTO procesarCobro(PeticionCobroDTO peticionUI) {
        return controlCobro.ejecutarCobro(peticionUI);
    }
    
}

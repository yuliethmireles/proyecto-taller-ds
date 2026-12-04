package fachada;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.model.PaymentMethod;
import com.stripe.param.PaymentIntentCreateParams;
import infraestructura.dtos.PeticionCobroDTO;
import infraestructura.dtos.RespuestaCobroDTO;
import io.github.cdimascio.dotenv.Dotenv;

/**
 * Implementacion de la pasarela de pagos utilizando la API de Stripe.
 * Se encarga de cargar la llave secreta y procesar los cobros con tarjeta
 * @author Gael Galaviz
 */
public class FachadaCobroStripe implements ICobroStripe{
   /**
    * Constructor que busca el archivo.env dentro de la carpeta Cobro
    */
    public FachadaCobroStripe() {
        Dotenv dotenv = Dotenv.configure().directory("../Cobro").ignoreIfMissing().load();
        Stripe.apiKey = dotenv.get("STRIPE_SECRET_KEY");
       
    }
    
    /**
     * Ejecuta el cobro en Stripe que aqui estamos creando y confirmando un
     * intento de pago. Tambien consulta el metodo de pago para identificar si
     * la tarjeta es de credito o debito.
     *
     * @param peticionUI Monto en pesos MXN, descripcion y token de la tarjeta
     * @return El estado del pago, mensaje descriptivo, ID de transaccion y tipo
     * de tarjeta
     */
    @Override
    public RespuestaCobroDTO procesarCobro(PeticionCobroDTO peticionUI) {
        try {
            /*
              * Stripe requiere el monto en centavos para evitar errores de
              * redondeo ya que Stripe y otras pasarelas de pagos manejan la
              * denominacion mas pequeña se calcula en pesos se tiene que
              * convertir a centavos
             */
            long montoCentavos = Math.round(peticionUI.monto() * 100);
            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(montoCentavos)
                    .setCurrency("mxn")
                    .setDescription(peticionUI.descripcion())
                    .setPaymentMethod(peticionUI.tokenMetodoPago())
                    .setConfirm(true)
                    .addPaymentMethodType("card")
                    .build();
            PaymentIntent intent = PaymentIntent.create(params);
            if ("succeeded".equals(intent.getStatus())) {
                String tipoTarjeta = null;
                // Obtiene el tipo de tarjeta si es credito o debitos desde el PaymentMethod
                if (intent.getPaymentMethod() != null) {
                    PaymentMethod pm = PaymentMethod.retrieve(intent.getPaymentMethod());
                    tipoTarjeta = pm.getCard().getFunding();
                }
                return new RespuestaCobroDTO.Builder()
                        .Exitoso(true)
                        .IdTransaccion(intent.getId())
                        .TipoTarjeta(tipoTarjeta)
                        .Mensaje("Cobro Existoso. Referencia: " + intent.getId())
                        .build();

            } else {
                return new RespuestaCobroDTO.Builder()
                        .Exitoso(false)
                        .Mensaje("Pago pendiente o requiere accion: " + intent.getStatus())
                        .build();
            }
        } catch (StripeException e) {
            String mensajeError = (e.getStripeError() != null) ? e.getStripeError().getMessage() : "Error de conexion con Stripe";
            return new RespuestaCobroDTO.Builder()
                    .Exitoso(false)
                    .Mensaje(mensajeError)
                    .build();

        }
    }

    
}

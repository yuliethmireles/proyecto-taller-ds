/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;
import fachada.ICobroStripe;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.model.PaymentMethod;
import com.stripe.param.PaymentIntentCreateParams;
import infraestructura.dtos.PeticionCobroDTO;
import infraestructura.dtos.RespuestaCobroDTO;
import io.github.cdimascio.dotenv.Dotenv;

/**
 * Clase de control que se encarga de comunicarze con la API de
 * Stripe para realizar cobros con tarjeta
 * @author Gael Galaviz
 */
public class ControlCobroStripe {
    /**
     * Configuramos la llave secreta de la API de Stripe al instanciar el controlador
     */
    public ControlCobroStripe(){
        Dotenv dotenv = Dotenv.configure().directory("./Cobro").ignoreIfMissing().load();
        Stripe.apiKey = "sk_test_51UbrqWBfGzsvOGKAlNAyliQHSKQP7lz0vuF7jYQWIfeoizzJbaqKtlo7QUAXAaPGb8IC5OAmr2R0zdRyc7KmlddO00C160Z8MA";

    }
    /**
     * Ejecuta el cobro en Stripe que aqui estamos creando y 
     * confirmando un intento de pago.
     * Tambien consulta el metodo de pago para identificar si la tarjeta
     * es de credito o debito.
     * @param peticionUI Monto en pesos MXN, descripcion y token de la tarjeta
     * @return El estado del pago, mensaje descriptivo, ID de transaccion y tipo de tarjeta
     */
    public RespuestaCobroDTO ejecutarCobro(PeticionCobroDTO peticionUI) {
        PeticionCobroDTO peticionInfra = new PeticionCobroDTO();
        peticionInfra.setMonto(peticionUI.getMonto());
        peticionInfra.setDescripcion(peticionUI.getDescripcion());
        peticionInfra.setTokenMetodoPago(peticionUI.getTokenMetodoPago());
        
        RespuestaCobroDTO respuestaInfra = new RespuestaCobroDTO();
         try {
            /*
              * Stripe requiere el monto en centavos para evitar errores de
              * redondeo ya que Stripe y otras pasarelas de pagos manejan la
              * denominacion mas pequeña se calcula en pesos se tiene que
              * convertir a centavos
             */
            long montoCentavos = Math.round(peticionInfra.getMonto() * 100);
            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(montoCentavos)
                    .setCurrency("mxn")
                    .setDescription(peticionInfra.getDescripcion())
                    .setPaymentMethod(peticionInfra.getTokenMetodoPago())
                    .setConfirm(true)
                    .addPaymentMethodType("card")
                    .build();
            PaymentIntent intent = PaymentIntent.create(params);
             if ("succeeded".equals(intent.getStatus())) {
                 respuestaInfra.setExitoso(true);
                 respuestaInfra.setIdTransaccion(intent.getId());
                 // Obtiene el tipo de tarjeta si es credito o debitos desde el PaymentMethod
                 if (intent.getPaymentMethod() != null) {
                     PaymentMethod pm = PaymentMethod.retrieve(intent.getPaymentMethod());
                     respuestaInfra.setTipoTarjeta(pm.getCard().getFunding());
                     
                 }
                
             }else{
                 respuestaInfra.setExitoso(false);
                 respuestaInfra.setMensaje("Pago pediente o requiere accion: " + intent.getStatus());
                 
             }
             
                   
        } catch (StripeException e) {
            respuestaInfra.setExitoso(false);
             if (e.getStripeError() != null) {
                 respuestaInfra.setMensaje(e.getStripeError().getMessage());
             }else{
                 respuestaInfra.setMensaje("Error de conexion con Stripe");
                 
             }
             
        }
        // Respuesta final que recibira la interfaz grafica
        RespuestaCobroDTO respuestaUI = new RespuestaCobroDTO();
        respuestaUI.setExitoso(respuestaInfra.isExitoso());
        respuestaUI.setTipoTarjeta(respuestaInfra.getTipoTarjeta());
        
        if (respuestaInfra.isExitoso()) {
            respuestaUI.setMensaje("Cobro exitoso. Referencia: " + respuestaInfra.getIdTransaccion());
            respuestaUI.setIdTransaccion(respuestaInfra.getIdTransaccion());
        }else{
            respuestaUI.setMensaje(respuestaInfra.getMensaje());
        }
        return respuestaUI;
        
        
    }
    
    
    
    
    
}

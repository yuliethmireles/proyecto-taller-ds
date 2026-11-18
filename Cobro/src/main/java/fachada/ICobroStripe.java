/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fachada;

import infraestructura.dtos.*;

/**
 * Interfaz que define las operaciones para procesar 
 * cobros mediante la pasarela de Stripe.
 * @author Gael Galaviz
 */
public interface ICobroStripe {
    /**
     * Procesa un cobreo con tarjeta a partir de los datos enviados
     * @param peticion Objeto con el monto, descripcion, token del metodo se pago
     * @return Respues con el resultado de la operacion, referencian y tipo de tarjeta
     */
    public RespuestaCobroDTO procesarCobro(PeticionCobroDTO peticion);
    
}

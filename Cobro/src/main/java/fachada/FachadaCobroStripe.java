/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fachada;

import control.ControlCobroStripe;
import infraestructura.dtos.PeticionCobroDTO;
import infraestructura.dtos.RespuestaCobroDTO;

/**
 * Fachada que expone el servicio de cobros con Stripe hacia las otras capas
 * @author Gael Galaviz
 */
public class FachadaCobroStripe implements ICobroStripe{
    private final ControlCobroStripe controlCobro;
    /**
     * Inicializa la fachada creando una instancia del controlador de Stripe
     */
    public FachadaCobroStripe() {
        this.controlCobro = new ControlCobroStripe();
    }
    /**
     * Procesamiento del cobro al controlador de Stripe
     * @param peticion Datos del cobro a realizar
     * @return Resultado del cobro
     */
    @Override
    public RespuestaCobroDTO procesarCobro(PeticionCobroDTO peticion) {
        return controlCobro.ejecutarCobro(peticion);
    }
    
}

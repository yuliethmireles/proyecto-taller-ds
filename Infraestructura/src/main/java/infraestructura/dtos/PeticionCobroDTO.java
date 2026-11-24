/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package infraestructura.dtos;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class PeticionCobroDTO {
    private float monto;
    private String descripcion;
    private String tokenMetodoPago;

    public PeticionCobroDTO() {
    }
    
    
    public PeticionCobroDTO(float monto, String descripcion, String tokenMetodoPago) {
        this.monto = monto;
        this.descripcion = descripcion;
        this.tokenMetodoPago = tokenMetodoPago;
    }

    public float getMonto() {
        return monto;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTokenMetodoPago() {
        return tokenMetodoPago;
    }

    public void setTokenMetodoPago(String tokenMetodoPago) {
        this.tokenMetodoPago = tokenMetodoPago;
    }
    
    
    
}

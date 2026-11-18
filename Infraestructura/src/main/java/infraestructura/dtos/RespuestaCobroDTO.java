/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package infraestructura.dtos;

/**
 *
 * @author Gael Galaviz
 */
public class RespuestaCobroDTO {
    private boolean exitoso;
    private String mensaje;
    private String idTransaccion;
    private String tipoTarjeta;

    public RespuestaCobroDTO() {
    }

    public RespuestaCobroDTO(boolean exitoso, String mensaje, String idTransaccion, String tipoTarjeta) {
        this.exitoso = exitoso;
        this.mensaje = mensaje;
        this.idTransaccion = idTransaccion;
        this.tipoTarjeta = tipoTarjeta;
    }

    public String getTipoTarjeta() {
        return tipoTarjeta;
    }

    public void setTipoTarjeta(String tipoTarjeta) {
        this.tipoTarjeta = tipoTarjeta;
    }
    
    public boolean isExitoso() {
        return exitoso;
    }

    public void setExitoso(boolean exitoso) {
        this.exitoso = exitoso;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getIdTransaccion() {
        return idTransaccion;
    }

    public void setIdTransaccion(String idTransaccion) {
        this.idTransaccion = idTransaccion;
    }
    
    
}

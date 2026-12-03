package infraestructura.dtos;

/**
 *
 * @author Gael Galaviz
 */
public record RespuestaCobroDTO(boolean exitoso, String mensaje, String idTransaccion, String tipoTarjeta) {
    public static class Builder {
        private boolean exitoso;
        private String mensaje;
        private String idTransaccion;
        private String tipoTarjeta;

        public Builder() { 
            
        }

        public Builder TipoTarjeta(String tipoTarjeta) {
            this.tipoTarjeta = tipoTarjeta;
            return this;
        }

        public Builder Exitoso(boolean exitoso) {
            this.exitoso = exitoso;
            return this;
        }

        public Builder Mensaje(String mensaje) {
            this.mensaje = mensaje;
            return this;
        }
        
        public Builder IdTransaccion(String idTransaccion) {
            this.idTransaccion = idTransaccion;
            return this;
        }
        
        public RespuestaCobroDTO build() {
            return new RespuestaCobroDTO(exitoso, mensaje, idTransaccion, tipoTarjeta);
        }
    }

}

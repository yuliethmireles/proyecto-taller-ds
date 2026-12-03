package infraestructura.dtos;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public record PeticionCobroDTO(float monto, String descripcion, String tokenMetodoPago) {
    public static class Builder {
        private float monto;
        private String descripcion;
        private String tokenMetodoPago;
        
        public Builder setMonto(float monto) {
            this.monto = monto;
            return this;
        }

        public Builder setDescripcion(String descripcion) {
            this.descripcion = descripcion;
            return this;
        }

        public Builder setTokenMetodoPago(String tokenMetodoPago) {
            this.tokenMetodoPago = tokenMetodoPago;
            return this;
        }
        
        public PeticionCobroDTO build() {
            return new PeticionCobroDTO(monto, descripcion, tokenMetodoPago);
        }
        
    }

}

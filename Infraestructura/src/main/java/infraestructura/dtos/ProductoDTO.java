package infraestructura.dtos;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public record ProductoDTO(Long codigoProducto, String nombre, float precio) {
    public static class Builder {
        private Long codigoProducto;
        private String nombre;
        private float precio;
        
        public Builder codigoProducto(Long codigoProducto) {
            this.codigoProducto = codigoProducto;
            return this;
        }
        
        public Builder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }
        
        public Builder precio(float precio) {
            this.precio = precio;
            return this;
        }
        
        public ProductoDTO build() {
            return new ProductoDTO(codigoProducto, nombre, precio);
        }
    }
}

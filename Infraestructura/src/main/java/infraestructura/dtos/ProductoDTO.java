package infraestructura.dtos;

import infraestructura.enumeradores.TipoProducto;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public record ProductoDTO(Long id, String codigoProducto, String nombre, float precio, TipoProducto tipoProducto) {
    @Override
    public String toString() {
        return nombre;
    }
    public static class Builder {
        private Long id;
        private String codigoProducto;
        private String nombre;
        private float precio;
        private TipoProducto tipoProducto;
        
        public Builder codigoProducto(String codigoProducto) {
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
        
        public Builder tipoProducto(TipoProducto tipoProducto) {
            this.tipoProducto = tipoProducto;
            return this;
        }
        
        public Builder id(Long id) {
            this.id = id;
            return this;
        }
        public ProductoDTO build() {
            return new ProductoDTO(id,codigoProducto, nombre, precio, tipoProducto);
        }
    }
}

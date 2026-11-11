package infraestructura.dtos;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 * @author Pirown
 */
public record InventarioDTO(Long codigoInventario, ProductoDTO producto, int cantidadProducto) {
    public static class Builder {
        private Long codigoInventario;
        private ProductoDTO producto;
        private int cantidadProducto;
        
        public Builder codigoInventario(Long codigoInventario){
            this.codigoInventario = codigoInventario;
            return this;
        }
        
        public Builder producto(ProductoDTO producto) {
            this.producto = producto;
            return this;
        }
        
        public Builder cantidadProducto(int cantidadProducto){
            this.cantidadProducto = cantidadProducto;
            return this;
        }
        
        public InventarioDTO build() {
            return new InventarioDTO(codigoInventario, producto, cantidadProducto);
        }
    }

}

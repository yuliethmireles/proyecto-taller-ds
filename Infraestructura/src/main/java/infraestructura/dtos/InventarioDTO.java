package infraestructura.dtos;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 * @author Pirown
 */
public record InventarioDTO(Long codigoInventario, ProductoDTO producto, String noFactura, String proveedor, Integer cantidadProducto, float total) {
    public static class Builder {
        private Long codigoInventario;
        private ProductoDTO producto;
        private int cantidadProducto;
        private String noFactura;
        private String proveedor;
        private float total;
        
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
        
        public Builder noFactura(String noFactura) {
            this.noFactura = noFactura;
            return this;
        }
        
        public Builder proveedor(String proveedor) {
            this.proveedor = proveedor;
            return this;
        }
        
        public Builder total(float total) {
            this.total = total;
            return this;
        }
        
        public InventarioDTO build() {
            return new InventarioDTO(codigoInventario, producto, noFactura, proveedor, cantidadProducto, total);
        }
    }

}

package infraestructura.dtos;

import com.sun.jdi.IntegerType;

/**
 *
 * @author Gael Galaviz
 */
public record DetalleOrdenDTO (Long idDetalle, ProductoDTO producto, Integer cantidad){
    
    public static class Builder{
        private Long idDetalle;
        private ProductoDTO producto;
        private Integer cantidad;

        public Builder idDetalle(Long idDetalle) {
            this.idDetalle = idDetalle;
            return this;
        }

        public Builder Producto(ProductoDTO producto) {
            this.producto = producto;
            return this;
        }

        public Builder Cantidad(Integer cantidad) {
            this.cantidad = cantidad;
            return this;
        }
        
        public DetalleOrdenDTO build(){
            
            return new DetalleOrdenDTO(idDetalle, producto, cantidad);
            
        }
        
        
    }
}


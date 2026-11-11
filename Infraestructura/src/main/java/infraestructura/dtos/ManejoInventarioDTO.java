package infraestructura.dtos;

import infraestructura.enumeradores.TipoMovimiento;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 * @author Pirown
 */
public record ManejoInventarioDTO (String nombreProducto, int cantidad, TipoMovimiento movimientoRealizar) {
    public static class Builder {
        private String nombreProducto;
        private int cantidad;
        private TipoMovimiento movimientoRealizar;
        
        public Builder() {
            this.movimientoRealizar = movimientoRealizar.AGREGAR;
        }
        
        public Builder nombreProducto(String nombreProducto) {
            this.nombreProducto = nombreProducto;
            return this;
        }
        
        public Builder cantidad(int cantidad) {
            this.cantidad = cantidad;
            return this;
        }
        
        public Builder moviminetoRealizar(TipoMovimiento movimientoRealizar){
            this.movimientoRealizar = movimientoRealizar;
            return this;
        }
        
        public ManejoInventarioDTO build() {
            return new ManejoInventarioDTO(nombreProducto, cantidad, movimientoRealizar);
        }
    }
}

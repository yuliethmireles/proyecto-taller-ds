package infraestructura.dtos;

import infraestructura.enumeradores.Pago;
import java.time.LocalDateTime;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 * @author Pirown
 */
public record VentaDTO(Long idVenta, LocalDateTime fecha, Pago metodoPago, double total, OrdenServicioDTO orden) {
    public static class Builder {
        private Long idVenta;
        private LocalDateTime fecha;
        private Pago metodoPago;
        private double total;
        private OrdenServicioDTO orden;
        
        public Builder idVenta(Long idVenta) {
            this.idVenta = idVenta;
            return this;
        }
        
        public Builder fecha(LocalDateTime fecha) {
            this.fecha = fecha;
            return this;
        }
        
        public Builder metodoPago(Pago metodoPago) {
            this.metodoPago = metodoPago;
            return this;
        }
        
        public Builder total(double total) {
            this.total = total;
            return this;
        }
        
        public Builder ordenServicio(OrdenServicioDTO orden) {
            this.orden = orden;
            return this;
        }
        
        public VentaDTO build() {
            return new VentaDTO(idVenta, fecha, metodoPago, total, orden);
        }
    }

}
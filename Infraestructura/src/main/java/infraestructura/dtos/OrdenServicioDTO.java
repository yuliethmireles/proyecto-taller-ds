package infraestructura.dtos;

import infraestructura.enumeradores.Estado;
import java.time.LocalDateTime;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public record OrdenServicioDTO (Long idOrden, LocalDateTime fechaHora, String tipoOrden, Estado estado, String diagnostico, VehiculoDTO vehiculo, UsuarioDTO usuario) {
    public static class Builder {
        private Long idOrden;
        private LocalDateTime fechaHora;
        private String tipoOrden;
        private Estado estado;
        private String diagnostico;
        private VehiculoDTO vehiculo;
        private UsuarioDTO usuario;

        public Builder() {
            this.fechaHora = LocalDateTime.now();
            this.estado = Estado.EN_PROCESO;
        }

        public Builder idOrden(Long idOrden) {
            this.idOrden = idOrden;
            return this;
        }

        public Builder fechaHora(LocalDateTime fechaHora) {
            this.fechaHora = fechaHora;
            return this;
        }

        public Builder tipoOrden(String tipoOrden) {
            this.tipoOrden = tipoOrden;
            return this;
        }

        public Builder estado(Estado estado) {
            this.estado = estado;
            return this;
        }

        public Builder diagnostico(String diagnostico) {
            this.diagnostico = diagnostico;
            return this;
        }

        public Builder vehiculo(VehiculoDTO vehiculo) {
            this.vehiculo = vehiculo;
            return this;
        }

        public Builder usuario(UsuarioDTO usuario) {
            this.usuario = usuario;
            return this;
        }
        
        public OrdenServicioDTO build(){
            return new OrdenServicioDTO( idOrden, fechaHora, tipoOrden, estado, diagnostico, vehiculo, usuario);
        }

    }

}

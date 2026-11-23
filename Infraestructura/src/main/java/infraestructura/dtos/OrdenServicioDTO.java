package infraestructura.dtos;

import infraestructura.enumeradores.Estado;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public record OrdenServicioDTO (Long idOrden, LocalDateTime fechaHora, String telefono,String tipoOrden, Estado estado, String diagnostico, VehiculoDTO vehiculo, UsuarioDTO usuario, ClienteDTO cliente, List<DetalleOrdenDTO> detalles) {

    public static class Builder {
        private Long idOrden;
        private LocalDateTime fechaHora;
        private String tipoOrden;
        private String telefono;
        private Estado estado;
        private String diagnostico;
        private VehiculoDTO vehiculo;
        private UsuarioDTO usuario;
        private ClienteDTO cliente;
        private List<DetalleOrdenDTO> detalles = new ArrayList<>();

       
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
        
        public Builder cliente(ClienteDTO cliente) {
            this.cliente = cliente;
            return this;
        }
        
        public Builder telefono(String telefono) {
            this.telefono = telefono;
            return this;
        }

      

        public Builder detalles(List<DetalleOrdenDTO> detalles) {
            this.detalles = detalles;
            return this;
        }
        
        
        public OrdenServicioDTO build(){
            return new OrdenServicioDTO( idOrden, fechaHora, telefono,tipoOrden,estado, diagnostico, vehiculo, usuario, cliente, detalles);
        }

    }

}

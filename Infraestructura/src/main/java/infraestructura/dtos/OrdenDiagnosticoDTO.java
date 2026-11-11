package infraestructura.dtos;

import infraestructura.enumeradores.Estado;
import java.time.LocalDateTime;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 * @author Pirown
 */
public record OrdenDiagnosticoDTO(Long idDiagnostico, VehiculoDTO vehiculo, LocalDateTime fecha, String diagnostico, Estado estado) {
    public static class Builder {
        private Long idDiagnostico;
        private VehiculoDTO vehiculo;
        private LocalDateTime fecha;
        private String diagnostico;
        private Estado estado;
        
        public Builder() {
            this.fecha = LocalDateTime.now();
        }
        
        public Builder idDiagnostico(Long idDiagnostico) {
            this.idDiagnostico = idDiagnostico;
            return this;
        }
        
        public Builder vehiculo(VehiculoDTO vehiculo) {
            this.vehiculo = vehiculo;
            return this;
        }
        
        public Builder fecha(LocalDateTime fecha) {
            this.fecha = fecha;
            return this;
        }
        
        public Builder diagnostico(String diagnostico){
            this.diagnostico = diagnostico;
            return this;
        }
        
        public Builder estado(Estado estado) {
            this.estado = estado;
            return this;
        }
        
        public OrdenDiagnosticoDTO build(){
            return new OrdenDiagnosticoDTO(idDiagnostico, vehiculo, fecha, diagnostico, estado);
        }
    }

}
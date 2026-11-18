package infraestructura.dtos;

import java.time.LocalDateTime;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 * @author Pirown
 */
public record OrdenDiagnosticoDTO(Long idDiagnostico, LocalDateTime fecha, String estadoMotor, String estadoFrenos, String estadoSuspension, String estadoElectrico) {
    public static class Builder {
        private Long idDiagnostico;
        private LocalDateTime fecha; 
        private String estadoMotor;
        private String estadoFrenos;
        private String estadoSuspension;
        private String estadoElectrico;
        
        public Builder() {
            this.fecha = LocalDateTime.now();
        }
        
        public Builder idDiagnostico(Long idDiagnostico) {
            this.idDiagnostico = idDiagnostico;
            return this;
        }
        
        public Builder estadoMotor(String estadoMotor) {
            this.estadoMotor = estadoMotor;
            return this;
        }
        
        public Builder estadoFrenos(String estadoFrenos) {
            this.estadoFrenos = estadoFrenos;
            return this;
        }
        
        public Builder fecha(LocalDateTime fecha) {
            this.fecha = fecha;
            return this;
        }
        
        public Builder estadoSuspension(String estadoSuspension){
            this.estadoSuspension = estadoSuspension;
            return this;
        }
        
        public Builder estadoElectrico(String estadoElectrico) {
            this.estadoElectrico = estadoElectrico;
            return this;
        }
        
        public OrdenDiagnosticoDTO build(){
            return new OrdenDiagnosticoDTO(idDiagnostico, fecha, estadoMotor, estadoFrenos, estadoSuspension, estadoElectrico);
        }
    }

}
package infraestructura.dtos;

import infraestructura.enumeradores.Condicion;
import java.time.LocalDateTime;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 * @author Pirown
 */
public record OrdenDiagnosticoDTO(Long idDiagnostico, LocalDateTime fecha, Condicion estadoMotor, Condicion estadoFrenos, Condicion estadoSuspension, Condicion estadoElectrico, OrdenServicioDTO ordenServicio) {
    public static class Builder {
        private Long idDiagnostico;
        private LocalDateTime fecha; 
        private Condicion estadoMotor;
        private Condicion estadoFrenos;
        private Condicion estadoSuspension;
        private OrdenServicioDTO ordenServicioDTO;
        private Condicion estadoElectrico;
        
        public Builder() {
            this.fecha = LocalDateTime.now();
        }
        
        public Builder idDiagnostico(Long idDiagnostico) {
            this.idDiagnostico = idDiagnostico;
            return this;
        }
        
        public Builder estadoMotor(Condicion estadoMotor) {
            this.estadoMotor = estadoMotor;
            return this;
        }
        
        public Builder estadoFrenos(Condicion estadoFrenos) {
            this.estadoFrenos = estadoFrenos;
            return this;
        }
        
        public Builder fecha(LocalDateTime fecha) {
            this.fecha = fecha;
            return this;
        }
        
        public Builder estadoSuspension(Condicion estadoSuspension){
            this.estadoSuspension = estadoSuspension;
            return this;
        }
        
        public Builder estadoElectrico(Condicion estadoElectrico) {
            this.estadoElectrico = estadoElectrico;
            return this;
        }
        
        public Builder ordenServicio(OrdenServicioDTO ordenServicioDTO) {
            this.ordenServicioDTO = ordenServicioDTO;
            return this;
        }
        
        public OrdenDiagnosticoDTO build(){
            return new OrdenDiagnosticoDTO(idDiagnostico, fecha, estadoMotor, estadoFrenos, estadoSuspension, estadoElectrico,ordenServicioDTO);
        }
    }

}
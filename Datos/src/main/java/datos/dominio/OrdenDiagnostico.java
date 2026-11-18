package datos.dominio;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Pirown
 */
@Entity
@Table(name = "ordenes_diagnostico")
public class OrdenDiagnostico implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_diagnostico")
    private Long idDiagnostico;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Column(name = "estado_Motor", nullable = true)
    private String estadoMotor;

    @Column(name = "estado_Frenos", nullable = true)
    private String estadoFrenos;
    
    @Column(name = "estado_Suspension", nullable = true)
    private String estadoSuspension;
    
    @Column(name = "estado_Electrico", nullable = true)
    private String estadoElectrico;

    public OrdenDiagnostico() {
    }

    public OrdenDiagnostico(Long idDiagnostico, LocalDateTime fecha, String estadoMotor, String estadoFrenos, String estadoSuspension, String estadoElectrico) {
        this.idDiagnostico = idDiagnostico;
        this.fecha = fecha;
        this.estadoMotor = estadoMotor;
        this.estadoFrenos = estadoFrenos;
        this.estadoSuspension = estadoSuspension;
        this.estadoElectrico = estadoElectrico;
    }

    public Long getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(Long idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getEstadoMotor() {
        return estadoMotor;
    }

    public void setEstadoMotor(String estadoMotor) {
        this.estadoMotor = estadoMotor;
    }

    public String getEstadoFrenos() {
        return estadoFrenos;
    }

    public void setEstadoFrenos(String estadoFrenos) {
        this.estadoFrenos = estadoFrenos;
    }

    public String getEstadoSuspension() {
        return estadoSuspension;
    }

    public void setEstadoSuspension(String estadoSuspension) {
        this.estadoSuspension = estadoSuspension;
    }

    public String getEstadoElectrico() {
        return estadoElectrico;
    }

    public void setEstadoElectrico(String estadoElectrico) {
        this.estadoElectrico = estadoElectrico;
    }

    

}

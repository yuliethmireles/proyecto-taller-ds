package datos.dominio;

import infraestructura.enumeradores.Condicion;
import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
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

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_Motor", nullable = true)
    private Condicion estadoMotor;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_Frenos", nullable = true)
    private Condicion estadoFrenos;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_Suspension", nullable = true)
    private Condicion estadoSuspension;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_Electrico", nullable = true)
    private Condicion estadoElectrico;
    
    @ManyToOne()
    @JoinColumn(name = "id_orden", nullable = false)
    private OrdenServicio ordenServicio;

    public OrdenDiagnostico() {
    }

    public OrdenDiagnostico(Long idDiagnostico, LocalDateTime fecha, Condicion estadoMotor, Condicion estadoFrenos, Condicion estadoSuspension, Condicion estadoElectrico, OrdenServicio ordenServicio) {
        this.idDiagnostico = idDiagnostico;
        this.fecha = fecha;
        this.estadoMotor = estadoMotor;
        this.estadoFrenos = estadoFrenos;
        this.ordenServicio = ordenServicio;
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

    public Condicion getEstadoMotor() {
        return estadoMotor;
    }

    public void setEstadoMotor(Condicion estadoMotor) {
        this.estadoMotor = estadoMotor;
    }

    public Condicion getEstadoFrenos() {
        return estadoFrenos;
    }

    public void setEstadoFrenos(Condicion estadoFrenos) {
        this.estadoFrenos = estadoFrenos;
    }

    public Condicion getEstadoSuspension() {
        return estadoSuspension;
    }

    public void setEstadoSuspension(Condicion estadoSuspension) {
        this.estadoSuspension = estadoSuspension;
    }

    public Condicion getEstadoElectrico() {
        return estadoElectrico;
    }

    public void setEstadoElectrico(Condicion estadoElectrico) {
        this.estadoElectrico = estadoElectrico;
    }

    public OrdenServicio getOrdenServicio() {
        return ordenServicio;
    }

    public void setOrdenServicio(OrdenServicio ordenServicio) {
        this.ordenServicio = ordenServicio;
    }


}

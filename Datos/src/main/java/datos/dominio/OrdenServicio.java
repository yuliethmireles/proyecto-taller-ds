package datos.dominio;


import infraestructura.enumeradores.Estado;
import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.*;

/**
 *
 * @author LABCISCO-PC072
 */
@Entity
@Table(name = "ordenes_servicio")
public class OrdenServicio implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_orden")
    private Integer idOrden;
    

    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Column(name = "tipo_orden", nullable = false)
    private String tipoOrden;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @Column(name = "diagnostico", nullable = true)
    private String diagnostico;

    @ManyToOne()
    @JoinColumn(name = "id_vehiculo", nullable = false)
    private Vehiculo vehiculo;

    @ManyToOne()
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    public OrdenServicio() {
    }

    public OrdenServicio(LocalDateTime fechaHora, String tipoOrden, Estado estado, String diagnostico, Vehiculo vehiculo, Usuario usuario) {
        this.fechaHora = fechaHora;
        this.tipoOrden = tipoOrden;
        this.estado = estado;
        this.diagnostico = diagnostico;
        this.vehiculo = vehiculo;
        this.usuario = usuario;
    }

    public Integer getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(Integer idOrden) {
        this.idOrden = idOrden;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getTipoOrden() {
        return tipoOrden;
    }

    public void setTipoOrden(String tipoOrden) {
        this.tipoOrden = tipoOrden;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "OrdenServicio{" + "idOrden=" + idOrden + ", fechaHora=" + fechaHora + ", tipoOrden=" + tipoOrden + ", estado=" + estado + '}';
    }
}

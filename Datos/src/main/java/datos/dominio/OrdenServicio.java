package datos.dominio;


import infraestructura.enumeradores.Estado;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import javax.persistence.*;

/**
 *
 * @author Yulieth Mireles
 */
@Entity
@Table(name = "ordenes_servicio")
public class OrdenServicio implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_orden")
    private Long idOrden;
    
    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Column(name = "tipo_orden", nullable = false)
    private String tipoOrden;
    
    @Column(name = "telefono", nullable = false)
    private String telefono;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @OneToOne
    @JoinColumn(name = "idDiagnostico", nullable = true)
    private OrdenDiagnostico diagnostico;

    @ManyToOne()
    @JoinColumn(name = "id_vehiculo", nullable = false)
    private Vehiculo vehiculo;
    
    @ManyToOne()
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne()
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;
    
    
    @OneToMany(mappedBy = "orden", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<DetalleOrden> detalles;

    public OrdenServicio() {
    }

    public OrdenServicio(LocalDateTime fechaHora, String tipoOrden, String telefono, Estado estado, OrdenDiagnostico diagnostico, Vehiculo vehiculo, Cliente cliente, Usuario usuario, List<DetalleOrden> detalles) {
        this.fechaHora = fechaHora;
        this.tipoOrden = tipoOrden;
        this.telefono = telefono;
        this.estado = estado;
        this.diagnostico = diagnostico;
        this.vehiculo = vehiculo;
        this.cliente = cliente;
        this.usuario = usuario;
        this.detalles = detalles;
    }

    

    public Long getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(Long idOrden) {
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

    public OrdenDiagnostico getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(OrdenDiagnostico diagnostico) {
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

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<DetalleOrden> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleOrden> detalles) {
        this.detalles = detalles;
    }
    

    @Override
    public String toString() {
        return "OrdenServicio{" + "idOrden=" + idOrden + ", fechaHora=" + fechaHora + ", tipoOrden=" + tipoOrden + ", estado=" + estado + '}';
    }
}

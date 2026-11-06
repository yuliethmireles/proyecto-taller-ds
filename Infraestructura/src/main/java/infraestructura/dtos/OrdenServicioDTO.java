package infraestructura.dtos;

import infraestructura.enumeradores.Estado;
import java.time.LocalDateTime;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenServicioDTO {

    private int idOrden;
    private LocalDateTime fechaHora;
    private String tipoOrden;
    private Estado estado;
    private String diagnostico;
    private VehiculoDTO vehiculo;
    private UsuarioDTO usuario;

    public OrdenServicioDTO() {

    }

    public OrdenServicioDTO(int idOrden, LocalDateTime fechaHora, String tipoOrden, Estado estado, String diagnostico, VehiculoDTO vehiculo, UsuarioDTO usuario) {
        this.idOrden = idOrden;
        this.fechaHora = fechaHora;
        this.tipoOrden = tipoOrden;
        this.estado = estado;
        this.diagnostico = diagnostico;
        this.vehiculo = vehiculo;
        this.usuario = usuario;
    }

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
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

    public VehiculoDTO getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(VehiculoDTO vehiculo) {
        this.vehiculo = vehiculo;
    }

    public UsuarioDTO getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioDTO usuario) {
        this.usuario = usuario;
    }

}

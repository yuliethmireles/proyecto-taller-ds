package infraestructura.dtos;

import java.util.*;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ClienteDTO {

    private int id;
    private String nombre;
    private String telefono;
    private String correo;
    private String direccion;
    private List<VehiculoDTO> vehiculos;

    public ClienteDTO() {
    }

    public ClienteDTO(int id, String nombre, String telefono, String correo, String direccion, List<VehiculoDTO> vehiculos) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.vehiculos = vehiculos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<VehiculoDTO> getVehiculos() {
        return vehiculos;
    }

    public void setVehiculos(List<VehiculoDTO> vehiculos) {
        this.vehiculos = vehiculos;
    }

}

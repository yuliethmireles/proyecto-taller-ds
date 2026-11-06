package infraestructura.dtos;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class UsuarioDTO {

    private int idUsuario;
    private String nombre;
    private String contrasenia;
    private String rol;

    public UsuarioDTO() {

    }

    public UsuarioDTO(int idUsuario, String nombre, String contrasenia, String rol) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.contrasenia = contrasenia;
        this.rol = rol;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

}

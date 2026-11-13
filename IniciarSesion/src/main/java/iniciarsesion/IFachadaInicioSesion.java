package iniciarsesion;

import infraestructura.dtos.UsuarioDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IFachadaInicioSesion {
    public UsuarioDTO inicioSesion(String nombre, String contrasenia) throws Exception;
    public void registraUsuario(UsuarioDTO usuario) throws Exception;
}



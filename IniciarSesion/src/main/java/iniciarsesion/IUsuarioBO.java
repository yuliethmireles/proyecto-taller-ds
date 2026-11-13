package iniciarsesion;

import infraestructura.dtos.UsuarioDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IUsuarioBO {
    public UsuarioDTO validarCredencial(String contrasenia, String nombre) throws Exception;
    public void registraUsuario(UsuarioDTO usuario) throws Exception;
}

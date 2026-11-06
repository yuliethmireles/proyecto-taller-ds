package negocio.interfacesbos;

import infraestructura.dtos.UsuarioDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IUsuarioBO {
    public UsuarioDTO validarCredencial(String contrasenia, String correo);   
}

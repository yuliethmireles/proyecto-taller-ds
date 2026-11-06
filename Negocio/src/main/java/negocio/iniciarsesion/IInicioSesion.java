package negocio.iniciarsesion;

import infraestructura.dtos.UsuarioDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IInicioSesion {
    public UsuarioDTO inicioSesion(String correo, String contrasenia);
    
}



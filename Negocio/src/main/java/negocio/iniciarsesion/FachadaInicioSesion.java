package negocio.iniciarsesion;

import infraestructura.dtos.UsuarioDTO;
import negocio.interfacesbos.IUsuarioBO;


/**
 * @author Gael Galaviz
 * @author Yulieth Mireles
 */
public class FachadaInicioSesion {
    
    private final IUsuarioBO Usuarios ;

    public FachadaInicioSesion(IUsuarioBO Usuarios) {
        this.Usuarios = Usuarios;
    }
    public UsuarioDTO iniciarSesion(String correo, String contraseña ){
        return Usuarios.validarCredencial(contraseña, correo);
    }
    
}

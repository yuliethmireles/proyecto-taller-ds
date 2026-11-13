package iniciarsesion;

import infraestructura.dtos.UsuarioDTO;


/**
 * @author Gael Galaviz
 * @author Yulieth Mireles
 */
public class FachadaInicioSesion implements IFachadaInicioSesion{
    
    private final IUsuarioBO usuarioBO;

    public FachadaInicioSesion() {
        this.usuarioBO = new UsuarioBO();
    }
    
    public FachadaInicioSesion(IUsuarioBO usuarioBO) {
        this.usuarioBO = usuarioBO;
    }
    
    @Override
    public UsuarioDTO inicioSesion(String nombre, String contrasenia)  throws Exception{
        return usuarioBO.validarCredencial(contrasenia, nombre);
    }

    @Override
    public void registraUsuario(UsuarioDTO usuario) throws Exception {
        usuarioBO.registraUsuario(usuario);
    }

}

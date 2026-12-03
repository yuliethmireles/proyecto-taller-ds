package iniciarsesion;

import infraestructura.dtos.UsuarioDTO;


/**
 * Clase que interacia con el BO pero no con los DAO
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
    
    /**
     * Permite validar los datos del inicio de sesion 
     * @param nombre recibe el nombre del usuario del inicio de sesion
     * @param contrasenia recibe la contraseña del usuario
     * @return el usuario si es que lo encontro 
     * @throws Exception 
     */
    @Override
    public UsuarioDTO inicioSesion(String nombre, String contrasenia)  throws Exception{
        return usuarioBO.validarCredencial(contrasenia, nombre);
    }

    /**
     * Permite registrar un nuevo usuario 
     * @param usuario recibe un usuario con sus respectivos valores 
     * @throws Exception 
     */
    @Override
    public void registraUsuario(UsuarioDTO usuario) throws Exception {
        usuarioBO.registraUsuario(usuario);
    }

}

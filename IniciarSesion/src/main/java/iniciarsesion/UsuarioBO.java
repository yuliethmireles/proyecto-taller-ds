package iniciarsesion;

import datos.daos.UsuarioDAO;
import datos.dominio.Usuario;
import infraestructura.dtos.UsuarioDTO;

/**
 * Clase que interactua con los DAOS 
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class UsuarioBO implements IUsuarioBO {
    private final UsuarioDAO usuarioDAO;
    
    public UsuarioBO() {
        this.usuarioDAO = new UsuarioDAO();
    }

    /**
     * Valida que existan los datos del usuario que se estan ingresando
     * @param contrasenia recibe la contraseña del inicio de sesion
     * @param nombre recibe el nombre del usuario del inicio de sesion
     * @return el usuario si es que lo encontro
     * @throws Exception 
     */
    @Override
    public UsuarioDTO validarCredencial(String contrasenia, String nombre)throws Exception{
        Usuario entidad = usuarioDAO.consultarPorNombre(nombre.trim());
        if(entidad==null) {
            throw new Exception("No existe ningun usuario con ese nombre");
        }
        if(!entidad.getContrasenia().equals(contrasenia)) {
            throw new Exception("La contraseña ingresada no corresponde a ese usuario");
        }
        return UsuarioMapper.toDTO(entidad);
    }

    /**
     * Permite registrar un nuevo usuario
     * @param usuario recibe el usuario con sus respectivos valores
     * @throws Exception 
     */
    @Override
    public void registraUsuario(UsuarioDTO usuario) throws Exception {
        validarUsuario(usuario);
        Usuario entidad = UsuarioMapper.toEntity(usuario);
        usuarioDAO.guardarUsuario(entidad);
    }
    
    /**
     * Valida que los campos esten correspondientes se llenen
     * @param dto
     * @throws Exception 
     */
    private void validarUsuario(UsuarioDTO dto) throws Exception {
        if(dto==null) {
            throw new IllegalArgumentException("Los datos del usuario no pueden ser nulos");
        }
        if(dto.nombre()==null || dto.nombre().trim().isEmpty()) {
            throw new Exception("El nombre del usuario es obligatorio");
        }
        if(dto.contrasenia()==null || dto.contrasenia().trim().isEmpty()) {
            throw new Exception("La contraseña es obligatorio");
        }
        if(dto.rol()==null) {
            throw new Exception("El rol es obligatorio");
        }
    }

}

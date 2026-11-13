package iniciarsesion;

import datos.dominio.Usuario;
import infraestructura.dtos.UsuarioDTO;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class UsuarioMapper {
    public static UsuarioDTO toDTO(Usuario entidad){
        if (entidad == null) {
            return null;
        }
        
        UsuarioDTO dto = new UsuarioDTO.Builder()
                .idUsuario(entidad.getIdUsuario())
                .nombre(entidad.getNombre())
                .contrasenia(entidad.getContrasenia())
                .rol(entidad.getRol())
                .build();
        
        return dto;
    }
    public static Usuario toEntity(UsuarioDTO dto){
        if (dto == null) {
            return null;
        }
        Usuario entidad = new Usuario();
        if(dto.idUsuario()!=null && dto.idUsuario()>0) {
            entidad.setIdUsuario(dto.idUsuario());
        }
        entidad.setNombre(dto.nombre());
        entidad.setContrasenia(dto.contrasenia());
        entidad.setRol(dto.rol());
        return entidad;
        
    }
}

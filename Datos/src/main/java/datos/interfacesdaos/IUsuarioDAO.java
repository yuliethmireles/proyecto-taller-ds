package datos.interfacesdaos;
import infraestructura.dtos.UsuarioDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IUsuarioDAO {

    public void guardarUsuario(UsuarioDTO usuario);

    public UsuarioDTO consultarPorId(int idUsuario);

    public UsuarioDTO consultarPorCorreo(String correo);

    public List<UsuarioDTO> consultarPorNombre(String nombre);

    public void actualizarUsuario(UsuarioDTO usuario);

    public void eliminarUsuario(int idUsuario);
}

package datos.interfacesdaos;
import datos.dominio.Usuario;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IUsuarioDAO {

    public void guardarUsuario(Usuario usuario);

    public Usuario consultarPorId(int idUsuario);

    public Usuario consultarPorCorreo(String correo);

    public List<Usuario> consultarPorNombre(String nombre);

    public void actualizarUsuario(Usuario usuario);

    public void eliminarUsuario(int idUsuario);
}

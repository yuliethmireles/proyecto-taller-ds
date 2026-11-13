package datos.interfacesdaos;
import datos.dominio.Usuario;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IUsuarioDAO {

    public void guardarUsuario(Usuario usuario);

    public Usuario consultarPorId(int idUsuario);

    public Usuario consultarPorNombre(String nombre);

    public void actualizarUsuario(Usuario usuario);

    public void eliminarUsuario(int idUsuario);
}

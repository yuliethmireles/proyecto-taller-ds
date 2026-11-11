package datos.interfacesdaos;

import datos.dominio.Cliente;
import java.util.List;

/**
 * @author Gael Galaviz
 * @author Yulieth Mireles
 */
public interface IClienteDAO {

    public void guardarCliente(Cliente cliente);

    public Cliente consultarPorId(int id);

    public List<Cliente> buscarPorNombre(String nombre);

    public void actualizarCliente(Cliente cliente);

    public void eliminarCliente(int idCliente);

}

package datos.interfacesdaos;

import infraestructura.dtos.ClienteDTO;
import java.util.List;

/**
 * @author Gael Galaviz
 * @author Yulieth Mireles
 */
public interface IClienteDAO {

    public void guardarCliente(ClienteDTO cliente);

    public ClienteDTO consultarPorId(int id);

    public List<ClienteDTO> buscarPorNombre(String nombre);

    public void actualizarCliente(ClienteDTO cliente);

    public void eliminarCliente(int idCliente);

}

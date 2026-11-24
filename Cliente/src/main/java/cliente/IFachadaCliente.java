package cliente;

import infraestructura.dtos.ClienteDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IFachadaCliente {
    public ClienteDTO obtenerClienteId(Long id) throws Exception;
    public void registrarCliente(ClienteDTO dto) throws Exception;
    public List<ClienteDTO> buscarCliente(String nombre) throws Exception;
    public void actualizarCliente(ClienteDTO dto) throws Exception;
    public void eliminarCliente(Long idCliente) throws Exception;
    public List<ClienteDTO> consultarTodos();
    
}

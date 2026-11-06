package negocio.interfacesbos;

import infraestructura.dtos.ClienteDTO;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IClienteBO {
    public List<ClienteDTO> buscarCliente(String nombre);
    public void registrarCliente(ClienteDTO dto);
    public ClienteDTO obtenerClientePorID(int idCliente);
    public void actualizarCliente(ClienteDTO dto);
    public void eliminarCliente(int idCliente);
    
    
    
}

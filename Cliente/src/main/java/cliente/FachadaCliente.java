package cliente;

import infraestructura.dtos.ClienteDTO;
import java.util.List;


/**
 * @author Gael Galaviz
 * @author Yulieth Mireles
 */
public class FachadaCliente implements IFachadaCliente{
    private final IClienteBO clientes ;

    public FachadaCliente() {
        this.clientes = new ClienteBO();
    }
    
    public FachadaCliente(IClienteBO clientes) {
        this.clientes = clientes;
    }

    @Override
    public ClienteDTO obtenerClienteId(Long id)  throws Exception{
        return clientes.obtenerClientePorID(id);
    }

    @Override
    public void registrarCliente(ClienteDTO dto)  throws Exception{
        clientes.registrarCliente(dto);
    }

    @Override
    public List<ClienteDTO> buscarCliente(String nombre) throws Exception {
        return clientes.buscarCliente(nombre);
    }

    @Override
    public void actualizarCliente(ClienteDTO dto)  throws Exception{
        clientes.actualizarCliente(dto);
    }

    @Override
    public void eliminarCliente(Long idCliente)  throws Exception{
        clientes.eliminarCliente(idCliente);
    }

    @Override
    public List<ClienteDTO> consultarTodos() {
        return clientes.consultarTodos();
    }
    

}

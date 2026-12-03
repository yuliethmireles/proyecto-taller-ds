package cliente;

import infraestructura.dtos.ClienteDTO;
import java.util.List;


/**
 * Clase que interactua con los BO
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

    /**
     * Permite registrar a un nuevo cliente
     * @param dto recibe un cliente con sus respectivos valores
     * @throws Exception 
     */
    @Override
    public void registrarCliente(ClienteDTO dto)  throws Exception{
        clientes.registrarCliente(dto);
    }

    /**
     * Permite buscar un cliente en base a su nombre
     * @param nombre recibe el nombre del cliente como parametro
     * @return una lista con los clientes asosiados a ese nombre
     * @throws Exception 
     */
    @Override
    public List<ClienteDTO> buscarCliente(String nombre) throws Exception {
        return clientes.buscarCliente(nombre);
    }

    /**
     * Permite actualizar un cliente 
     * @param dto recibe el cliente con sus nuevos valores
     * @throws Exception 
     */
    @Override
    public void actualizarCliente(ClienteDTO dto)  throws Exception{
        clientes.actualizarCliente(dto);
    }

    /**
     * Permite eliminar un cliente en base a el id con el que esta registrado
     * @param idCliente recibe como parametro id del cliente
     * @throws Exception 
     */
    @Override
    public void eliminarCliente(Long idCliente)  throws Exception{
        clientes.eliminarCliente(idCliente);
    }

    /**
     * Permite consultar todos los clientes
     * @return una lista de clientes 
     */
    @Override
    public List<ClienteDTO> consultarTodos() {
        return clientes.consultarTodos();
    }
    

}

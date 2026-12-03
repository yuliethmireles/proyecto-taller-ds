package cliente;

import datos.daos.ClienteDAO;
import datos.dominio.Cliente;
import datos.interfacesdaos.IClienteDAO;
import infraestructura.dtos.ClienteDTO;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase que interactua directamente con los DAO
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ClienteBO implements IClienteBO {
    private final IClienteDAO clienteDAO;

    public ClienteBO() {
        this.clienteDAO = new ClienteDAO();
    }
    
    /**
     * Permite buscar un cliente con su nombre
     * @param nombre recibe el nombre del cliente
     * @return una lista de clientes con dichos nombres
     */
    @Override
    public List<ClienteDTO> buscarCliente(String nombre) {
        List<Cliente> clientes = clienteDAO.buscarPorNombre(nombre.trim());
        return clientes.stream()
                .map(ClienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Permite registrar a un nuevo cliente
     * @param dto recibe un cliente con sus respectivos datos
     * @throws Exception 
     */
    @Override
    public void registrarCliente(ClienteDTO dto)throws Exception{
        validarCliente(dto);
        Cliente entidad = ClienteMapper.toEntity(dto);
        clienteDAO.guardarCliente(entidad);
    }

    /**
     * Permite consultar un cliente en base a el id con el que fue registrado
     * @param idCliente recib el id del cliente 
     * @return el cliente si es que lo encontro 
     * @throws Exception 
     */
    @Override
    public ClienteDTO obtenerClientePorID(Long idCliente) throws Exception {
        Cliente entidad = clienteDAO.consultarPorId(idCliente);
        if(entidad==null) {
            throw new Exception("No se encontro ningun cliente con el ID: "+idCliente);
        }
        return ClienteMapper.toDTO(entidad);
    }

    /**
     * Permite actualizar los valores de un cliente 
     * @param dto recibe el cliente con sus nuevos valores
     * @throws Exception 
     */
    @Override
    public void actualizarCliente(ClienteDTO dto) throws Exception{
        validarCliente(dto);
        Cliente clienteActualizar = clienteDAO.consultarPorId(dto.id());
        if(clienteActualizar==null) {
            throw new Exception("El cliente que estas intentando actualizar no existe");
        }
        Cliente entidad = ClienteMapper.toEntity(dto);
        clienteDAO.actualizarCliente(entidad);
    }
    
    /**
     * Permite consultar todos los clientes
     * @return una lista con todos los clientes
     */
    @Override
    public List<ClienteDTO> consultarTodos() {
        List<Cliente> clientes = clienteDAO.consultarTodos();
        return clientes.stream()
                .map(ClienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Permite eliminar un cliente en base a el id con el que se registro
     * @param idCliente recibe el id del cleinte como parametro
     * @throws Exception 
     */
    @Override
    public void eliminarCliente(Long idCliente) throws Exception{
        Cliente entidad = clienteDAO.consultarPorId(idCliente);
        if(entidad==null) {
            throw new Exception("El cliente que desear eliminar no existe");
        }
        clienteDAO.eliminarCliente(idCliente);
    }
    
    /**
     * Permite validar que los datos que son necesarios a llenar se completen antes de registrar al cliente
     * @param dto recibe un cliente con sus valores
     * @throws Exception 
     */
    private void validarCliente(ClienteDTO dto) throws Exception {
        if(dto==null) {
            throw new IllegalArgumentException("Los datos del cliente no pueden ser nulos");
        }
        if(dto.nombre()==null || dto.nombre().trim().isEmpty()) {
            throw new Exception("El nombre o razon social del cliente es obligatorio");
        }
        if(dto.telefono()==null || dto.telefono().trim().isEmpty()) {
            throw new Exception("El numero de telefono es obligatorio");
        }
        if(!dto.telefono().matches("^[0-9]{10}$")) {
            throw new Exception("El numero de telefono tiene que contener 10 digitos");
        }
        if(dto.correo()==null) {
            throw new Exception("El correo electronico es obligatorio");
        }
        if(!dto.correo().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[a-zA-Z]{2,}$")) {
            throw new Exception("El formato del correo electronico es invalido.");
        }
    }

}

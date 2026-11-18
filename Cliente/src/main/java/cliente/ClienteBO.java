package cliente;

import datos.daos.ClienteDAO;
import datos.dominio.Cliente;
import datos.interfacesdaos.IClienteDAO;
import infraestructura.dtos.ClienteDTO;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ClienteBO implements IClienteBO {
    private final IClienteDAO clienteDAO;

    public ClienteBO() {
        this.clienteDAO = new ClienteDAO();
    }
    
    @Override
    public List<ClienteDTO> buscarCliente(String nombre) {
        List<Cliente> clientes = clienteDAO.buscarPorNombre(nombre.trim());
        return clientes.stream()
                .map(ClienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void registrarCliente(ClienteDTO dto)throws Exception{
        validarCliente(dto);
        Cliente entidad = ClienteMapper.toEntity(dto);
        clienteDAO.guardarCliente(entidad);
    }

    @Override
    public ClienteDTO obtenerClientePorID(Long idCliente) throws Exception {
        Cliente entidad = clienteDAO.consultarPorId(idCliente);
        if(entidad==null) {
            throw new Exception("No se encontro ningun cliente con el ID: "+idCliente);
        }
        return ClienteMapper.toDTO(entidad);
    }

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
    
    @Override
    public List<ClienteDTO> consultarTodos() {
        List<Cliente> clientes = clienteDAO.consultarTodos();
        return clientes.stream()
                .map(ClienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminarCliente(Long idCliente) throws Exception{
        Cliente entidad = clienteDAO.consultarPorId(idCliente);
        if(entidad==null) {
            throw new Exception("El cliente que desear eliminar no existe");
        }
        clienteDAO.eliminarCliente(idCliente);
    }
    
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

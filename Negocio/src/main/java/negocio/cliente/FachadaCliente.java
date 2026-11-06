package negocio.cliente;

import infraestructura.dtos.ClienteDTO;
import java.util.List;
import negocio.interfacesbos.IClienteBO;

/**
 * @author Gael Galaviz
 * @author Yulieth Mireles
 */
public class FachadaCliente {

    private final IClienteBO Clientes;

    public FachadaCliente(IClienteBO Clientes) {
        this.Clientes = Clientes;
    }

    public ClienteDTO obtenerClienteId(int id) {
        return Clientes.obtenerClientePorID(id);

    }

    public void registrarCliente(ClienteDTO dto) {
        Clientes.registrarCliente(dto);
    }

    public List<ClienteDTO> buscarCliente(String nombre) {
        return Clientes.buscarCliente(nombre);

    }

    public void actualizarCliente(ClienteDTO dto) {
        Clientes.actualizarCliente(dto);
    }

    public void eliminarCliente(int idCliente) {
        Clientes.eliminarCliente(idCliente);
    }

}

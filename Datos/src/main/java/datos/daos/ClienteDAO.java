package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.Cliente;
import datos.interfacesdaos.IClienteDAO;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ClienteDAO implements IClienteDAO {

    /**
     * Permit guardar la informacion de un cliente nuevo a registrar
     * @param cliente recibe los datos del cliente 
     */
    @Override
    public void guardarCliente(Cliente cliente) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
        }catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al guardar al cliente",e);
        } finally {
            em.close();
        }
    }

    /**
     * Pemite consultar un cliente en base a el id con el que esta registrado
     * @param id recibe el id del cliente 
     * @return el cliente si es que se encontro
     */
    @Override
    public Cliente consultarPorId(Long id) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Cliente cliente = em.find(Cliente.class, id);
            if(cliente==null) {
                throw new IllegalArgumentException("No existe ningun cliente con ese id");
            }
            em.getTransaction().commit();
            return cliente;
        }catch(RuntimeException ex) {
            throw new RuntimeException("Error al consultar al cliente");
        }
    }

    /**
     * Permite buscar los clientes registrados con algun nombre
     * @param nombre recibe el nombre a buscar
     * @return una lista de clientes asociados a ese nombre
     */
    @Override
    public List<Cliente> buscarPorNombre(String nombre) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String consultaJPQL = "SELECT c FROM Cliente c WHERE LOWER(c.nombre) LIKE LOWER(:nombre)";
            TypedQuery<Cliente> query = em.createQuery(consultaJPQL, Cliente.class);
            query.setParameter("nombre","%"+nombre.trim()+"%");
            em.getTransaction().commit();
            return query.getResultList();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar el cliente por nombre", e);
        }  finally {
            em.close();
        }
    }
    
    /**
     * Permite consultar todos los clientes
     * @return una lista con todos los clientes
     */
    @Override
    public List<Cliente> consultarTodos() {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String jpql =  "SELECT DISTINCT c FROM Cliente c ";
            List<Cliente> entidades = em.createQuery(jpql, Cliente.class).getResultList();
            return entidades;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar los clientes", e);
        }  finally {
            em.close();
        }
    }

    /**
     * Permite actualizar los datos de informacion de un cliente 
     * @param cliente recibe el cliente con los datos nuevos editados 
     */
    @Override
    public void actualizarCliente(Cliente cliente) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Cliente c = em.find(Cliente.class, cliente.getId());
            if(c==null) {
                throw new IllegalArgumentException("No existe el cliente " + cliente.getId());
            }
            c.setNombre(cliente.getNombre());
            c.setTelefono(cliente.getTelefono());
            c.setCorreo(cliente.getCorreo());
            c.setDireccion(cliente.getDireccion());
            em.merge(c);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al actualizar al cliente");
        }  finally {
            em.close();
        }
    }

    /**
     * Permite eliminar un cliente en base al id con el que esta registrado
     * @param idCliente recibe el id del cliente con el que esta registrado
     */
    @Override
    public void eliminarCliente(Long idCliente) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Cliente cliente = em.find(Cliente.class, idCliente);
            if(cliente==null) {
                throw new IllegalArgumentException("No existe el cliente: "+cliente.getNombre());
            }
            em.remove(cliente);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al eliminar el cliente", e);
        } finally {
            em.close();
        }
    }

}

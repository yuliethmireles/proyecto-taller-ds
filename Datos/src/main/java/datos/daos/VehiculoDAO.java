package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.Cliente;
import datos.dominio.Vehiculo;
import datos.interfacesdaos.IVehiculoDAO;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class VehiculoDAO implements IVehiculoDAO {

    /**
     * Permite registrar un nuevo vehiculo
     * @param vehiculo recibe el vehiculo con sus valores a guardar
     */
    @Override
    public void guardarVehiculo(Vehiculo vehiculo) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            if(vehiculo.getCliente()!=null&& vehiculo.getCliente().getId()!=null) {
                Cliente cliente = em.find(Cliente.class, vehiculo.getCliente().getId());
                if (cliente == null) {
                    throw new IllegalArgumentException("No existe el Vehiculo " + vehiculo.getCliente().getId());
                }
                vehiculo.setCliente(cliente);
            }
            em.persist(vehiculo);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al guardar el vehiculo",e);
        } finally {
            em.close();
        }
    }

    /**
     * Permite obtener un vehicuo en base a su placa
     * @param placa recibe la placa del vehiculo
     * @return el vehiculo si es que se encontro
     */
    @Override
    public Vehiculo obtenerVehiculoPlaca(String placa) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            List<Vehiculo> resultado = em.createQuery(
                    "SELECT v FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class)
                    .setParameter("placa", placa)
                    .setMaxResults(1)
                    .getResultList();
            return resultado.isEmpty() ? null : resultado.get(0);
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar el vehículo por placa", e);
        }  finally {
            em.close();
        }
    }

    /**
     * Permite actualizar los datos de un vehiculo
     * @param vehiculo recibe el vehiculo con los nuevos valores 
     */
    @Override
    public void actualizarVehiculo(Vehiculo vehiculo) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Vehiculo v = em.find(Vehiculo.class, vehiculo.getIdVehiculo());
            if (v == null) {
                throw new IllegalArgumentException("No existe el vehículo " + vehiculo.getIdVehiculo());
            }
            v.setMarca(vehiculo.getMarca());
            v.setModelo(vehiculo.getModelo());
            v.setAnio(vehiculo.getAnio());
            v.setPlaca(vehiculo.getPlaca());
            v.setCondicionVehiculo(vehiculo.getCondicionVehiculo());
            if (vehiculo.getCliente()!=null && vehiculo.getCliente().getId()!=null) {
                Cliente c = em.find(Cliente.class, vehiculo.getCliente().getId());
                v.setCliente(c);
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al actualizar el vehículo", e);
        }finally {
            em.close();
        }
    }

    /**
     * Permite eliminar un vehiculo en base a la placa
     * @param placa recibe la placa del vehiculo
     */
    @Override
    public void eliminarVehiculo(String placa) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            TypedQuery<Vehiculo> query = em.createQuery(
                "SELECT v FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class);
            query.setParameter("placa", placa);
            List<Vehiculo> resultados = query.getResultList();
            if (resultados == null) {
                throw new IllegalArgumentException("No existe el vehículo con placa" + placa);
            }
            em.remove(resultados.get(0));
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al eliminar el vehículo", e);
        } finally {
            em.close();
        }
    }

    /**
     * Permite obtener una lista de vehiculos en base al cliente con el que estan registrados
     * @param idCliente recibe el id del cliente 
     * @return una lista de vehiculo
     */
    @Override
    public List<Vehiculo> obtenerVehiculoCliente(Long idCliente) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            List<Vehiculo> resultado = em.createQuery(
                    "SELECT v FROM Vehiculo v WHERE v.cliente.id = :idCliente", Vehiculo.class)
                    .setParameter("idCliente", idCliente)
                    .getResultList();
            return resultado;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar el vehículo por placa", e);
        }  finally {
            em.close();
        }
    }

    /**
     * Permite consultar un vehiculo en base el id con el que fue registrado
     * @param id recibe el id del vehiculo
     * @return el vehiculo si es que lo encontro
     */
    @Override
    public Vehiculo consultarPorId(Long id) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Vehiculo vehiculo = em.find(Vehiculo.class, id);
            if(vehiculo==null) {
                throw new IllegalArgumentException("No existe ningun vehiculo con ese id");
            }
            em.getTransaction().commit();
            return vehiculo;
        }catch(RuntimeException ex) {
            throw new RuntimeException("Error al consultar el vehiculo");
        }
    }

    /**
     * Permite consultar todos los vehiculos
     * @return una lista de vehiculos
     */
    @Override
    public List<Vehiculo> consultarTodos() {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String jpql =  "SELECT DISTINCT v FROM Vehiculo v ";
            List<Vehiculo> entidades = em.createQuery(jpql, Vehiculo.class).getResultList();
            return entidades;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar los clientes", e);
        }  finally {
            em.close();
        }
    }

}

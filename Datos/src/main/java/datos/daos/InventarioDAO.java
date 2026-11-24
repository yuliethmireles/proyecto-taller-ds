package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.Inventario;
import datos.dominio.Producto;
import datos.interfacesdaos.IInventarioDAO;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class InventarioDAO implements IInventarioDAO {

    @Override
    public void guardarInventario(Inventario inventario) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            if (inventario.getProducto() != null && inventario.getProducto().getId() != null) {
                Producto productoExistente = em.getReference(Producto.class, inventario.getProducto().getId());
                inventario.setProducto(productoExistente);
            }
            em.persist(inventario);
            em.getTransaction().commit();
        }catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al guardar el vehiculo",e);
        } finally {
            em.close();
        }
    }

    @Override
    public Inventario consultarPorCodigo(Long codigoInventario) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Inventario inventario = em.find(Inventario.class, codigoInventario);
            if(inventario==null) {
                throw new IllegalArgumentException("No existe ningun invenatrio con ese codigo");
            }
            em.getTransaction().commit();
            return inventario;
        }catch(RuntimeException ex) {
            if(em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al consultar el inventario");
        }finally {
            em.close();
        }
    }

    @Override
    public Inventario consultarPorCodigoProducto(Long codigoProducto) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String consultaJPQL = "SELECT i FROM Inventario i JOIN FETCH i.producto p WHERE p.id = :codigo";
            TypedQuery<Inventario> query = em.createQuery(consultaJPQL, Inventario.class);
            query.setParameter("codigo", codigoProducto);
            em.getTransaction().commit();
            return query.getSingleResult();
        } catch(NoResultException ex) {
            return null;
        }finally {
            em.close();
        }
    }

    @Override
    public void actualizarInventario(Inventario inventario) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            em.merge(inventario);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al actualizar el inventario");
        }  finally {
            em.close();
        }
    }
    
    @Override
    public List<Inventario> consultarTodos() {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String consultaJPQL = "SELECT i FROM Inventario i JOIN FETCH i.producto";
            TypedQuery<Inventario> query = em.createQuery(consultaJPQL, Inventario.class);
            em.getTransaction().commit();
            return query.getResultList();
        }catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al consultar el inventario", e);
        }finally {
            em.close();
        }
    }

}

package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.Inventario;
import datos.interfacesdaos.IInventarioDAO;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;

/**
 * @author Yulieth Mireles
 * @author Pirown
 */
public class InventarioDAO implements IInventarioDAO {

    @Override
    public void guardarInventario(Inventario inventario) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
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
    public Inventario consultarPorCodigo(int codigoInventario) {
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
    public Inventario consultarPorCodigoProducto(int codigoProducto) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String consultaJPQL = "SELECT i FROM Inventario i JOIN FETCH i.producto p WHERE p.codigoProducto = :codigo";
            TypedQuery<Inventario> query = em.createQuery(consultaJPQL, Inventario.class);
            query.setParameter("codigo", codigoProducto);
            em.getTransaction().commit();
            return query.getSingleResult();
        } catch(NoResultException ex) {
            if(em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new IllegalArgumentException("No existe ningun producto en el inventario con ese codigo");
        }finally {
            em.close();
        }
    }

    @Override
    public void actualizarInventario(Inventario inventario) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Inventario i = em.find(Inventario.class, inventario.getCodigoInventario());
            if(i==null) {
                throw new IllegalArgumentException("No existe el inventario " + inventario.getCodigoInventario());
            }
            i.setCodigoInventario(inventario.getCodigoInventario());
            i.setProducto(inventario.getProducto());
            i.setCantidadProducto(inventario.getCantidadProducto());
            i.setNoFactura(inventario.getNoFactura());
            i.setProveedor(inventario.getProveedor());
            i.setTotal(inventario.getTotal());
            em.merge(i);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al actualizar el inventario");
        }  finally {
            em.close();
        }
    }

}

package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.Producto;
import datos.interfacesdaos.IProductoDAO;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class ProductoDAO implements IProductoDAO{

    @Override
    public void guardarProducto(Producto producto)throws Exception {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            em.persist(producto);
            em.getTransaction().commit();
        }catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al guardar el producto",e);
        } finally {
            em.close();
        }
    }

    @Override
    
    public Producto consultarPorCodigo(Long codigo)throws Exception {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Producto producto = em.find(Producto.class, codigo);
            if(producto==null) {
                throw new IllegalArgumentException("No existe ningun producto con ese codigo");
            }
            em.getTransaction().commit();
            return producto;
        }catch(RuntimeException ex) {
            if(em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al consultar el producto");
        }finally {
            em.close();
        }
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) throws Exception{
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String consultaJPQL = "SELECT p FROM Producto p WHERE p.nombre = :nombre";
            TypedQuery<Producto> query = em.createQuery(consultaJPQL, Producto.class);
            query.setParameter("nombre", nombre);
            em.getTransaction().commit();
            return query.getResultList();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar el producto por nombre", e);
        }  finally {
            em.close();
        }
    }

    @Override
    public void actualizarProducto(Producto producto)throws Exception{
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Producto prod = em.find(Producto.class, producto.getCodigoProducto());
            if (prod == null) {
                throw new IllegalArgumentException("No existe ningun producto de codigo: " + producto.getCodigoProducto());
            }
            prod.setCodigoProducto(producto.getCodigoProducto());
            prod.setNombre(producto.getNombre());
            prod.setPrecio(producto.getPrecio());
            em.merge(prod);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al actualizar al cliente");
        }  finally {
            em.close();
        }
    }

    @Override
    public void eliminarProducto(Long id) throws Exception {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Producto producto = em.find(Producto.class, id);
            if(producto==null) {
                throw new IllegalArgumentException("No existe el producto: "+producto.getNombre());
            }
            em.remove(producto);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al eliminar el producto", e);
        } finally {
            em.close();
        }
        
    }
    
}

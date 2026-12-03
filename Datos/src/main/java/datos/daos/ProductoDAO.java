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

    /***
     * Permit guardar la informacion de un producto nuevo a registrar
     * @param producto recibe los datos del producto
     * @throws Exception 
     */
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
            e.printStackTrace();
            throw new RuntimeException("Error al guardar el producto",e);
        } finally {
            em.close();
        }
    }
    
    /**
     * Pemite consultar un Producto en base a el codigo con el que esta registrado
     * @param codigo recibe el codigo del Producto 
     * @return el producto si es que se encontro
     * @throws Exception 
     */
    @Override
    public Producto consultarPorCodigo(String codigo)throws Exception {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            List<Producto> resultado = em.createQuery(
                "SELECT p FROM Producto p WHERE p.codigoProducto = :codigo", Producto.class)
                .setParameter("codigo", codigo)
                .setMaxResults(1)
                .getResultList();
            em.getTransaction().commit();
            return resultado.isEmpty() ? null : resultado.get(0);
        }catch(RuntimeException ex) {
            if(em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al consultar el producto: "+ex.getMessage(), ex);
        }finally {
            em.close();
        }
    }

    /**
     * Permite buscar un producto en base al nombre con el que esta registrado
     * @param nombre recibe el nombre del producto
     * @return una lista de productos con dicho nombre
     * @throws Exception 
     */
    @Override
    public List<Producto> buscarPorNombre(String nombre) throws Exception{
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String consultaJPQL = "SELECT p FROM Producto p WHERE LOWER(p.nombre) LIKE LOWER(:nombre)";
            TypedQuery<Producto> query = em.createQuery(consultaJPQL, Producto.class);
            query.setParameter("nombre", "%"+nombre.trim()+"%");
            em.getTransaction().commit();
            return query.getResultList();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar el producto por nombre", e);
        }  finally {
            em.close();
        }
    }

    /**
     * Permite actualizar un producto 
     * @param producto recibe el producto con los valores nuevos
     * @throws Exception 
     */
    @Override
    public void actualizarProducto(Producto producto)throws Exception{
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Producto prod = em.find(Producto.class, producto.getId());
            if (prod == null) {
                throw new IllegalArgumentException("No existe ningun producto de codigo: " + producto.getCodigoProducto());
            }
            prod.setCodigoProducto(producto.getCodigoProducto());
            prod.setNombre(producto.getNombre());
            prod.setPrecio(producto.getPrecio());
            prod.setTipoProducto(producto.getTipoProducto());
            em.merge(prod);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al actualizar el producto");
        }  finally {
            em.close();
        }
    }

    /**
     * Permite eliminar un producto en base a su codigo
     * @param codigo recibe el codigo del producto
     * @throws Exception 
     */
    @Override
    public void eliminarProducto(String codigo) throws Exception {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            List<Producto> resultado = em.createQuery(
                "SELECT p FROM Producto p WHERE p.codigoProducto = :codigo", Producto.class)
                .setParameter("codigo", codigo)
                .setMaxResults(1)
                .getResultList();
            for (Producto p : resultado) {
                if(p!=null) {
                    em.remove(p);
                }else {
                    throw new IllegalArgumentException("No existe el producto: "+p.getNombre());
                }
            }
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
    
    /**
     * Permite consultar todos los productos
     * @return una lista de productos
     */
    @Override
    public List<Producto> consultarTodos() {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String jpql =  "SELECT DISTINCT p FROM Producto p ";
            List<Producto> entidades = em.createQuery(jpql, Producto.class).getResultList();
            return entidades;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar los productos", e);
        }  finally {
            em.close();
        }
    }
    
}

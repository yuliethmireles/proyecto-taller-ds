package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.Venta;
import datos.interfacesdaos.IVentaDAO;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class VentaDAO implements IVentaDAO {

    /**
     * Permite guardar una nueva venta
     * @param venta recibe una venta con sus valores
     */
    @Override
    public void guardarVenta(Venta venta) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            em.persist(venta);
            em.getTransaction().commit();
        }catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al guardar la venta",e);
        } finally {
            em.close();
        } 
    }

    /**
     * Permite consultr una venta en base al id con el que se registro
     * @param idVenta recibe el id de la venta
     * @return la venta si es que se encontro
     */
    @Override
    public Venta consultarPorId(int idVenta) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Venta venta = em.find(Venta.class, idVenta);
            if(venta==null) {
                throw new IllegalArgumentException("No existe ningun venta con ese id");
            }
            em.getTransaction().commit();
            return venta;
        }catch(RuntimeException ex) {
            throw new RuntimeException("Error al consultar la venta");
        }
    }

    /**
     * Permite consultar todas las ventas
     * @return una lista de todas las ventas 
     */
    @Override
    public List<Venta> listarVentas() {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String consultaJPQL = "SELECT v FROM Venta v";
            TypedQuery<Venta> query = em.createQuery(consultaJPQL, Venta.class);
            em.getTransaction().commit();
            return query.getResultList();
        }catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al consultar las ventas", e);
        }finally {
            em.close();
        }
    }
}

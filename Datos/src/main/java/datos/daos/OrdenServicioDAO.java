package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.DetalleOrden;
import datos.dominio.Inventario;
import datos.dominio.OrdenServicio;
import datos.interfacesdaos.IOrdenServicioDAO;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class OrdenServicioDAO implements IOrdenServicioDAO {
    private InventarioDAO inventarioDAO;
    
    /**
     * Permite registrar una nueva orden de servicio 
     * @param ordenServicio recibe una orden servicio con sus valores a guardar
     * @throws Exception 
     */
    @Override
    public void guardarOrden(OrdenServicio ordenServicio) throws Exception{
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            List<DetalleOrden> listaDetalles = ordenServicio.getDetalles();
            if (listaDetalles != null) {
                for (DetalleOrden detalle : listaDetalles) {
                    Long codigo = detalle.getProducto().getId();
                    TypedQuery<Inventario> query = em.createQuery(
                        "SELECT i FROM Inventario i JOIN FETCH i.producto p WHERE p.id = :codigo",
                        Inventario.class
                    );
                    query.setParameter("codigo", codigo);
                    Inventario inv;
                    try {
                        inv = query.getSingleResult();
                    } catch (NoResultException ex) {
                        throw new Exception("No hay existencia registrada en inventario" + detalle.getProducto().getNombre());
                    }
                    if (inv.getCantidadProducto() < detalle.getCantidad()) {
                        throw new Exception(
                            "No hay inventario suficiente para '" + detalle.getProducto().getNombre() +
                            "'. Disponible: " + inv.getCantidadProducto() + ", Solicitado: " + detalle.getCantidad()
                        );
                    }

                    int nuevaCantidad = inv.getCantidadProducto() - detalle.getCantidad();
                    if (nuevaCantidad < 0) {
                        throw new Exception("El inventario no puede quedar en negativo.");
                    }
                    inv.setCantidadProducto(nuevaCantidad);
                    em.merge(inv);
                }
            }
            em.persist(ordenServicio);
            em.getTransaction().commit();
        }catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al guardar la Orden",e);
        } finally {
            em.close();
        }
    }

    /**
     * Permite consultar una orden de servicio en base al codigo con el que fue registrada
     * @param codigo recibe el codigo de la orden servicio como parametro
     * @return la orden asociada a ese codigo
     */
    @Override
    public OrdenServicio consultarPorCodigo(Long codigo) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            OrdenServicio inventario = em.find(OrdenServicio.class, codigo);
            if(inventario==null) {
                throw new IllegalArgumentException("No existe ninguna orden de servicio con ese codigo");
            }
            em.getTransaction().commit();
            return inventario;
        }catch(RuntimeException ex) {
            if(em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al consultar el diagnostico");
        }finally {
            em.close();
        }
    }

    /**
     * Permite actualizar los datos de una orden de servicio 
     * @param ordenServicio recibe una orden de servicio con los nuevos valores a actulizar
     */
    @Override
    public void actualizarOrden(OrdenServicio ordenServicio) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            OrdenServicio os = em.find(OrdenServicio.class, ordenServicio.getIdOrden());
            if (os == null) {
                throw new IllegalArgumentException("No existe ningun servicio " + ordenServicio.getIdOrden());
            }
            os.setFechaHora(ordenServicio.getFechaHora());
            os.setTipoOrden(ordenServicio.getTipoOrden());
            os.setUsuario(ordenServicio.getUsuario());
            os.setTelefono(ordenServicio.getTelefono());
            os.setVehiculo(ordenServicio.getVehiculo());
            os.setCliente(ordenServicio.getCliente());
            os.setEstado(ordenServicio.getEstado());
            os.setDetalles(ordenServicio.getDetalles());
            em.merge(os);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al actualizar la orden del servicio", e);
        }finally {
            em.close();
        }
    }

    /**
     * Permite eliminar una orden de servicio en base a el id con el que esta registrada
     * @param idOrdenServicio recibe el id de la orden 
     */
    @Override
    public void eliminarOrden(Long idOrdenServicio) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            OrdenServicio ordenServicio = em.find(OrdenServicio.class, idOrdenServicio);
            if(ordenServicio==null) {
                throw new IllegalArgumentException("No existe ninguna orden: "+ordenServicio.getIdOrden());
            }
            em.remove(ordenServicio);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al eliminar la orden", e);
        } finally {
            em.close();
        }
    }

    /**
     * Permite consultar las ordenes de servicio en base al id del vehiculo registrado
     * @param idVehiculo recibe el id del vehiculo
     * @return una lista de vehiculos
     */
    @Override
    public List<OrdenServicio> consultarPorVehiculo(Long idVehiculo) {
        EntityManager em = Conexion.crearConexion();
        try {
            List<OrdenServicio> entidad = em.createQuery(
                    "SELECT o FROM OrdenServicio o WHERE o.vehiculo.idVehiculo = :idVehiculo ORDER BY o.fechaHora DESC",
                    OrdenServicio.class)
                    .setParameter("idVehiculo", idVehiculo)
                    .getResultList();
            return entidad;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar el historial de órdenes del vehículo", e);
        } finally {
            em.close();
        }
    }
    
    /**
     * Permite consultar todas las Ordenes de Servicio que hay 
     * @return una lista de Ordenes 
     */
    @Override
    public List<OrdenServicio> consultarTodos() {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String jpql =  "SELECT DISTINCT os FROM OrdenServicio os ";
            List<OrdenServicio> entidades = em.createQuery(jpql, OrdenServicio.class).getResultList();
            return entidades;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar las ordenes", e);
        }  finally {
            em.close();
        }
    }

}

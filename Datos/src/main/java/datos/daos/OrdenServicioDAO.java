package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.DetalleOrden;
import datos.dominio.Inventario;
import datos.dominio.OrdenServicio;
import datos.interfacesdaos.IOrdenServicioDAO;
import infraestructura.dtos.DetalleOrdenDTO;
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
            os.setDiagnostico(ordenServicio.getDiagnostico());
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

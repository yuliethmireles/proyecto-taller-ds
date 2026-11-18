package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.OrdenDiagnostico;
import datos.interfacesdaos.IOrdenDiagnosticoDAO;
import javax.persistence.EntityManager;


/**
 * @author Yulieth Mireles
 * @author Pirown
 */
public class OrdenDiagnosticoDAO implements IOrdenDiagnosticoDAO {

    @Override
    public void guardarDiagnostico(OrdenDiagnostico diagnostico) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            em.persist(diagnostico);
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
    public OrdenDiagnostico consultarPorId(int idDiagnostico) {
        EntityManager em = Conexion.crearConexion();
        try {
            OrdenDiagnostico inventario = em.find(OrdenDiagnostico.class, idDiagnostico);
            if(inventario==null) {
                throw new IllegalArgumentException("No existe ningun diagnostico con ese codigo");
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
    public void actualizarDiagnostico(OrdenDiagnostico diagnostico) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            OrdenDiagnostico od = em.find(OrdenDiagnostico.class, diagnostico.getIdDiagnostico());
            if (od == null) {
                throw new IllegalArgumentException("No existe algun diagnostico " + diagnostico.getIdDiagnostico());
            }
            od.setEstadoFrenos(diagnostico.getEstadoFrenos());
            od.setFecha(diagnostico.getFecha());
            od.setEstadoElectrico(diagnostico.getEstadoElectrico());
            od.setEstadoMotor(diagnostico.getEstadoMotor());
            od.setEstadoSuspension(diagnostico.getEstadoSuspension());
            em.merge(od);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al actualizar el diagnostico del vehiculo", e);
        }finally {
            em.close();
        }
    }

 

}
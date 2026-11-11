package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.Usuario;
import datos.interfacesdaos.IUsuarioDAO;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

/**
 *
 * @author Yulieth Mireles
 */
public class UsuarioDAO implements IUsuarioDAO {

    @Override
    public void guardarUsuario(Usuario usuario) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            em.persist(usuario);
            em.getTransaction().commit();
        }catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al guardar el usuario",e);
        } finally {
            em.close();
        } 
    }

    @Override
    public Usuario consultarPorId(int idUsuario) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Usuario usuario = em.find(Usuario.class, idUsuario);
            if(usuario==null) {
                throw new IllegalArgumentException("No existe ningun usuario con ese id");
            }
            em.getTransaction().commit();
            return usuario;
        }catch(RuntimeException ex) {
            throw new RuntimeException("Error al consultar al usuario");
        }
    }

    @Override
    public Usuario consultarPorCorreo(String correo) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Usuario usuario = em.find(Usuario.class, correo);
            if(usuario==null) {
                throw new IllegalArgumentException("No existe ningun usuario con ese correo");
            }
            em.getTransaction().commit();
            return usuario;
        }catch(RuntimeException ex) {
            throw new RuntimeException("Error al consultar al usuario");
        }
    }

    @Override
    public List<Usuario> consultarPorNombre(String nombre) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            String consultaJPQL = "SELECT u FROM Usuario c WHERE u.nombre = :nombre";
            TypedQuery<Usuario> query = em.createQuery(consultaJPQL, Usuario.class);
            query.setParameter("nombre", nombre);
            em.getTransaction().commit();
            return query.getResultList();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar al usuario por nombre", e);
        }  finally {
            em.close();
        }
    }

    @Override
    public void actualizarUsuario(Usuario usuario) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Usuario u = em.find(Usuario.class, usuario.getIdUsuario());
            if(u==null) {
                throw new IllegalArgumentException("No existe el usuario " + usuario.getIdUsuario());
            }
            u.setIdUsuario(usuario.getIdUsuario());
            u.setNombre(usuario.getNombre());
            u.setContrasenia(usuario.getContrasenia());
            u.setRol(usuario.getRol());
            em.merge(u);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al actualizar al usuario");
        }  finally {
            em.close();
        }
    }

    @Override
    public void eliminarUsuario(int idUsuario) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Usuario usuario = em.find(Usuario.class, idUsuario);
            if(usuario==null) {
                throw new IllegalArgumentException("No existe el usuario: "+usuario.getNombre());
            }
            em.remove(usuario);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al eliminar al usuario", e);
        } finally {
            em.close();
        }
    }

}

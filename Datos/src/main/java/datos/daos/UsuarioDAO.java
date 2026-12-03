package datos.daos;

import datos.conexion.Conexion;
import datos.dominio.Usuario;
import datos.interfacesdaos.IUsuarioDAO;
import java.util.List;
import javax.persistence.EntityManager;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class UsuarioDAO implements IUsuarioDAO {

    /**
     * Permite guardar un nuevo usuario del sistema
     * @param usuario recibe el usuario con sus valores
     */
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

    /**
     * Permite consultar un usuario en base al id del usuario 
     * @param idUsuario recibe el id del usuario 
     * @return el usuario si es que se encontro
     */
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

    /**
     * Permite consultar un usuario en base a su nombre 
     * @param nombre recibe el nombre del usuario
     * @return el usuario si es que se encontro
     */
    @Override
    public Usuario consultarPorNombre(String nombre) {
        EntityManager em = Conexion.crearConexion();
        try {
            List<Usuario> resultado = em.createQuery(
                "SELECT u FROM Usuario u WHERE u.nombre = :nombre", Usuario.class)
                .setParameter("nombre", nombre)
                .setMaxResults(1)
                .getResultList();
            return resultado.isEmpty() ? null : resultado.get(0);
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al consultar al usuario por nombre", e);
        }  finally {
            em.close();
        }
    }

    /**
     * Permite actualizar al usuario 
     * @param usuario recibe el usuario con nuevos datos 
     */
    @Override
    public void actualizarUsuario(Usuario usuario) {
        EntityManager em = Conexion.crearConexion();
        try {
            em.getTransaction().begin();
            Usuario u = em.find(Usuario.class, usuario.getIdUsuario());
            if(u==null) {
                throw new IllegalArgumentException("No existe el usuario " + usuario.getIdUsuario());
            }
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

    /**
     * Permite eliminar al usuario en base al id con el que fue registrado
     * @param idUsuario recibe el id del usuario 
     */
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

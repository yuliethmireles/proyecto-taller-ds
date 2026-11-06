package datos.conexion;


import java.sql.SQLException;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 *
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class Conexion {
    private static EntityManager em;
    public static EntityManager crearConexion() throws SQLException {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("TallerMecanico");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        if (em == null) {
            em =Persistence.createEntityManagerFactory("TallerMecanico").createEntityManager();
        }
        return em;
    }

}

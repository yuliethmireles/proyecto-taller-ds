package datos.conexion;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 *
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class Conexion {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("TallerMecanico");

    private Conexion() {
        
    }
    
    public static EntityManager crearConexion(){
        return emf.createEntityManager();
    }
    
    public static void cerrar() {
        if(emf!=null && emf.isOpen()) {
            emf.close();
        }
    }
}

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
    /**
     * Permite crear la conexion con la base de datos
     * @return la conexion a la base de datos
     */
    public static EntityManager crearConexion(){
        return emf.createEntityManager();
    }
    
    /**
     * Cierra la conexion con la base de datos
     */
    public static void cerrar() {
        if(emf!=null && emf.isOpen()) {
            emf.close();
        }
    }
}

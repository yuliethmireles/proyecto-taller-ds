package presentacion;

import datos.conexion.Conexion;
import javax.swing.SwingUtilities;
import presentacion.vistas.FrmLogin;

/**
 *
 * @author Gael Galaviz
 */
public class Presentacion {

    public static void main(String[] args) {
        try {
            Conexion.crearConexion().close();
        }catch(Exception e) {
            System.out.println("No se pudo inicilizar la BD: "+e.getMessage());
        }
         SwingUtilities.invokeLater(() -> new FrmLogin().setVisible(true));
    }
}

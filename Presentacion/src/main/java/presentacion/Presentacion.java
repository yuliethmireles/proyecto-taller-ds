package presentacion;

import javax.swing.SwingUtilities;
import presentacion.vistas.FrmLogin;

/**
 *
 * @author Gael Galaviz
 */
public class Presentacion {

    public static void main(String[] args) {
         SwingUtilities.invokeLater(() -> new FrmLogin().setVisible(true));
    }
}

package datos.interfacesdaos;

import datos.dominio.Venta;
import java.util.List;

/**
 *
 * @author Pirown
 */
public interface IVentaDAO {

    public void guardarVenta(Venta venta);

    public Venta consultarPorId(int idVenta);

    public List<Venta> listarVentas();
}
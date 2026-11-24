package datos.interfacesdaos;

import datos.dominio.Venta;
import java.util.List;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IVentaDAO {

    public void guardarVenta(Venta venta);

    public Venta consultarPorId(int idVenta);

    public List<Venta> listarVentas();
}
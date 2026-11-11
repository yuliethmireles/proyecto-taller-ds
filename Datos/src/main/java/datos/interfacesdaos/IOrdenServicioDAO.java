package datos.interfacesdaos;

import datos.dominio.OrdenServicio;



/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IOrdenServicioDAO {

    public void guardarOrden(OrdenServicio ordenServicio);

    public OrdenServicio consultarPorCodigo(int codigo);

    public void actualizarOrden(OrdenServicio ordenServicio);

    public void eliminarOrden(int idOrdenServicio);
}

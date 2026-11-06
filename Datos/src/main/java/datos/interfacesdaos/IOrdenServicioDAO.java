package datos.interfacesdaos;

import infraestructura.dtos.OrdenServicioDTO;


/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public interface IOrdenServicioDAO {

    public void guardarOrden(OrdenServicioDTO ordenServicio);

    public OrdenServicioDTO consultarPorCodigo(int codigo);

    public void actualizarOrden(OrdenServicioDTO ordenServicio);

    public void eliminarOrden(int idOrdenServicio);
}

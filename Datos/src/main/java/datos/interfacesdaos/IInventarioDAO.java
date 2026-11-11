package datos.interfacesdaos;

import datos.dominio.Inventario;

/**
 * @author Yulieth Mireles
 * @author Pirown
 */
public interface IInventarioDAO {

    public void guardarInventario(Inventario inventario);

    public Inventario consultarPorCodigo(int codigoInventario);

    public Inventario consultarPorCodigoProducto(int codigoProducto);

    public void actualizarInventario(Inventario inventario);
}

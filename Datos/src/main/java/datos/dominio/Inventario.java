package datos.dominio;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
@Entity
@Table(name = "inventario")
public class Inventario implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_inventario")
    private Long codigoInventario;

    @OneToOne()
    @JoinColumn(name = "codigo_producto", nullable = false, unique = true)
    private Producto producto;
    
    @Column(name="numeroFactura")
    private String noFactura;
    
    @Column(name="proveedor")
    private String proveedor;
    
    @Column(name = "cantidad_producto", nullable = false)
    private Integer cantidadProducto;

    @Column(name="total")
    private float total;
    
    public Inventario() {
    }

    public Inventario(Long codigoInventario, Producto producto, String noFactura, String proveedor, Integer cantidadProducto, float total) {
        this.codigoInventario = codigoInventario;
        this.producto = producto;
        this.noFactura = noFactura;
        this.proveedor = proveedor;
        this.cantidadProducto = cantidadProducto;
        this.total = total;
    }

    public Long getCodigoInventario() {
        return codigoInventario;
    }

    public void setCodigoInventario(Long codigoInventario) {
        this.codigoInventario = codigoInventario;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidadProducto() {
        return cantidadProducto;
    }

    public void setCantidadProducto(Integer cantidadProducto) {
        this.cantidadProducto = cantidadProducto;
    }

    public String getNoFactura() {
        return noFactura;
    }

    public void setNoFactura(String noFactura) {
        this.noFactura = noFactura;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }
    
}

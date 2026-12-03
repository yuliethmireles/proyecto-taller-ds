package datos.dominio;

import java.io.Serializable;
import javax.persistence.*;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
@Entity
@Table(name = "detalle_orden")
public class DetalleOrden implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDetalle;
    
    @ManyToOne
    @JoinColumn(name = "id_orden", nullable = false)
    private OrdenServicio orden;
    
    @ManyToOne
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;
    
    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    public DetalleOrden() {
    }
    
    

    public DetalleOrden(OrdenServicio orden, Producto producto, Integer cantidad) {
        this.orden = orden;
        this.producto = producto;
        this.cantidad = cantidad;
    }
    

    public Long getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(Long idDetalle) {
        this.idDetalle = idDetalle;
    }

    public OrdenServicio getOrden() {
        return orden;
    }

    public void setOrden(OrdenServicio orden) {
        this.orden = orden;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
    
    

   

   

    
}

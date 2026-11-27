package cl.duoc.automotora.entity;
import jakarta.persistence.*;
@Entity @Table(name = "detalle_boleta")
public class DetalleBoleta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "boleta_id", nullable = false) private Boleta boleta;
    @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "producto_id", nullable = false) private Producto producto;
    @Column(nullable = false) private Integer cantidad;
    @Column(name = "precio_unitario", nullable = false) private Long precioUnitario;
    @Column(nullable = false) private Long subtotal;
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Boleta getBoleta() { return boleta; } public void setBoleta(Boleta b) { this.boleta = b; }
    public Producto getProducto() { return producto; } public void setProducto(Producto p) { this.producto = p; }
    public Integer getCantidad() { return cantidad; } public void setCantidad(Integer c) { this.cantidad = c; }
    public Long getPrecioUnitario() { return precioUnitario; } public void setPrecioUnitario(Long p) { this.precioUnitario = p; }
    public Long getSubtotal() { return subtotal; } public void setSubtotal(Long s) { this.subtotal = s; }
}
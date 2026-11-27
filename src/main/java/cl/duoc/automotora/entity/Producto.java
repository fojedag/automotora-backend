package cl.duoc.automotora.entity;
import jakarta.persistence.*;
@Entity @Table(name = "producto")
public class Producto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 150) private String titulo;
    @Column(length = 500) private String descripcion;
    @Column(nullable = false) private Long precio;
    @Column(name = "precio_oferta") private Long precioOferta;
    @Column(nullable = false) private Integer stock;
    @Column(length = 255) private String imagen;
    @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "categoria_id", nullable = false) private Categoria categoria;
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; } public void setTitulo(String t) { this.titulo = t; }
    public String getDescripcion() { return descripcion; } public void setDescripcion(String d) { this.descripcion = d; }
    public Long getPrecio() { return precio; } public void setPrecio(Long p) { this.precio = p; }
    public Long getPrecioOferta() { return precioOferta; } public void setPrecioOferta(Long o) { this.precioOferta = o; }
    /** Precio que realmente se cobra: la oferta si existe, si no el precio normal. */
    public Long precioFinal() { return precioOferta != null ? precioOferta : precio; }
    public Integer getStock() { return stock; } public void setStock(Integer s) { this.stock = s; }
    public String getImagen() { return imagen; } public void setImagen(String i) { this.imagen = i; }
    public Categoria getCategoria() { return categoria; } public void setCategoria(Categoria c) { this.categoria = c; }
}
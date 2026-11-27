package cl.duoc.automotora.entity;
import jakarta.persistence.*; import java.time.LocalDateTime; import java.util.*;
@Entity @Table(name = "boleta")
public class Boleta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private LocalDateTime fecha;
    @Column(nullable = false) private Long total;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20) private EstadoBoleta estado;
    @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "usuario_id", nullable = false) private Usuario usuario;
    @OneToMany(mappedBy = "boleta", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER) private List<DetalleBoleta> detalles = new ArrayList<>();
    public void agregarDetalle(DetalleBoleta d) { detalles.add(d); d.setBoleta(this); }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public LocalDateTime getFecha() { return fecha; } public void setFecha(LocalDateTime f) { this.fecha = f; }
    public Long getTotal() { return total; } public void setTotal(Long t) { this.total = t; }
    public EstadoBoleta getEstado() { return estado; } public void setEstado(EstadoBoleta e) { this.estado = e; }
    public Usuario getUsuario() { return usuario; } public void setUsuario(Usuario u) { this.usuario = u; }
    public List<DetalleBoleta> getDetalles() { return detalles; }
}
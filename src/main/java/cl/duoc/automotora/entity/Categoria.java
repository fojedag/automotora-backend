package cl.duoc.automotora.entity;
import jakarta.persistence.*; import java.util.*;
@Entity @Table(name = "categoria")
public class Categoria {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, unique = true, length = 80) private String nombre;
    @Column(length = 255) private String descripcion;
    @OneToMany(mappedBy = "categoria") private List<Producto> productos = new ArrayList<>();
    public Categoria() {} public Categoria(String n, String d) { this.nombre = n; this.descripcion = d; }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; } public void setNombre(String n) { this.nombre = n; }
    public String getDescripcion() { return descripcion; } public void setDescripcion(String d) { this.descripcion = d; }
}
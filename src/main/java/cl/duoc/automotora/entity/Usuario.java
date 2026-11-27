package cl.duoc.automotora.entity;
import jakarta.persistence.*; import java.util.*;
@Entity @Table(name = "usuario")
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, unique = true, length = 15) private String run;
    @Column(nullable = false, length = 120) private String nombre;
    @Column(nullable = false, unique = true, length = 150) private String correo;
    @Column(nullable = false) private String password;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 25) private Rol rol;
    @Column(length = 100) private String region;
    @Column(length = 100) private String comuna;
    @OneToMany(mappedBy = "usuario") private List<Boleta> boletas = new ArrayList<>();
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getRun() { return run; } public void setRun(String run) { this.run = run; }
    public String getNombre() { return nombre; } public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCorreo() { return correo; } public void setCorreo(String correo) { this.correo = correo; }
    public String getPassword() { return password; } public void setPassword(String password) { this.password = password; }
    public Rol getRol() { return rol; } public void setRol(Rol rol) { this.rol = rol; }
    public String getRegion() { return region; } public void setRegion(String region) { this.region = region; }
    public String getComuna() { return comuna; } public void setComuna(String comuna) { this.comuna = comuna; }
}
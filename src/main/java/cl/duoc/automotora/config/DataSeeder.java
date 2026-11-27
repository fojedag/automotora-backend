package cl.duoc.automotora.config;
import cl.duoc.automotora.entity.*; import cl.duoc.automotora.repository.*;
import org.springframework.boot.CommandLineRunner; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Component;
import java.util.*; import java.util.stream.Collectors;
@Component
public class DataSeeder implements CommandLineRunner {
    private final UsuarioRepository uRepo; private final CategoriaRepository cRepo; private final ProductoRepository pRepo; private final PasswordEncoder enc;
    public DataSeeder(UsuarioRepository uRepo, CategoriaRepository cRepo, ProductoRepository pRepo, PasswordEncoder enc) { this.uRepo = uRepo; this.cRepo = cRepo; this.pRepo = pRepo; this.enc = enc; }
    @Override public void run(String... args) {
        if (uRepo.count() == 0) {
            Usuario a = new Usuario(); a.setRun("15444332-0"); a.setNombre("Sebai Administrador"); a.setCorreo("admin@duoc.cl"); a.setPassword(enc.encode("admin123")); a.setRol(Rol.ADMINISTRADOR); a.setRegion("Región Metropolitana"); a.setComuna("Puente Alto");
            Usuario v = new Usuario(); v.setRun("18222333-6"); v.setNombre("Camila Vendedora"); v.setCorreo("vendedor@duoc.cl"); v.setPassword(enc.encode("vendedor123")); v.setRol(Rol.VENDEDOR); v.setRegion("Región Metropolitana"); v.setComuna("Santiago");
            Usuario c = new Usuario(); c.setRun("19011022-2"); c.setNombre("Juan Pérez"); c.setCorreo("cliente@duoc.cl"); c.setPassword(enc.encode("cliente123")); c.setRol(Rol.CLIENTE); c.setRegion("Región Metropolitana"); c.setComuna("La Florida");
            uRepo.saveAll(List.of(a, v, c));
        }
        if (cRepo.count() == 0) {
            cRepo.saveAll(List.of(new Categoria("Deportivo", "Alto desempeño"), new Categoria("Deportivo Premium", "Lujo"), new Categoria("Sedán", "Ciudad"), new Categoria("Sedán Premium", "Ejecutivo"), new Categoria("SUV", "Familiar"), new Categoria("SUV Premium", "Gama alta"), new Categoria("Todoterreno", "4x4"), new Categoria("Camioneta", "Pick-up")));
        }
        if (pRepo.count() == 0) {
            Map<String, Categoria> m = cRepo.findAll().stream().collect(Collectors.toMap(Categoria::getNombre, x -> x));
            pRepo.saveAll(List.of(
                crear("Ford Mustang GT", "V8 5.0L Coyote", 45000000L, 4, "img/mustang.jpg", m.get("Deportivo")),
                crear("Chevrolet Camaro SS", "Motor V8 6.2L LT1", 42000000L, 3, "img/camaro.jpg", m.get("Deportivo")),
                crear("Porsche 911 Carrera", "Motor Boxer Twin-Turbo", 120000000L, 2, "img/porsche.jpg", m.get("Deportivo Premium")),
                crear("BMW Serie 3 330i", "Sedán deportivo ejecutivo", 48000000L, 5, "img/bmw3.jpg", m.get("Sedán Premium")),
                oferta(crear("Honda Civic Sport", "Sedán eficiente y ágil", 22000000L, 8, "img/civic.jpg", m.get("Sedán")), 20490000L),
                crear("Audi Q5 Sportback", "SUV premium quattro", 52000000L, 4, "img/audiq5.jpg", m.get("SUV Premium")),
                oferta(crear("Mazda CX-5 Signature", "SUV familiar Skyactiv", 26000000L, 6, "img/cx5.jpg", m.get("SUV")), 24490000L),
                crear("Jeep Wrangler Rubicon", "Todoterreno 4x4", 55000000L, 3, "img/jeep.jpg", m.get("Todoterreno")),
                crear("Ford F-150 Raptor", "Pick-up suspensión Fox Racing", 65000000L, 3, "img/raptor.jpg", m.get("Camioneta")),
                crear("Toyota RAV4 Híbrida", "SUV híbrido autorrecargable", 28500000L, 7, "img/rav4.jpg", m.get("SUV"))
            ));
        }
    }
    private Producto oferta(Producto p, Long precioOferta) { p.setPrecioOferta(precioOferta); return p; }
    private Producto crear(String t, String d, Long p, int s, String i, Categoria c) {
        Producto x = new Producto(); x.setTitulo(t); x.setDescripcion(d); x.setPrecio(p); x.setStock(s); x.setImagen(i); x.setCategoria(c); return x;
    }
}
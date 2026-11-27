package cl.duoc.automotora.repository;
import cl.duoc.automotora.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UsuarioRepository extends JpaRepository<Usuario, Long> { Optional<Usuario> findByCorreo(String c); boolean existsByCorreo(String c); boolean existsByRun(String r); boolean existsByCorreoAndIdNot(String c, Long id); boolean existsByRunAndIdNot(String r, Long id); }

package cl.duoc.automotora.repository;
import cl.duoc.automotora.entity.Boleta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BoletaRepository extends JpaRepository<Boleta, Long> { List<Boleta> findByUsuarioIdOrderByFechaDesc(Long id); List<Boleta> findAllByOrderByFechaDesc(); boolean existsByUsuarioId(Long id); }

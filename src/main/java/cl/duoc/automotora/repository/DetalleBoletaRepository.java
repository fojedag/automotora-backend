package cl.duoc.automotora.repository;
import cl.duoc.automotora.entity.DetalleBoleta;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DetalleBoletaRepository extends JpaRepository<DetalleBoleta, Long> { boolean existsByProductoId(Long id); }

package cl.duoc.automotora.repository;
import cl.duoc.automotora.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductoRepository extends JpaRepository<Producto, Long> { boolean existsByCategoriaId(Long id); }

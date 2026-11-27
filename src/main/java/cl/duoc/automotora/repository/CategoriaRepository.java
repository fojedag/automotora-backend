package cl.duoc.automotora.repository;
import cl.duoc.automotora.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CategoriaRepository extends JpaRepository<Categoria, Long> { boolean existsByNombreIgnoreCase(String n); Optional<Categoria> findByNombreIgnoreCase(String n); }

package cl.duoc.automotora.service;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.entity.Categoria; import cl.duoc.automotora.exception.*;
import cl.duoc.automotora.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class CategoriaService {
    private final CategoriaRepository cRepo; private final ProductoRepository pRepo;
    public CategoriaService(CategoriaRepository cRepo, ProductoRepository pRepo) { this.cRepo = cRepo; this.pRepo = pRepo; }
    @Transactional(readOnly = true) public List<CategoriaResponse> listarTodas() { return cRepo.findAll().stream().map(CategoriaResponse::fromEntity).toList(); }
    @Transactional(readOnly = true) public CategoriaResponse obtenerPorId(Long id) { return CategoriaResponse.fromEntity(cRepo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada."))); }
    @Transactional public CategoriaResponse crear(CategoriaRequest r) {
        if (cRepo.existsByNombreIgnoreCase(r.nombre().trim())) throw new ConflictoNegocioException("Categoría duplicada.");
        return CategoriaResponse.fromEntity(cRepo.save(new Categoria(r.nombre().trim(), r.descripcion())));
    }
    @Transactional public CategoriaResponse actualizar(Long id, CategoriaRequest r) {
        Categoria c = cRepo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada."));
        c.setNombre(r.nombre().trim()); c.setDescripcion(r.descripcion());
        return CategoriaResponse.fromEntity(cRepo.save(c));
    }
    @Transactional public void eliminar(Long id) {
        Categoria c = cRepo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada."));
        if (pRepo.existsByCategoriaId(id)) throw new ConflictoNegocioException("No se puede eliminar categoría con vehículos asociados.");
        cRepo.delete(c);
    }
}
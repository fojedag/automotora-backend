package cl.duoc.automotora.controller;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.service.CategoriaService; import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/categorias") @Tag(name = "Categorías")
public class CategoriaController {
    private final CategoriaService svc; public CategoriaController(CategoriaService svc) { this.svc = svc; }
    @GetMapping public ResponseEntity<List<CategoriaResponse>> listar() { return ResponseEntity.ok(svc.listarTodas()); }
    @GetMapping("/{id}") public ResponseEntity<CategoriaResponse> porId(@PathVariable Long id) { return ResponseEntity.ok(svc.obtenerPorId(id)); }
    @PostMapping @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<CategoriaResponse> crear(@Valid @RequestBody CategoriaRequest r) { return ResponseEntity.status(201).body(svc.crear(r)); }
    @PutMapping("/{id}") @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<CategoriaResponse> editar(@PathVariable Long id, @Valid @RequestBody CategoriaRequest r) { return ResponseEntity.ok(svc.actualizar(id, r)); }
    @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<Void> eliminar(@PathVariable Long id) { svc.eliminar(id); return ResponseEntity.noContent().build(); }
}
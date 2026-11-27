package cl.duoc.automotora.controller;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.service.ProductoService; import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/productos") @Tag(name = "Productos")
public class ProductoController {
    private final ProductoService svc; public ProductoController(ProductoService svc) { this.svc = svc; }
    @GetMapping public ResponseEntity<List<ProductoResponse>> listar() { return ResponseEntity.ok(svc.listarTodos()); }
    @GetMapping("/{id}") public ResponseEntity<ProductoResponse> porId(@PathVariable Long id) { return ResponseEntity.ok(svc.obtenerPorId(id)); }
    @PostMapping @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<ProductoResponse> crear(@Valid @RequestBody ProductoRequest r) { return ResponseEntity.status(201).body(svc.crear(r)); }
    @PutMapping("/{id}") @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<ProductoResponse> editar(@PathVariable Long id, @Valid @RequestBody ProductoRequest r) { return ResponseEntity.ok(svc.actualizar(id, r)); }
    @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<Void> eliminar(@PathVariable Long id) { svc.eliminar(id); return ResponseEntity.noContent().build(); }
}
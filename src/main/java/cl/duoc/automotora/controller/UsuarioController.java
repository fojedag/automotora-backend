package cl.duoc.automotora.controller;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.service.UsuarioService; import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/v1/usuarios") @Tag(name = "Usuarios")
public class UsuarioController {
    private final UsuarioService svc; public UsuarioController(UsuarioService svc) { this.svc = svc; }
    @GetMapping("/me") @PreAuthorize("isAuthenticated()") public ResponseEntity<UsuarioResponse> me(Authentication a) { return ResponseEntity.ok(svc.obtenerPorCorreo(a.getName())); }
    @PutMapping("/me") @PreAuthorize("isAuthenticated()") public ResponseEntity<UsuarioResponse> editMe(Authentication a, @Valid @RequestBody PerfilUpdateRequest r) { return ResponseEntity.ok(svc.actualizarPerfilPropio(a.getName(), r)); }
    @GetMapping @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<List<UsuarioResponse>> listar() { return ResponseEntity.ok(svc.listarTodos()); }
    @GetMapping("/{id}") @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<UsuarioResponse> porId(@PathVariable Long id) { return ResponseEntity.ok(svc.obtenerPorId(id)); }
    @PostMapping @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<UsuarioResponse> crear(@Valid @RequestBody UsuarioAdminRequest r) { return ResponseEntity.status(201).body(svc.crearPorAdmin(r)); }
    @PutMapping("/{id}") @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<UsuarioResponse> editar(@PathVariable Long id, @Valid @RequestBody UsuarioAdminRequest r) { return ResponseEntity.ok(svc.actualizarPorAdmin(id, r)); }
    @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<Void> eliminar(@PathVariable Long id, Authentication a) { svc.eliminar(id, a.getName()); return ResponseEntity.noContent().build(); }
}
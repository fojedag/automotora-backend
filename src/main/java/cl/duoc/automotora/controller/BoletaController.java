package cl.duoc.automotora.controller;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.service.BoletaService; import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/v1/boletas") @Tag(name = "Boletas")
public class BoletaController {
    private final BoletaService svc; public BoletaController(BoletaService svc) { this.svc = svc; }
    @PostMapping @PreAuthorize("hasAnyRole('CLIENTE', 'ADMINISTRADOR')") public ResponseEntity<BoletaResponse> crear(Authentication a, @Valid @RequestBody CrearBoletaRequest r) { return ResponseEntity.status(201).body(svc.crearCompra(a.getName(), r)); }
    @GetMapping @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'VENDEDOR', 'CLIENTE')") public ResponseEntity<List<BoletaResponse>> listar(Authentication a) { return ResponseEntity.ok(svc.listarSegunRol(a.getName())); }
    @GetMapping("/{id}") @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'VENDEDOR', 'CLIENTE')") public ResponseEntity<BoletaResponse> detalle(@PathVariable Long id, Authentication a) { return ResponseEntity.ok(svc.obtenerDetalle(id, a.getName())); }
    @PatchMapping("/{id}/estado") @PreAuthorize("hasRole('ADMINISTRADOR')") public ResponseEntity<BoletaResponse> estado(@PathVariable Long id, @Valid @RequestBody EstadoBoletaRequest r) { return ResponseEntity.ok(svc.cambiarEstado(id, r.estado())); }
}
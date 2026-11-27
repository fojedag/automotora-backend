package cl.duoc.automotora.controller;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.service.AuthService; import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/auth") @Tag(name = "Autenticación")
public class AuthController {
    private final AuthService svc; public AuthController(AuthService svc) { this.svc = svc; }
    @PostMapping("/login") public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest r) { return ResponseEntity.ok(svc.login(r)); }
    @PostMapping("/refresh") public ResponseEntity<AuthResponse> refresh(@Valid @RequestBody RefreshRequest r) { return ResponseEntity.ok(svc.refrescar(r)); }
    @PostMapping("/registro") public ResponseEntity<UsuarioResponse> registro(@Valid @RequestBody RegistroRequest r) { return ResponseEntity.status(201).body(svc.registrarCliente(r)); }
}
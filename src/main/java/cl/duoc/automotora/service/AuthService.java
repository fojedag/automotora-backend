package cl.duoc.automotora.service;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.entity.*; import cl.duoc.automotora.exception.ConflictoNegocioException;
import cl.duoc.automotora.repository.UsuarioRepository; import cl.duoc.automotora.security.JwtService;
import org.springframework.security.authentication.*; import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service
public class AuthService {
    private final UsuarioRepository repo; private final PasswordEncoder enc; private final JwtService jwt; private final AuthenticationManager am;
    public AuthService(UsuarioRepository repo, PasswordEncoder enc, JwtService jwt, AuthenticationManager am) { this.repo = repo; this.enc = enc; this.jwt = jwt; this.am = am; }
    public AuthResponse login(LoginRequest r) {
        am.authenticate(new UsernamePasswordAuthenticationToken(r.correo().trim().toLowerCase(), r.password()));
        Usuario u = repo.findByCorreo(r.correo().trim().toLowerCase()).orElseThrow();
        return new AuthResponse(jwt.generarToken(u), jwt.generarRefreshToken(u), jwt.getExpiracionMs(), UsuarioResponse.fromEntity(u));
    }
    /** Renovacion: valida el refresh token y entrega un par de tokens nuevo. */
    public AuthResponse refrescar(RefreshRequest r) {
        String token = r.refreshToken();
        if (!jwt.esRefresh(token)) throw new BadCredentialsException("Refresh token invalido o vencido.");
        Usuario u = repo.findByCorreo(jwt.extraerCorreo(token)).orElseThrow(() -> new BadCredentialsException("Usuario no encontrado."));
        return new AuthResponse(jwt.generarToken(u), jwt.generarRefreshToken(u), jwt.getExpiracionMs(), UsuarioResponse.fromEntity(u));
    }
    @Transactional public UsuarioResponse registrarCliente(RegistroRequest r) {
        String run = ValidadorRunUtil.normalizarYValidar(r.run()); String correo = r.correo().trim().toLowerCase();
        if (repo.existsByCorreo(correo)) throw new ConflictoNegocioException("Correo ya registrado.");
        if (repo.existsByRun(run)) throw new ConflictoNegocioException("RUN ya registrado.");
        Usuario u = new Usuario(); u.setRun(run); u.setNombre(r.nombre().trim()); u.setCorreo(correo); u.setPassword(enc.encode(r.password())); u.setRol(Rol.CLIENTE); u.setRegion(r.region()); u.setComuna(r.comuna());
        return UsuarioResponse.fromEntity(repo.save(u));
    }
}
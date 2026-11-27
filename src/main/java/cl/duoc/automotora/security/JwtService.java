package cl.duoc.automotora.security;
import cl.duoc.automotora.entity.Usuario; import io.jsonwebtoken.*; import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value; import org.springframework.security.core.userdetails.UserDetails; import org.springframework.stereotype.Service;
import javax.crypto.SecretKey; import java.nio.charset.StandardCharsets; import java.util.*;
@Service
public class JwtService {
    private final SecretKey key; private final long exp; private final long refreshExp;
    public JwtService(@Value("${app.jwt.secret}") String s, @Value("${app.jwt.expiration-ms}") long e, @Value("${app.jwt.refresh-expiration-ms}") long r) {
        this.key = Keys.hmacShaKeyFor(s.getBytes(StandardCharsets.UTF_8)); this.exp = e; this.refreshExp = r;
    }
    /** Access token: corta duracion (15 min). Se envia en cada peticion protegida. */
    public String generarToken(Usuario u) {
        Date a = new Date();
        return Jwts.builder().subject(u.getCorreo()).claims(Map.of("tipo", "access", "rol", u.getRol().name(), "nombre", u.getNombre(), "userId", u.getId())).issuedAt(a).expiration(new Date(a.getTime() + exp)).signWith(key).compact();
    }
    /** Refresh token: larga duracion (7 dias). Solo sirve para pedir un nuevo access token en /auth/refresh. */
    public String generarRefreshToken(Usuario u) {
        Date a = new Date();
        return Jwts.builder().subject(u.getCorreo()).claim("tipo", "refresh").issuedAt(a).expiration(new Date(a.getTime() + refreshExp)).signWith(key).compact();
    }
    public long getExpiracionMs() { return exp; }
    public String extraerCorreo(String t) { return Jwts.parser().verifyWith(key).build().parseSignedClaims(t).getPayload().getSubject(); }
    /** true solo si la firma es valida, no esta vencido y es de tipo refresh. */
    public boolean esRefresh(String t) {
        try { return "refresh".equals(Jwts.parser().verifyWith(key).build().parseSignedClaims(t).getPayload().get("tipo", String.class)); } catch (Exception e) { return false; }
    }
    /** true solo si la firma es valida, no esta vencido, es de tipo access y pertenece al usuario. */
    public boolean esTokenValido(String t, UserDetails ud) {
        try { Claims c = Jwts.parser().verifyWith(key).build().parseSignedClaims(t).getPayload(); return "access".equals(c.get("tipo", String.class)) && c.getSubject().equals(ud.getUsername()) && c.getExpiration().after(new Date()); } catch (Exception e) { return false; }
    }
}

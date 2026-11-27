package cl.duoc.automotora.service;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.entity.Usuario; import cl.duoc.automotora.exception.*;
import cl.duoc.automotora.repository.BoletaRepository; import cl.duoc.automotora.repository.UsuarioRepository; import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service
public class UsuarioService {
    private final UsuarioRepository repo; private final PasswordEncoder enc; private final BoletaRepository bRepo;
    public UsuarioService(UsuarioRepository repo, PasswordEncoder enc, BoletaRepository bRepo) { this.repo = repo; this.enc = enc; this.bRepo = bRepo; }
    @Transactional(readOnly = true) public List<UsuarioResponse> listarTodos() { return repo.findAll().stream().map(UsuarioResponse::fromEntity).toList(); }
    @Transactional(readOnly = true) public UsuarioResponse obtenerPorId(Long id) { return UsuarioResponse.fromEntity(repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."))); }
    @Transactional(readOnly = true) public UsuarioResponse obtenerPorCorreo(String correo) { return UsuarioResponse.fromEntity(repo.findByCorreo(correo).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."))); }
    @Transactional public UsuarioResponse crearPorAdmin(UsuarioAdminRequest r) {
        String run = ValidadorRunUtil.normalizarYValidar(r.run()); String correo = r.correo().trim().toLowerCase();
        if (r.password() == null || r.password().length() < 6) throw new ValidacionNegocioException("Contraseña mínimo 6 caracteres.");
        if (repo.existsByCorreo(correo) || repo.existsByRun(run)) throw new ConflictoNegocioException("RUN o correo ya registrado.");
        Usuario u = new Usuario(); u.setRun(run); u.setNombre(r.nombre().trim()); u.setCorreo(correo); u.setPassword(enc.encode(r.password())); u.setRol(r.rol()); u.setRegion(r.region()); u.setComuna(r.comuna());
        return UsuarioResponse.fromEntity(repo.save(u));
    }
    @Transactional public UsuarioResponse actualizarPorAdmin(Long id, UsuarioAdminRequest r) {
        Usuario u = repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."));
        String run = ValidadorRunUtil.normalizarYValidar(r.run()); String correo = r.correo().trim().toLowerCase();
        if (repo.existsByCorreoAndIdNot(correo, id) || repo.existsByRunAndIdNot(run, id)) throw new ConflictoNegocioException("RUN o correo ya registrado.");
        u.setRun(run); u.setNombre(r.nombre().trim()); u.setCorreo(correo); u.setRol(r.rol()); u.setRegion(r.region()); u.setComuna(r.comuna());
        if (r.password() != null && !r.password().isBlank()) u.setPassword(enc.encode(r.password()));
        return UsuarioResponse.fromEntity(repo.save(u));
    }
    @Transactional public UsuarioResponse actualizarPerfilPropio(String correo, PerfilUpdateRequest r) {
        Usuario u = repo.findByCorreo(correo).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."));
        u.setNombre(r.nombre().trim()); if (r.region() != null) u.setRegion(r.region()); if (r.comuna() != null) u.setComuna(r.comuna());
        if (r.password() != null && !r.password().isBlank()) u.setPassword(enc.encode(r.password()));
        return UsuarioResponse.fromEntity(repo.save(u));
    }
    @Transactional public void eliminar(Long id, String correoActual) {
        Usuario u = repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."));
        if (u.getCorreo().equalsIgnoreCase(correoActual)) throw new ConflictoNegocioException("No puedes eliminar tu propia cuenta.");
        if (bRepo.existsByUsuarioId(id)) throw new ConflictoNegocioException("No se puede eliminar un usuario con boletas asociadas.");
        repo.delete(u);
    }
}
package cl.duoc.automotora.service;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.entity.*; import cl.duoc.automotora.exception.*;
import cl.duoc.automotora.repository.*; import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime; import java.util.List;
@Service
public class BoletaService {
    private final BoletaRepository bRepo; private final ProductoRepository pRepo; private final UsuarioRepository uRepo;
    public BoletaService(BoletaRepository bRepo, ProductoRepository pRepo, UsuarioRepository uRepo) { this.bRepo = bRepo; this.pRepo = pRepo; this.uRepo = uRepo; }
    @Transactional public BoletaResponse crearCompra(String correo, CrearBoletaRequest req) {
        Usuario u = uRepo.findByCorreo(correo).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."));
        Boleta b = new Boleta(); b.setFecha(LocalDateTime.now()); b.setEstado(EstadoBoleta.PAGADA); b.setUsuario(u);
        long total = 0L;
        for (ItemBoletaRequest item : req.items()) {
            Producto p = pRepo.findById(item.productoId()).orElseThrow(() -> new RecursoNoEncontradoException("Vehículo no encontrado."));
            if (p.getStock() < item.cantidad()) throw new ConflictoNegocioException("Stock insuficiente para " + p.getTitulo());
            p.setStock(p.getStock() - item.cantidad()); pRepo.save(p);
            long sub = p.precioFinal() * item.cantidad(); total += sub;
            DetalleBoleta d = new DetalleBoleta(); d.setProducto(p); d.setCantidad(item.cantidad()); d.setPrecioUnitario(p.precioFinal()); d.setSubtotal(sub);
            b.agregarDetalle(d);
        }
        b.setTotal(total);
        return BoletaResponse.fromEntity(bRepo.save(b));
    }
    @Transactional(readOnly = true) public List<BoletaResponse> listarSegunRol(String correo) {
        Usuario u = uRepo.findByCorreo(correo).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."));
        return (u.getRol() == Rol.CLIENTE ? bRepo.findByUsuarioIdOrderByFechaDesc(u.getId()) : bRepo.findAllByOrderByFechaDesc()).stream().map(BoletaResponse::fromEntity).toList();
    }
    @Transactional(readOnly = true) public BoletaResponse obtenerDetalle(Long id, String correo) {
        Usuario u = uRepo.findByCorreo(correo).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."));
        Boleta b = bRepo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Boleta no encontrada."));
        if (u.getRol() == Rol.CLIENTE && !b.getUsuario().getId().equals(u.getId())) throw new AccessDeniedException("Acceso denegado.");
        return BoletaResponse.fromEntity(b);
    }
    @Transactional public BoletaResponse cambiarEstado(Long id, EstadoBoleta estado) {
        Boleta b = bRepo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Boleta no encontrada."));
        if (b.getEstado() == EstadoBoleta.ANULADA) throw new ConflictoNegocioException("La boleta ya está anulada.");
        if (estado == EstadoBoleta.PAGADA && b.getEstado() != EstadoBoleta.PAGADA) throw new ConflictoNegocioException("Una boleta ya procesada no puede volver a PAGADA.");
        if (estado == EstadoBoleta.ANULADA) {
            for (DetalleBoleta d : b.getDetalles()) { Producto p = d.getProducto(); p.setStock(p.getStock() + d.getCantidad()); pRepo.save(p); }
        }
        b.setEstado(estado); return BoletaResponse.fromEntity(bRepo.save(b));
    }
}
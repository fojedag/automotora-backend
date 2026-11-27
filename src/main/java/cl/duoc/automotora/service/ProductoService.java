package cl.duoc.automotora.service;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.entity.*; import cl.duoc.automotora.exception.*;
import cl.duoc.automotora.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class ProductoService {
    private final ProductoRepository pRepo; private final CategoriaRepository cRepo; private final DetalleBoletaRepository dRepo;
    public ProductoService(ProductoRepository pRepo, CategoriaRepository cRepo, DetalleBoletaRepository dRepo) { this.pRepo = pRepo; this.cRepo = cRepo; this.dRepo = dRepo; }
    private void validarOferta(ProductoRequest r) { if (r.precioOferta() != null && r.precioOferta() >= r.precio()) throw new ValidacionNegocioException("El precio de oferta debe ser menor al precio normal."); }
    @Transactional(readOnly = true) public List<ProductoResponse> listarTodos() { return pRepo.findAll().stream().map(ProductoResponse::fromEntity).toList(); }
    @Transactional(readOnly = true) public ProductoResponse obtenerPorId(Long id) { return ProductoResponse.fromEntity(pRepo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Vehículo no encontrado."))); }
    @Transactional public ProductoResponse crear(ProductoRequest r) {
        validarOferta(r);
        Categoria c = cRepo.findById(r.categoriaId()).orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada."));
        Producto p = new Producto(); p.setTitulo(r.titulo().trim()); p.setDescripcion(r.descripcion()); p.setPrecio(r.precio()); p.setPrecioOferta(r.precioOferta()); p.setStock(r.stock()); p.setImagen(r.imagen() != null && !r.imagen().isBlank() ? r.imagen() : "img/image.png"); p.setCategoria(c);
        return ProductoResponse.fromEntity(pRepo.save(p));
    }
    @Transactional public ProductoResponse actualizar(Long id, ProductoRequest r) {
        validarOferta(r);
        Producto p = pRepo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Vehículo no encontrado."));
        Categoria c = cRepo.findById(r.categoriaId()).orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada."));
        p.setTitulo(r.titulo().trim()); p.setDescripcion(r.descripcion()); p.setPrecio(r.precio()); p.setPrecioOferta(r.precioOferta()); p.setStock(r.stock()); if (r.imagen() != null && !r.imagen().isBlank()) p.setImagen(r.imagen()); p.setCategoria(c);
        return ProductoResponse.fromEntity(pRepo.save(p));
    }
    @Transactional public void eliminar(Long id) {
        Producto p = pRepo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Vehículo no encontrado."));
        if (dRepo.existsByProductoId(id)) throw new ConflictoNegocioException("No se puede eliminar un vehículo con ventas asociadas.");
        pRepo.delete(p);
    }
}
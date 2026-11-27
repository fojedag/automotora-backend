package cl.duoc.automotora.service;
import cl.duoc.automotora.dto.ProductoRequest; import cl.duoc.automotora.entity.Producto;
import cl.duoc.automotora.exception.*; import cl.duoc.automotora.repository.*;
import org.junit.jupiter.api.Test; import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension; import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {
    @Mock ProductoRepository pRepo; @Mock CategoriaRepository cRepo; @Mock DetalleBoletaRepository dRepo; @InjectMocks ProductoService svc;
    @Test void noEliminaProductoConVentasAsociadas() {
        Producto p = new Producto(); p.setId(1L);
        when(pRepo.findById(1L)).thenReturn(Optional.of(p));
        when(dRepo.existsByProductoId(1L)).thenReturn(true);
        assertThrows(ConflictoNegocioException.class, () -> svc.eliminar(1L));
        verify(pRepo, never()).delete(any());
    }
    @Test void eliminaProductoSinVentas() {
        Producto p = new Producto(); p.setId(1L);
        when(pRepo.findById(1L)).thenReturn(Optional.of(p));
        when(dRepo.existsByProductoId(1L)).thenReturn(false);
        svc.eliminar(1L);
        verify(pRepo).delete(p);
    }
    @Test void eliminarInexistenteLanza404() {
        when(pRepo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> svc.eliminar(99L));
    }
    @Test void ofertaDebeSerMenorQueElPrecioNormal() {
        ProductoRequest r = new ProductoRequest("Auto", "d", 1000L, 2000L, 1, null, 1L);
        assertThrows(ValidacionNegocioException.class, () -> svc.crear(r));
    }
}

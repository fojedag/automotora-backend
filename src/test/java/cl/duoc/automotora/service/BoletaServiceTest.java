package cl.duoc.automotora.service;
import cl.duoc.automotora.dto.*; import cl.duoc.automotora.entity.*; import cl.duoc.automotora.exception.ConflictoNegocioException;
import cl.duoc.automotora.repository.*; import org.junit.jupiter.api.Test; import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension; import java.util.*;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class BoletaServiceTest {
    @Mock BoletaRepository bRepo; @Mock ProductoRepository pRepo; @Mock UsuarioRepository uRepo; @InjectMocks BoletaService svc;
    @Test void descuentaStockYCalculaTotal() {
        Usuario u = new Usuario(); u.setId(1L); u.setCorreo("c@duoc.cl"); u.setRol(Rol.CLIENTE);
        Categoria c = new Categoria("Dep", ""); c.setId(1L);
        Producto p = new Producto(); p.setId(10L); p.setTitulo("Mustang"); p.setPrecio(45000000L); p.setStock(5); p.setCategoria(c);
        when(uRepo.findByCorreo("c@duoc.cl")).thenReturn(Optional.of(u));
        when(pRepo.findById(10L)).thenReturn(Optional.of(p));
        when(bRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        BoletaResponse res = svc.crearCompra("c@duoc.cl", new CrearBoletaRequest(List.of(new ItemBoletaRequest(10L, 2))));
        assertEquals(90000000L, res.total()); assertEquals(3, p.getStock());
    }
    @Test void fallaSiNoHayStock() {
        Usuario u = new Usuario(); u.setCorreo("c@duoc.cl");
        Producto p = new Producto(); p.setId(10L); p.setTitulo("Mustang"); p.setStock(1);
        when(uRepo.findByCorreo("c@duoc.cl")).thenReturn(Optional.of(u));
        when(pRepo.findById(10L)).thenReturn(Optional.of(p));
        assertThrows(ConflictoNegocioException.class, () -> svc.crearCompra("c@duoc.cl", new CrearBoletaRequest(List.of(new ItemBoletaRequest(10L, 5)))));
    }
    @Test void anularBoletaReponeStock() {
        Usuario u = new Usuario(); u.setId(1L); u.setCorreo("c@duoc.cl"); u.setNombre("Cliente");
        Producto p = new Producto(); p.setId(10L); p.setTitulo("Mustang"); p.setStock(3);
        DetalleBoleta d = new DetalleBoleta(); d.setProducto(p); d.setCantidad(2);
        Boleta b = new Boleta(); b.setEstado(EstadoBoleta.PAGADA); b.setUsuario(u); b.agregarDetalle(d);
        when(bRepo.findById(1L)).thenReturn(Optional.of(b));
        when(bRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        BoletaResponse res = svc.cambiarEstado(1L, EstadoBoleta.ANULADA);
        assertEquals(5, p.getStock()); assertEquals(EstadoBoleta.ANULADA, res.estado());
    }
    @Test void noSePuedeCambiarEstadoDeBoletaAnulada() {
        Boleta b = new Boleta(); b.setEstado(EstadoBoleta.ANULADA);
        when(bRepo.findById(1L)).thenReturn(Optional.of(b));
        assertThrows(ConflictoNegocioException.class, () -> svc.cambiarEstado(1L, EstadoBoleta.PAGADA));
    }
    @Test void cobraPrecioDeOfertaSiExiste() {
        Usuario u = new Usuario(); u.setId(1L); u.setCorreo("c@duoc.cl"); u.setRol(Rol.CLIENTE);
        Categoria c = new Categoria("Sedán", ""); c.setId(1L);
        Producto p = new Producto(); p.setId(10L); p.setTitulo("Civic"); p.setPrecio(22000000L); p.setPrecioOferta(20490000L); p.setStock(5); p.setCategoria(c);
        when(uRepo.findByCorreo("c@duoc.cl")).thenReturn(Optional.of(u));
        when(pRepo.findById(10L)).thenReturn(Optional.of(p));
        when(bRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        BoletaResponse res = svc.crearCompra("c@duoc.cl", new CrearBoletaRequest(List.of(new ItemBoletaRequest(10L, 1))));
        assertEquals(20490000L, res.total());
    }
    @Test void unaBoletaEntregadaNoVuelveAPagada() {
        Boleta b = new Boleta(); b.setEstado(EstadoBoleta.ENTREGADA);
        when(bRepo.findById(1L)).thenReturn(Optional.of(b));
        assertThrows(ConflictoNegocioException.class, () -> svc.cambiarEstado(1L, EstadoBoleta.PAGADA));
    }
}

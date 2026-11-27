package cl.duoc.automotora.dto;
import cl.duoc.automotora.entity.DetalleBoleta;
public record DetalleBoletaResponse(Long id, Long productoId, String productoTitulo, Integer cantidad, Long precioUnitario, Long subtotal) { public static DetalleBoletaResponse fromEntity(DetalleBoleta d) { return new DetalleBoletaResponse(d.getId(), d.getProducto().getId(), d.getProducto().getTitulo(), d.getCantidad(), d.getPrecioUnitario(), d.getSubtotal()); } }

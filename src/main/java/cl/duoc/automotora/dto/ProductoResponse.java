package cl.duoc.automotora.dto;
import cl.duoc.automotora.entity.Producto;
public record ProductoResponse(Long id, String titulo, String descripcion, Long precio, Long precioOferta, Long precioFinal, boolean enOferta, Integer stock, String imagen, Long categoriaId, String categoriaNombre) { public static ProductoResponse fromEntity(Producto p) { return new ProductoResponse(p.getId(), p.getTitulo(), p.getDescripcion(), p.getPrecio(), p.getPrecioOferta(), p.precioFinal(), p.getPrecioOferta() != null, p.getStock(), p.getImagen(), p.getCategoria().getId(), p.getCategoria().getNombre()); } }

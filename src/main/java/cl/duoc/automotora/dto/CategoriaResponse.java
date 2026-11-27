package cl.duoc.automotora.dto;
import cl.duoc.automotora.entity.Categoria;
public record CategoriaResponse(Long id, String nombre, String descripcion) { public static CategoriaResponse fromEntity(Categoria c) { return new CategoriaResponse(c.getId(), c.getNombre(), c.getDescripcion()); } }

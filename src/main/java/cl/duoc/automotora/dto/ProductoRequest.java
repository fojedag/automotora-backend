package cl.duoc.automotora.dto;
import jakarta.validation.constraints.*;
public record ProductoRequest(@NotBlank String titulo, String descripcion, @NotNull @Min(1) Long precio, @Min(1) Long precioOferta, @NotNull @Min(0) Integer stock, String imagen, @NotNull Long categoriaId) {}

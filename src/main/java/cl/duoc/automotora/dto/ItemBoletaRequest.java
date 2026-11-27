package cl.duoc.automotora.dto;
import jakarta.validation.constraints.*;
public record ItemBoletaRequest(@NotNull Long productoId, @NotNull @Min(1) Integer cantidad) {}

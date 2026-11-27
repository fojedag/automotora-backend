package cl.duoc.automotora.dto;
import cl.duoc.automotora.entity.EstadoBoleta; import jakarta.validation.constraints.NotNull;
public record EstadoBoletaRequest(@NotNull EstadoBoleta estado) {}

package cl.duoc.automotora.dto;
import jakarta.validation.Valid; import jakarta.validation.constraints.NotEmpty; import java.util.List;
public record CrearBoletaRequest(@NotEmpty @Valid List<ItemBoletaRequest> items) {}

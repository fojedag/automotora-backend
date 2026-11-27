package cl.duoc.automotora.dto;
import jakarta.validation.constraints.NotBlank;
public record PerfilUpdateRequest(@NotBlank String nombre, String region, String comuna, String password) {}

package cl.duoc.automotora.dto;
import jakarta.validation.constraints.*;
public record RegistroRequest(@NotBlank String run, @NotBlank String nombre, @NotBlank @Email String correo, @NotBlank @Size(min=6) String password, @NotBlank String region, @NotBlank String comuna) {}

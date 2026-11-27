package cl.duoc.automotora.dto;
import cl.duoc.automotora.entity.Rol;
import jakarta.validation.constraints.*;
public record UsuarioAdminRequest(@NotBlank String run, @NotBlank String nombre, @NotBlank @Email String correo, String password, @NotNull Rol rol, String region, String comuna) {}

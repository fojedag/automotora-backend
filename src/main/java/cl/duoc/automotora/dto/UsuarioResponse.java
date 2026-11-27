package cl.duoc.automotora.dto;
import cl.duoc.automotora.entity.*;
public record UsuarioResponse(Long id, String run, String nombre, String correo, Rol rol, String region, String comuna) { public static UsuarioResponse fromEntity(Usuario u) { return new UsuarioResponse(u.getId(), u.getRun(), u.getNombre(), u.getCorreo(), u.getRol(), u.getRegion(), u.getComuna()); } }

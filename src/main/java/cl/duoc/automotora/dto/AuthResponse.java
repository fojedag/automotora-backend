package cl.duoc.automotora.dto;
public record AuthResponse(String token, String refreshToken, long expiraEnMs, String tipo, UsuarioResponse usuario) { public AuthResponse(String t, String r, long e, UsuarioResponse u) { this(t, r, e, "Bearer", u); } }

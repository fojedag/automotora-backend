package cl.duoc.automotora.dto;
import java.time.LocalDateTime; import java.util.Map;
public record ErrorResponse(LocalDateTime timestamp, int status, String error, String mensaje, String path, Map<String, String> errores) { public ErrorResponse(int s, String e, String m, String p) { this(LocalDateTime.now(), s, e, m, p, null); } public ErrorResponse(int s, String e, String m, String p, Map<String, String> er) { this(LocalDateTime.now(), s, e, m, p, er); } }

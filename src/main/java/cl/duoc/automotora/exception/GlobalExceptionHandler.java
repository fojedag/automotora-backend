package cl.duoc.automotora.exception;
import cl.duoc.automotora.dto.ErrorResponse; import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*; import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException; import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<ErrorResponse> hVal(MethodArgumentNotValidException ex, HttpServletRequest req) {
        Map<String, String> e = new HashMap<>(); for (FieldError f : ex.getBindingResult().getFieldErrors()) e.put(f.getField(), f.getDefaultMessage());
        return ResponseEntity.badRequest().body(new ErrorResponse(400, "Bad Request", "Error de validación", req.getRequestURI(), e));
    }
    @ExceptionHandler(ValidacionNegocioException.class) public ResponseEntity<ErrorResponse> hNeg(ValidacionNegocioException ex, HttpServletRequest req) { return ResponseEntity.badRequest().body(new ErrorResponse(400, "Bad Request", ex.getMessage(), req.getRequestURI())); }
    @ExceptionHandler(BadCredentialsException.class) public ResponseEntity<ErrorResponse> hCred(BadCredentialsException ex, HttpServletRequest req) { return ResponseEntity.status(401).body(new ErrorResponse(401, "Unauthorized", "Credenciales inválidas.", req.getRequestURI())); }
    @ExceptionHandler(AccessDeniedException.class) public ResponseEntity<ErrorResponse> hDen(AccessDeniedException ex, HttpServletRequest req) { return ResponseEntity.status(403).body(new ErrorResponse(403, "Forbidden", "No tienes permisos.", req.getRequestURI())); }
    @ExceptionHandler(RecursoNoEncontradoException.class) public ResponseEntity<ErrorResponse> hNf(RecursoNoEncontradoException ex, HttpServletRequest req) { return ResponseEntity.status(404).body(new ErrorResponse(404, "Not Found", ex.getMessage(), req.getRequestURI())); }
    @ExceptionHandler(ConflictoNegocioException.class) public ResponseEntity<ErrorResponse> hCf(ConflictoNegocioException ex, HttpServletRequest req) { return ResponseEntity.status(409).body(new ErrorResponse(409, "Conflict", ex.getMessage(), req.getRequestURI())); }
    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class) public ResponseEntity<ErrorResponse> hInt(org.springframework.dao.DataIntegrityViolationException ex, HttpServletRequest req) { return ResponseEntity.status(409).body(new ErrorResponse(409, "Conflict", "La operación viola una restricción de datos (registro duplicado o en uso).", req.getRequestURI())); }
    @ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class) public ResponseEntity<ErrorResponse> hBody(org.springframework.http.converter.HttpMessageNotReadableException ex, HttpServletRequest req) { return ResponseEntity.badRequest().body(new ErrorResponse(400, "Bad Request", "Cuerpo de la petición inválido.", req.getRequestURI())); }
    @ExceptionHandler(Exception.class) public ResponseEntity<ErrorResponse> hGen(Exception ex, HttpServletRequest req) { return ResponseEntity.status(500).body(new ErrorResponse(500, "Internal Server Error", "Error interno.", req.getRequestURI())); }
}
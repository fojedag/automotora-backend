package cl.duoc.automotora.service;
import cl.duoc.automotora.exception.ValidacionNegocioException;
public final class ValidadorRunUtil {
    private ValidadorRunUtil() {}
    public static String normalizarYValidar(String raw) {
        if (raw == null || raw.isBlank()) throw new ValidacionNegocioException("El RUN es obligatorio.");
        String l = raw.replace(".", "").replace("-", "").trim().toUpperCase();
        if (!l.matches("^[0-9]{7,8}[0-9K]$")) throw new ValidacionNegocioException("Formato de RUN inválido.");
        String cuerpo = l.substring(0, l.length() - 1); char dv = l.charAt(l.length() - 1);
        int rut = Integer.parseInt(cuerpo), m = 0, s = 1;
        for (; rut != 0; rut /= 10) s = (s + rut % 10 * (9 - m++ % 6)) % 11;
        char calc = (char) (s != 0 ? s + 47 : 75);
        if (dv != calc) throw new ValidacionNegocioException("Dígito verificador de RUN inválido.");
        return cuerpo + "-" + dv;
    }
}
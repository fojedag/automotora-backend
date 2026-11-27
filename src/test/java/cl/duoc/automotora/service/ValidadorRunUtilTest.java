package cl.duoc.automotora.service;
import cl.duoc.automotora.exception.ValidacionNegocioException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ValidadorRunUtilTest {
    @Test void normalizaRunValidoConPuntosYGuion() { assertEquals("15444332-0", ValidadorRunUtil.normalizarYValidar("15.444.332-0")); }
    @Test void aceptaRunConDigitoK() { assertEquals("10000013-K", ValidadorRunUtil.normalizarYValidar("10.000.013-k")); }
    @Test void rechazaDigitoVerificadorIncorrecto() { assertThrows(ValidacionNegocioException.class, () -> ValidadorRunUtil.normalizarYValidar("15444332-1")); }
    @Test void rechazaFormatoInvalido() { assertThrows(ValidacionNegocioException.class, () -> ValidadorRunUtil.normalizarYValidar("abc")); }
    @Test void rechazaRunVacio() { assertThrows(ValidacionNegocioException.class, () -> ValidadorRunUtil.normalizarYValidar("")); }
}

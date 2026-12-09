package mx.taller.cuentas_api.util;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MontoUtilTest {

    @Test
    @DisplayName("validarPositivo no lanza excepción cuando el monto es positivo")
    void validarPositivoAceptaMontoPositivo() {
        assertDoesNotThrow(() -> MontoUtil.validarPositivo(new BigDecimal("0.01")));
    }

    @Test
    @DisplayName("validarPositivo lanza MontoInvalidoException cuando el monto es cero, negativo o nulo")
    void validarPositivoRechazaCeroNegativoONulo() {
        assertAll(
            () -> assertThrows(MontoInvalidoException.class, () -> MontoUtil.validarPositivo(BigDecimal.ZERO)),
            () -> assertThrows(MontoInvalidoException.class, () -> MontoUtil.validarPositivo(new BigDecimal("-5.00"))),
            () -> assertThrows(MontoInvalidoException.class, () -> MontoUtil.validarPositivo(null))
        );
    }

    @Test
    @DisplayName("MontoInvalidoException es una subclase de DatoInvalidoException")
    void montoInvalidoEsDatoInvalido() {
        MontoInvalidoException ex = new MontoInvalidoException("Monto inválido");
        assertInstanceOf(DatoInvalidoException.class, ex);
    }
}
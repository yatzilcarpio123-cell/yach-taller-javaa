package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.enums.EstatusCuenta;
class CuentaTest {

    private Cuenta cuenta;

    @BeforeEach
    void setUp() {
        cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
    }

    private void assertSaldo(String esperado) {
        assertEquals(0, new BigDecimal(esperado).compareTo(cuenta.getSaldo()));
    }


    @Test
@DisplayName("R1: Una cuenta nueva guarda número, titular y saldo inicial, y su id es null")
void crearCuentaNueva() {
    assertAll(
        () -> assertNull(cuenta.getId()),
        () -> assertEquals("1000000000", cuenta.getNumero()),
        () -> assertEquals("Ana López", cuenta.getTitular()),
        () -> assertSaldo("100.00")
    );
}

@Test
@DisplayName("R1: Titular vacío o nulo lanza DatoInvalidoException")
void titularVacioONulo() {
    assertAll(
        () -> assertThrows(DatoInvalidoException.class,
            () -> new Cuenta("1000000000", null, new BigDecimal("100.00"))),
        () -> assertThrows(DatoInvalidoException.class,
            () -> new Cuenta("1000000000", "   ", new BigDecimal("100.00")))
    );
}

@Test
@DisplayName("R1: Saldo inicial negativo lanza MontoInvalidoException")
void saldoInicialNegativo() {
    assertThrows(MontoInvalidoException.class,
        () -> new Cuenta("1000000000", "Ana López", new BigDecimal("-0.01")));
}

@Test
@DisplayName("abonar aumenta el saldo cuando el monto es positivo")
void abonarAumentaElSaldo() {
    cuenta.abonar(new BigDecimal("50.00"));
    assertEquals(0, new BigDecimal("150.00").compareTo(cuenta.getSaldo()));
}

@Test
@DisplayName("abonar cero o negativo lanza MontoInvalidoException y no cambia el saldo")
void abonarCeroONegativoLanzaExcepcion() {
    assertAll(
        () -> assertThrows(MontoInvalidoException.class, () -> cuenta.abonar(BigDecimal.ZERO)),
        () -> assertThrows(MontoInvalidoException.class, () -> cuenta.abonar(new BigDecimal("-10.00"))),
        () -> assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()))
    );
}

@Test
@DisplayName("cargar disminuye el saldo cuando el monto es positivo")
void cargarDisminuyeElSaldo() {
    cuenta.cargar(new BigDecimal("30.00"));
    assertEquals(0, new BigDecimal("70.00").compareTo(cuenta.getSaldo()));
}

@Test
@DisplayName("cargar cero o negativo lanza MontoInvalidoException y no cambia el saldo")
void cargarCeroONegativoLanzaExcepcion() {
    assertAll(
        () -> assertThrows(MontoInvalidoException.class, () -> cuenta.cargar(BigDecimal.ZERO)),
        () -> assertThrows(MontoInvalidoException.class, () -> cuenta.cargar(new BigDecimal("-10.00"))),
        () -> assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()))
    );
}

@Test
@DisplayName("cargar más del saldo disponible lanza SaldoInsuficienteException y no cambia el saldo")
void cargarMontoMayorAlSaldoLanzaExcepcion() {
    assertAll(
        () -> assertThrows(SaldoInsuficienteException.class, () -> cuenta.cargar(new BigDecimal("100.01"))),
        () -> assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()))
    );
}

@Test
@DisplayName("toda cuenta nueva nace con estatus ACTIVA")
void cuentaNuevaNaceActiva() {
    assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
}

@Test
@DisplayName("bloquear cambia el estatus de la cuenta a BLOQUEADA")
void bloquearCambiaEstatusABloqueada() {
    cuenta.bloquear();
    assertEquals(EstatusCuenta.BLOQUEADA, cuenta.getEstatus());
}

@Test
@DisplayName("desbloquear devuelve el estatus de la cuenta a ACTIVA")
void desbloquearDevuelveEstatusAActiva() {
    cuenta.bloquear();
    cuenta.desbloquear();
    assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
}

@Test
@DisplayName("abonar en cuenta bloqueada lanza CuentaBloqueadaException y no cambia el saldo")
void abonarEnCuentaBloqueadaLanzaExcepcion() {
    cuenta.bloquear();
    assertAll(
        () -> assertThrows(CuentaBloqueadaException.class, () -> cuenta.abonar(new BigDecimal("50.00"))),
        () -> assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()))
    );
    }   

@Test
@DisplayName("cargar en cuenta bloqueada lanza CuentaBloqueadaException y no cambia el saldo")
void cargarEnCuentaBloqueadaLanzaExcepcion() {
    cuenta.bloquear();
    assertAll(
        () -> assertThrows(CuentaBloqueadaException.class, () -> cuenta.cargar(new BigDecimal("30.00"))),
        () -> assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()))
    );
}

@Test
    @DisplayName("Ciclo 14: actualizarTitular cambia el titular")
    void actualizarTitularCambiaElTitular() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.actualizarTitular("Ana María López");
        assertEquals("Ana María López", cuenta.getTitular());
    }

    @Test
    @DisplayName("Ciclo 15 (R1): actualizarTitular no acepta titular nulo o vacío")
    void actualizarTitularNoAceptaNuloOVacio() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));

        assertAll(
            () -> assertThrows(DatoInvalidoException.class, () -> cuenta.actualizarTitular(null)),
            () -> assertThrows(DatoInvalidoException.class, () -> cuenta.actualizarTitular("   ")),
            () -> assertEquals("Ana López", cuenta.getTitular())
        );
    }
}
package mx.taller.cuentas_api.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.service.NumeroCuentasService;

class NumeroCuentaServiceImplTest {

    private NumeroCuentasService service;

    @BeforeEach
    void setUp() {
        service = new NumeroCuentasServiceImpl();
    }

    @Test
    void siguiente_devuelveNumeroDe10Digitos() {
        String numero = service.siguiente();
        assertTrue(numero.matches("\\d{10}"));
    }

    @Test
    void siguiente_devuelveNumerosDistintosYConsecutivos() {
        String primero = service.siguiente();
        String segundo = service.siguiente();

        assertNotEquals(primero, segundo);
        assertEquals(Long.parseLong(primero) + 1, Long.parseLong(segundo));
    }
}
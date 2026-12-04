package mx.taller.cuentas_api.service;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import mx.taller.cuentas_api.service.impl.NumeroCuentasServiceImpl;

@SpringBootTest
class NumeroCuentaServiceContextTest {

    private final NumeroCuentasService numeroCuentaService;

    @Autowired
    NumeroCuentaServiceContextTest(NumeroCuentasService numeroCuentaService) {
        this.numeroCuentaService = numeroCuentaService;
    }

    @Test
    void beanExisteYEsInstanciaDeImpl() {
        assertNotNull(numeroCuentaService);
        assertInstanceOf(NumeroCuentasServiceImpl.class, numeroCuentaService);
    }

    @Test
    void beanDevuelveNumeroDe10Digitos() {
        String numero = numeroCuentaService.siguiente();
        assertTrue(numero.matches("\\d{10}"));
    }

}

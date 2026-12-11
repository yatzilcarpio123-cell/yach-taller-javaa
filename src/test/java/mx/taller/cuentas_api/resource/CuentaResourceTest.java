package mx.taller.cuentas_api.resource;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.net.URI;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.ws.rs.core.Response;
import mx.taller.cuentas_api.dto.CuentaRequestDto;
import mx.taller.cuentas_api.exception.CuentaNoEncontradaException;
import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.service.CuentaService;

/**
 * Material base del módulo 10: la prueba unitaria del recurso.
 * CuentaResource se prueba como una clase Java más: el servicio es un mock,
 * no hay servidor ni HTTP. Las pruebas las escribes tú (demo y práctica guiada).
 */
@ExtendWith(MockitoExtension.class)
class CuentaResourceTest {

    @Mock
    private CuentaService cuentaService;

    @InjectMocks
    private CuentaResource cuentaResource;

    @Test
    @DisplayName("consultar responde 200 con la cuenta que devuelve el servicio")
    void consultarResponde200ConLaCuenta() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaService.consultar(1L)).thenReturn(cuenta);

        Response response = cuentaResource.consultar(1L);

        assertEquals(200, response.getStatus());
        assertSame(cuenta, response.getEntity());
    }

    @Test
    @DisplayName("consultar una cuenta inexistente deja pasar la excepción")
    void consultarInexistenteLanzaLaExcepcion() {
        when(cuentaService.consultar(99L)).thenThrow(new CuentaNoEncontradaException(99L));

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaResource.consultar(99L));
    }

    @Test
    @DisplayName("abrir responde 201 con Location y delega al servicio")
    void abrirResponde201ConLocation() {
        CuentaRequestDto dto = new CuentaRequestDto();
        dto.setTitular("Ana López");
        dto.setSaldoInicial(new BigDecimal("100.00"));

        Cuenta cuentaCreada = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuentaCreada.setId(1L);

        when(cuentaService.abrir("Ana López", new BigDecimal("100.00"))).thenReturn(cuentaCreada);

        Response response = cuentaResource.abrir(dto);

        assertEquals(201, response.getStatus());
        assertEquals(URI.create("/cuentas/1"), response.getLocation());
        verify(cuentaService).abrir("Ana López", new BigDecimal("100.00"));
    }

    @Test
    @DisplayName("cerrar responde 204 y delega al servicio")
    void cerrarResponde204() {
        Response response = cuentaResource.cerrar(1L);

        assertEquals(204, response.getStatus());
        verify(cuentaService).cerrar(1L);
    }
}
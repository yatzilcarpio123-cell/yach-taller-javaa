package mx.taller.cuentas_api.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.doThrow;

import java.math.BigDecimal;
import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.repository.CuentaRepository;
import mx.taller.cuentas_api.service.NumeroCuentasService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertSame;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertThrows;
import mx.taller.cuentas_api.exception.CuentaNoEncontradaException;
import java.util.List;
import static org.mockito.ArgumentMatchers.anyLong;
import mx.taller.cuentas_api.exception.CuentaConSaldoException;

@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {

    @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private NumeroCuentasService numeroCuentaService;

    @InjectMocks
    private CuentaServiceImpl cuentaService;

    @Test
    @DisplayName("P1: abrir solicita número de cuenta, crea la cuenta y la guarda")
    void abrirDebeCrearYGuardarCuenta() {
        when(numeroCuentaService.siguiente()).thenReturn("1000000000");
        when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(invocacion -> {
            Cuenta cuentaGuardada = invocacion.getArgument(0);
            cuentaGuardada.setId(1L);
            return cuentaGuardada;
        });

        Cuenta resultado = cuentaService.abrir("Ana López", new BigDecimal("100.00"));

        assertAll(
            () -> assertEquals(1L, resultado.getId()),
            () -> assertEquals("1000000000", resultado.getNumero()),
            () -> assertEquals("Ana López", resultado.getTitular())
        );
        verify(numeroCuentaService).siguiente();
        verify(cuentaRepository).save(any(Cuenta.class));
    }
    @Test
    @DisplayName("P2: consultar devuelve la cuenta cuando existe")
    void consultarDebeDevolverCuentaCuandoExiste() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        Cuenta resultado = cuentaService.consultar(1L);

        assertSame(cuenta, resultado);
        verify(cuentaRepository).findById(1L);
    }

    @Test
    @DisplayName("P3 (R5): consultar una cuenta inexistente lanza CuentaNoEncontradaException")
    void consultarDebeLanzarExcepcionCuandoNoExiste() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaService.consultar(99L));
        verify(cuentaRepository).findById(99L);
    }
    @Test
    @DisplayName("P4: listar devuelve todas las cuentas del repositorio")
    void listarDebeDevolverTodasLasCuentas() {
        Cuenta c1 = new Cuenta("1000000001", "Ana López", new BigDecimal("100.00"));
        Cuenta c2 = new Cuenta("1000000002", "Luis Pérez", new BigDecimal("250.00"));
        when(cuentaRepository.findAll()).thenReturn(List.of(c1, c2));

        List<Cuenta> resultado = cuentaService.listar();

        assertEquals(2, resultado.size());
        verify(cuentaRepository).findAll();
    }

    @Test
    @DisplayName("P5 (R5): actualizarTitular de una cuenta inexistente lanza CuentaNoEncontradaException y no guarda")
    void actualizarTitularDeCuentaInexistenteLanzaExcepcion() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaService.actualizarTitular(99L, "Ana María López"));
        verify(cuentaRepository, never()).save(any(Cuenta.class));
    }

    @Test
    @DisplayName("P6: actualizarTitular cambia el titular de la cuenta existente y la guarda")
    void actualizarTitularDebeCambiarYGuardarCuenta() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        when(cuentaRepository.save(cuenta)).thenReturn(cuenta);

        Cuenta resultado = cuentaService.actualizarTitular(1L, "Ana María López");

        assertEquals("Ana María López", resultado.getTitular());
        verify(cuentaRepository).save(cuenta);
    }

    @Test
    @DisplayName("P7 (R5): cerrar una cuenta inexistente lanza CuentaNoEncontradaException y no borra")
    void cerrarCuentaInexistenteLanzaExcepcion() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaService.cerrar(99L));
        verify(cuentaRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("P8: cerrar una cuenta con saldo cero la elimina del repositorio")
    void cerrarCuentaConSaldoCeroLaElimina() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", BigDecimal.ZERO);
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        cuentaService.cerrar(1L);

        verify(cuentaRepository).deleteById(1L);
    }

    @Test
    @DisplayName("P9 (R6): cerrar una cuenta con saldo mayor que cero lanza CuentaConSaldoException y no borra")
    void cerrarCuentaConSaldoPositivoLanzaExcepcion() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        assertThrows(CuentaConSaldoException.class, () -> cuentaService.cerrar(1L));
        verify(cuentaRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("P10: si el repositorio falla al borrar, la excepción se propaga")
    void cerrarPropagaExcepcionSiRepositorioFalla() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", BigDecimal.ZERO);
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        doThrow(new IllegalStateException("Error al eliminar")).when(cuentaRepository).deleteById(1L);

        assertThrows(IllegalStateException.class, () -> cuentaService.cerrar(1L));
    }
}
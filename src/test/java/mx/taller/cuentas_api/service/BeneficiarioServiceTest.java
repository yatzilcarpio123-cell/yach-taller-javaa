package mx.taller.cuentas_api.service;

import mx.taller.cuentas_api.dto.BeneficiarioRequestDto;
import mx.taller.cuentas_api.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.model.Beneficiario;
import mx.taller.cuentas_api.repository.BeneficiarioRepository;
import mx.taller.cuentas_api.service.impl.BeneficiarioServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BeneficiarioServiceTest {

    @Mock
    private BeneficiarioRepository repository;

    @InjectMocks
    private BeneficiarioServiceImpl service;

    @Test
    void crear_conCuentaDestinoValida_guardaYRetornaBeneficiarioActivo() {
        BeneficiarioRequestDto dto = new BeneficiarioRequestDto();
        dto.setAlias("Mamá");
        dto.setNumeroCuentaDestino("1234567890");

        when(repository.save(any(Beneficiario.class))).thenAnswer(inv -> {
            Beneficiario b = inv.getArgument(0);
            b.setId(1L);
            return b;
        });

        Beneficiario resultado = service.crear(dto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Mamá", resultado.getAlias());
        assertEquals("1234567890", resultado.getNumeroCuentaDestino());
        assertTrue(resultado.isActivo());
        verify(repository).save(any(Beneficiario.class));
    }

    @Test
    void crear_conCuentaDestinoInvalida_lanzaDatoInvalidoException() {
        BeneficiarioRequestDto dto = new BeneficiarioRequestDto();
        dto.setAlias("Mamá");
        dto.setNumeroCuentaDestino("12345");

        assertThrows(DatoInvalidoException.class, () -> service.crear(dto));
        verify(repository, never()).save(any());
    }

    @Test
    void buscarPorId_cuandoExiste_retornaBeneficiario() {
        Beneficiario b = new Beneficiario("Mamá", "1234567890");
        b.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(b));

        Beneficiario encontrado = service.buscarPorId(1L);

        assertEquals(1L, encontrado.getId());
        assertEquals("Mamá", encontrado.getAlias());
    }

    @Test
    void buscarPorId_cuandoNoExiste_lanzaBeneficiarioNoEncontradoException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BeneficiarioNoEncontradoException.class, () -> service.buscarPorId(99L));
    }
}
package mx.taller.cuentas_api.resource;

import jakarta.ws.rs.core.Response;
import mx.taller.cuentas_api.dto.BeneficiarioRequestDto;
import mx.taller.cuentas_api.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.model.Beneficiario;
import mx.taller.cuentas_api.service.BeneficiarioService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BeneficiarioResourceTest {

    @Mock
    private BeneficiarioService beneficiarioService;

    @InjectMocks
    private BeneficiarioResource beneficiarioResource;

    @Test
    @DisplayName("consultar responde 200 y el beneficiario cuando existe")
    void buscarPorId_cuandoExiste_responde200() {
        Beneficiario b = new Beneficiario("Mamá", "1234567890");
        b.setId(1L);
        when(beneficiarioService.buscarPorId(1L)).thenReturn(b);

        Response response = beneficiarioResource.buscarPorId(1L);

        assertEquals(200, response.getStatus());
        assertEquals(b, response.getEntity());
        verify(beneficiarioService).buscarPorId(1L);
    }

    @Test
    @DisplayName("consultar propaga BeneficiarioNoEncontradoException cuando no existe")
    void buscarPorId_cuandoNoExiste_lanzaExcepcion() {
        when(beneficiarioService.buscarPorId(99L))
                .thenThrow(new BeneficiarioNoEncontradoException(99L));

        assertThrows(BeneficiarioNoEncontradoException.class,
                () -> beneficiarioResource.buscarPorId(99L));
    }
}
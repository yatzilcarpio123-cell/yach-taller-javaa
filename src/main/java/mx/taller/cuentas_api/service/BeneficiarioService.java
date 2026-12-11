package mx.taller.cuentas_api.service;

import mx.taller.cuentas_api.dto.BeneficiarioRequestDto;
import mx.taller.cuentas_api.model.Beneficiario;
import java.util.List;

public interface BeneficiarioService {
    List<Beneficiario> listarTodos();
    Beneficiario buscarPorId(Long id);
    Beneficiario crear(BeneficiarioRequestDto dto);
    Beneficiario actualizar(Long id, BeneficiarioRequestDto dto);
    void eliminar(Long id);
}
package mx.taller.cuentas_api.service.impl;

import mx.taller.cuentas_api.dto.BeneficiarioRequestDto;
import mx.taller.cuentas_api.model.Beneficiario;
import mx.taller.cuentas_api.repository.BeneficiarioRepository;
import mx.taller.cuentas_api.service.BeneficiarioService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BeneficiarioServiceImpl implements BeneficiarioService {

    private final BeneficiarioRepository repository;

    public BeneficiarioServiceImpl(BeneficiarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Beneficiario> listarTodos() {
        throw new UnsupportedOperationException("Pendiente");
    }

    @Override
    public Beneficiario buscarPorId(Long id) {
        throw new UnsupportedOperationException("Pendiente");
    }

    @Override
    public Beneficiario crear(BeneficiarioRequestDto dto) {
        throw new UnsupportedOperationException("Pendiente");
    }

    @Override
    public Beneficiario actualizar(Long id, BeneficiarioRequestDto dto) {
        throw new UnsupportedOperationException("Pendiente");
    }

    @Override
    public void eliminar(Long id) {
        throw new UnsupportedOperationException("Pendiente");
    }
}
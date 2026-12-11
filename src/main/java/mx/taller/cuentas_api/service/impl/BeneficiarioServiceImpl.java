package mx.taller.cuentas_api.service.impl;

import mx.taller.cuentas_api.dto.BeneficiarioRequestDto;
import mx.taller.cuentas_api.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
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

    private void validarCuentaDestino(String numeroCuentaDestino) {
        if (numeroCuentaDestino == null || !numeroCuentaDestino.matches("\\d{10}")) {
            throw new DatoInvalidoException("El número de cuenta destino debe tener exactamente 10 dígitos");
        }
    }

    @Override
    public List<Beneficiario> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Beneficiario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BeneficiarioNoEncontradoException(id));
    }

    @Override
    public Beneficiario crear(BeneficiarioRequestDto dto) {
        if (dto == null || dto.getAlias() == null || dto.getAlias().isBlank()) {
            throw new DatoInvalidoException("El alias es obligatorio");
        }
        validarCuentaDestino(dto.getNumeroCuentaDestino());

        Beneficiario nuevo = new Beneficiario(dto.getAlias(), dto.getNumeroCuentaDestino());
        nuevo.setActivo(true);
        return repository.save(nuevo);
    }

    @Override
    public Beneficiario actualizar(Long id, BeneficiarioRequestDto dto) {
        Beneficiario existente = buscarPorId(id);

        if (dto == null || dto.getAlias() == null || dto.getAlias().isBlank()) {
            throw new DatoInvalidoException("El alias es obligatorio");
        }
        validarCuentaDestino(dto.getNumeroCuentaDestino());

        existente.setAlias(dto.getAlias());
        existente.setNumeroCuentaDestino(dto.getNumeroCuentaDestino());
        if (dto.getActivo() != null) {
            existente.setActivo(dto.getActivo());
        }
        return repository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        Beneficiario existente = buscarPorId(id);
        repository.delete(existente);
    }
}
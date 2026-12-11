package mx.taller.cuentas_api.repository;

import mx.taller.cuentas_api.model.Beneficiario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {
    Optional<Beneficiario> findByAlias(String alias);
}
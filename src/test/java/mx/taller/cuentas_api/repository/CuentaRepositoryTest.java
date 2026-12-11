
package mx.taller.cuentas_api.repository;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.Optional;
import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.model.Cuenta;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

@DataJpaTest
class CuentaRepositoryTest {

    private final CuentaRepository repository;
    private final TestEntityManager entityManager;

    @Autowired
    CuentaRepositoryTest(CuentaRepository repository, TestEntityManager entityManager) {
        this.repository = repository;
        this.entityManager = entityManager;
    }

    @Test
    void guardarAsignaId() {
        Cuenta cuenta = new Cuenta("1000000001", "Ana López", new BigDecimal("500.00"));

        Cuenta guardada = repository.save(cuenta);

        assertNotNull(guardada.getId());
    }

    @Test
    void buscarPorIdLeeDeBaseDeDatos() {
        Cuenta cuenta = new Cuenta("1000000001", "Ana López", new BigDecimal("500.00"));
        Cuenta guardada = repository.save(cuenta);
        Long id = guardada.getId();

        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> encontrada = repository.findById(id);

        assertTrue(encontrada.isPresent());
        assertEquals("1000000001", encontrada.get().getNumero());
        assertEquals("Ana López", encontrada.get().getTitular());
        assertEquals(0, new BigDecimal("500.00").compareTo(encontrada.get().getSaldo()));
        assertEquals(EstatusCuenta.ACTIVA, encontrada.get().getEstatus());
    }

    @Test
    void buscarPorNumeroEncuentraExistenteYDevuelveVacioSiNoExiste() {
        Cuenta cuenta = new Cuenta("1000000001", "Ana López", new BigDecimal("500.00"));
        repository.save(cuenta);

        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> existente = repository.findByNumero("1000000001");
        Optional<Cuenta> inexistente = repository.findByNumero("9999999999");

        assertTrue(existente.isPresent());
        assertEquals("Ana López", existente.get().getTitular());
        assertTrue(inexistente.isEmpty());
    }

    @Test
    void eliminarBorraRegistroDeLaBase() {
        Cuenta cuenta = new Cuenta("1000000001", "Ana López", new BigDecimal("500.00"));
        Cuenta guardada = repository.save(cuenta);
        Long id = guardada.getId();

        entityManager.flush();
        entityManager.clear();

        repository.deleteById(id);
        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> eliminada = repository.findById(id);
        assertTrue(eliminada.isEmpty());
    }
}
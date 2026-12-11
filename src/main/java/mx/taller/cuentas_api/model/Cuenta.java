package mx.taller.cuentas_api.model;

import java.math.BigDecimal;
import lombok.Getter;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.util.MontoUtil;
import mx.taller.cuentas_api.enums.EstatusCuenta;

@Getter
public class Cuenta {
    private Long id;
    private String numero;
    private String titular;
    private BigDecimal saldo;
    private EstatusCuenta estatus;

    public Cuenta(String numero, String titular, BigDecimal saldoInicial) {
        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException("El titular es obligatorio");
        }
        if (saldoInicial == null || saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new MontoInvalidoException("El saldo inicial no puede ser negativo");
        }
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.estatus = EstatusCuenta.ACTIVA;
    }

    public void setId(Long id) {
        this.id = id;
    }

public void abonar(BigDecimal monto) {
    if (this.estatus == EstatusCuenta.BLOQUEADA) {
        throw new CuentaBloqueadaException("La cuenta está bloqueada y no acepta abonos");
    }
    MontoUtil.validarPositivo(monto);
    this.saldo = this.saldo.add(monto);
}

public void cargar(BigDecimal monto) {
    if (this.estatus == EstatusCuenta.BLOQUEADA) {
        throw new CuentaBloqueadaException("La cuenta está bloqueada y no acepta cargos");
    }
    MontoUtil.validarPositivo(monto);
    if (monto.compareTo(this.saldo) > 0) {
        throw new SaldoInsuficienteException("Saldo insuficiente para realizar el cargo");
    }
    this.saldo = this.saldo.subtract(monto);
}

public void bloquear() {
    this.estatus = EstatusCuenta.BLOQUEADA;
}

public void desbloquear() {
    this.estatus = EstatusCuenta.ACTIVA;
}
private void validarTitular(String titular) {
        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException("El titular es obligatorio");
        }
    }

    public void actualizarTitular(String nuevoTitular) {
        validarTitular(nuevoTitular);
        this.titular = nuevoTitular;
    }

}
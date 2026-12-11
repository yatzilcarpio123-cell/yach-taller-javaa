package mx.taller.cuentas_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "beneficiarios")
public class Beneficiario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String alias;

    @Column(name = "numero_cuenta_destino", nullable = false, length = 10)
    private String numeroCuentaDestino;

    @Column(nullable = false)
    private boolean activo = true;

    public Beneficiario() {
    }

    public Beneficiario(String alias, String numeroCuentaDestino) {
        this.alias = alias;
        this.numeroCuentaDestino = numeroCuentaDestino;
        this.activo = true;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAlias() { return alias; }
    public void setAlias(String alias) { this.alias = alias; }

    public String getNumeroCuentaDestino() { return numeroCuentaDestino; }
    public void setNumeroCuentaDestino(String numeroCuentaDestino) { this.numeroCuentaDestino = numeroCuentaDestino; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
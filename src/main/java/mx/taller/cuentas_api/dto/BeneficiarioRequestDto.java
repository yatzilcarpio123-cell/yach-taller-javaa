package mx.taller.cuentas_api.dto;

public class BeneficiarioRequestDto {
    private String alias;
    private String numeroCuentaDestino;
    private Boolean activo;

    public String getAlias() { return alias; }
    public void setAlias(String alias) { this.alias = alias; }

    public String getNumeroCuentaDestino() { return numeroCuentaDestino; }
    public void setNumeroCuentaDestino(String numeroCuentaDestino) { this.numeroCuentaDestino = numeroCuentaDestino; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}
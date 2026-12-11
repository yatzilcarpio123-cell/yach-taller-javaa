package mx.taller.cuentas_api.exception;

public class BeneficiarioNoEncontradoException extends RecursoNoEncontradoException {
    public BeneficiarioNoEncontradoException(Long id) {
        super("Beneficiario no encontrado con id: " + id);
    }
}
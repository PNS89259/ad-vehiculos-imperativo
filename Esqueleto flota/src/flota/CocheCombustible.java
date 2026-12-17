package flota;

import flota.excepciones.CombustibleIncompatibleException;
import flota.excepciones.MatriculaInvalidaException;

/**
 * Coche con motor de combustión.
 *
 * @author Departamento de Informática
 * @version 1.0
 */
// TODO (fase 2) Completa la declaración: ¿de quién hereda y qué interfaz ofrece?
public class CocheCombustible extends Coche implements Repostable {

    /**
     * Depósito de combustible del coche.
     */
    private final Deposito deposito;

    /**
     * Crea un coche de combustión con el depósito vacío.
     *
     * @param matricula         matrícula en formato oficial español
     * @param velocidadMaxima   velocidad máxima en kilómetros por hora
     * @param numeroPlazas      plazas del vehículo
     * @param capacidadDeposito capacidad del depósito en litros
     * @param tipo              combustible que admite
     * @throws MatriculaInvalidaException si la matrícula no cumple el formato
     */
    public CocheCombustible(String matricula, double velocidadMaxima, int numeroPlazas,
                            double capacidadDeposito, TipoCombustible tipo)
            throws MatriculaInvalidaException {
        super(matricula, velocidadMaxima, numeroPlazas);
        this.deposito = new Deposito(capacidadDeposito, tipo);
    }

    @Override
    public String describir() {
        return "Coche de combustión " + getMatricula() + ", " + getNumeroPlazas() + " plazas, "
                + deposito.getLitros() + "/" + deposito.getCapacidadLitros() + " l de "
                + deposito.getTipo().getDescripcion();
    }

    @Override
    public void repostar(double litros, TipoCombustible tipo) throws CombustibleIncompatibleException {
        deposito.llenar(litros, tipo);
    }

    /**
     * @deprecated El disponible es repostar(double, TipoCombustible)}
     */
    @Override
    @Deprecated
    public void repostar(double litros, char codigoCombustible) throws CombustibleIncompatibleException {
        repostar(litros, TipoCombustible.desdeCodigo(codigoCombustible));
    }

    @Override
    public double litrosDisponibles() {
        return deposito.getLitros();
    }

    @Override
    public double capacidadDeposito() {
        return deposito.getCapacidadLitros();
    }

    @Override
    public TipoCombustible getTipoCombustible() {
        return deposito.getTipo();
    }
}

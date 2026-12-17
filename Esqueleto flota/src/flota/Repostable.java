package flota;

import flota.excepciones.CombustibleIncompatibleException;

/**
 * Contrato de todo vehículo con depósito de combustible.
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public interface Repostable {

    /**
     * Reposta combustible en el vehículo.
     *
     * @param litros litros que se añaden, no negativos
     * @param tipo tipo de combustible que se está echando
     * @throws CombustibleIncompatibleException si el combustible no es el que admite el depósito
     */
    void repostar(double litros, TipoCombustible tipo) throws CombustibleIncompatibleException;

    /**
     * Reposta combustible indicando el código de una letra.
     *
     * @param litros litros que se añaden
     * @param codigoCombustible código de una letra del combustible
     * @throws CombustibleIncompatibleException si el combustible no es el que admite el depósito
     * @deprecated el código suelto no comprueba nada en tiempo de compilación; usa
     *             {@link #repostar(double, TipoCombustible)}, que recibe el tipo enumerado.
     */
    @Deprecated
    void repostar(double litros, char codigoCombustible) throws CombustibleIncompatibleException;

    /**
     * Devuelve los litros que quedan en el depósito.
     *
     * @return los litros disponibles
     */
    double litrosDisponibles();

    /**
     * Devuelve la capacidad total del depósito.
     *
     * @return la capacidad en litros
     */
    double capacidadDeposito();

    /**
     * Devuelve el combustible que admite el vehículo.
     *
     * @return el tipo de combustible
     */
    TipoCombustible getTipoCombustible();
}

package flota;

/**
 * Contrato de todo vehículo que puede cambiar su velocidad.
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public interface Acelerable {

    /** Incremento de velocidad, en kilómetros por hora, que se usa cuando no se indica otro. */
    double INCREMENTO_POR_DEFECTO = 10.0;

    /**
     * Aumenta la velocidad del vehículo.
     *
     * @param incremento kilómetros por hora que se suman, no negativos
     */
    void acelerar(double incremento);

    /**
     * Reduce la velocidad del vehículo.
     *
     * @param decremento kilómetros por hora que se restan, no negativos
     */
    void frenar(double decremento);

    /** Deja el vehículo parado. */
    void detener();
}

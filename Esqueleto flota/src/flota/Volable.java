package flota;

/**
 * Contrato de todo vehículo capaz de volar.
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public interface Volable {

    /** Altura mínima de crucero, en metros. */
    int ALTURA_MINIMA_CRUCERO = 300;

    /** Pone la aeronave en vuelo. */
    void despegar();

    /** Devuelve la aeronave a tierra y deja su altura a cero. */
    void aterrizar();

    /**
     * Sube la aeronave.
     *
     * @param metros metros que se ganan, mayores que cero
     */
    void ganarAltura(int metros);

    /**
     * Baja la aeronave.
     *
     * @param metros metros que se pierden, mayores que cero
     */
    void perderAltura(int metros);

    /**
     * Indica si la aeronave está en vuelo.
     *
     * @return {@code true} si está volando
     */
    boolean estaVolando();

    /**
     * Devuelve la altura actual.
     *
     * @return la altura en metros, {@code 0} si está en tierra
     */
    int getAlturaVuelo();
}

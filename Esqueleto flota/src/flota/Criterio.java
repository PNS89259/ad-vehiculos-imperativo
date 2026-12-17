package flota;

/**
 * Condición que un vehículo cumple o no cumple.
 *
 * <p>Tiene un único método, así que en Java 7 se implementa casi siempre con una
 * clase anónima en el punto donde se necesita.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public interface Criterio {

    /**
     * Comprueba si un vehículo cumple la condición.
     *
     * @param vehiculo vehículo que se examina
     * @return {@code true} si la cumple
     */
    boolean cumple(Vehiculo vehiculo);
}

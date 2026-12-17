package flota;

import flota.excepciones.MatriculaInvalidaException;

/**
 * Coche de la flota.
 *
 * <p>También es <strong>abstracta</strong>: los coches concretos son
 * {@link CocheCombustible}, {@link CocheElectrico} y {@link CocheHibrido}. Aquí vive
 * todo lo que comparten, para no repetirlo tres veces.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
// TODO (fase 2) Completa la declaración de esta clase:
//   - ¿existe algún coche que no sea de combustión, eléctrico o híbrido?
//   - ¿de quién hereda lo que ya tienen todos los vehículos?
//   - ¿qué interfaz de este paquete describe lo que sabe hacer un coche?
public abstract class Coche extends Vehiculo implements Acelerable {

    /** Plazas del coche, incluida la del conductor. */
    private final int numeroPlazas;

    /**
     * Crea un coche parado.
     *
     * @param matricula matrícula en formato oficial español
     * @param velocidadMaxima velocidad máxima en kilómetros por hora
     * @param numeroPlazas plazas del vehículo, mayor que cero
     * @throws MatriculaInvalidaException si la matrícula no cumple el formato
     */
    protected Coche(String matricula, double velocidadMaxima, int numeroPlazas)
            throws MatriculaInvalidaException {
        super(matricula, velocidadMaxima);
        this.numeroPlazas = numeroPlazas;
    }

    /**
     * Devuelve las plazas del coche.
     *
     * @return el número de plazas
     */
    public int getNumeroPlazas() {
        return numeroPlazas;
    }

    @Override
    public void acelerar(double incremento) {
        if (incremento < 0) {
            throw new IllegalArgumentException("El incremento no puede ser negativo: " + incremento);
        }

        fijarVelocidad(getVelocidad() + incremento);
    }

    @Override
    public void frenar(double decremento) {
        if (decremento < 0) {
            throw new IllegalArgumentException("El decremento no puede ser negativo: " + decremento);
        }

        fijarVelocidad(getVelocidad() - decremento);
    }

    @Override
    public void detener() {
        fijarVelocidad(0);
    }
}

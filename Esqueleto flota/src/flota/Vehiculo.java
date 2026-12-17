package flota;

import java.util.regex.Pattern;

import flota.excepciones.MatriculaInvalidaException;
import flota.excepciones.VelocidadNoPermitidaException;

/**
 * Vehículo de la flota.
 *
 * <p>Es la raíz de la jerarquía y es <strong>abstracta</strong>: un vehículo a secas
 * no sabría responder a {@link #describir()}. Guarda lo que tienen todos: matrícula,
 * velocidad, velocidad máxima, odómetro y posición en el plano.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
// TODO (fase 2) Completa la declaración de esta clase:
//   - ¿tiene sentido crear un objeto Vehiculo "a secas"?
//   - ¿qué interfaz del JDK hay que declarar para que Collections.sort
//     pueda ordenar una lista de vehículos por su orden natural?
public abstract class Vehiculo implements Comparable<Vehiculo> {

    // TODO (fase 2) Es una constante compartida por todos los vehículos:
    //   le falta un modificador para que nadie pueda reasignarla.
    /** Velocidad mínima, en kilómetros por hora, para circular por autopista. */
    public static final double VELOCIDAD_MINIMA_AUTOPISTA = 60.0;

    /** Formato oficial español: cuatro dígitos y tres consonantes. Se compila una sola vez. */
    private static final Pattern PATRON_MATRICULA =
            Pattern.compile("\\d{4}[BCDFGHJKLMNPRSTVWXYZ]{3}");

    /** Cuántos vehículos se han creado desde que arrancó el programa. */
    private static int totalVehiculos = 0;

    // TODO (fase 2) Se asigna en el constructor y no debe cambiar jamás:
    //   le falta un modificador.
    /** Matrícula en formato oficial español; identifica al vehículo. */
    private final String matricula;
    /** Velocidad máxima que admite el vehículo, en kilómetros por hora. */
    private final double velocidadMaxima;
    /** Velocidad actual, en kilómetros por hora. */
    private double velocidad;
    /** Distancia total recorrida. */
    private double odometro;
    /** Coordenada X de la posición actual. */
    private double posicionX;
    /** Coordenada Y de la posición actual. */
    private double posicionY;

    /**
     * Crea un vehículo parado en el origen de coordenadas.
     *
     * @param matricula matrícula en formato oficial español
     * @param velocidadMaxima velocidad máxima en kilómetros por hora, mayor que cero
     * @throws MatriculaInvalidaException si la matrícula no cumple el formato
     */
    protected Vehiculo(String matricula, double velocidadMaxima) throws MatriculaInvalidaException {
        if (matricula == null || matricula.isEmpty() || !PATRON_MATRICULA.matcher(matricula).matches()) {
            throw new MatriculaInvalidaException("Matrícula no válida: " + matricula);
        }

        this.matricula = matricula;
        this.velocidadMaxima = velocidadMaxima;
        totalVehiculos++;
    }

    /**
     * Devuelve la matrícula, que identifica al vehículo durante toda su vida.
     *
     * @return la matrícula
     */
    // TODO (fase 2) Ninguna subclase debe poder sobrescribir este método:
    //   le falta un modificador.
    public final String getMatricula() {
        return matricula;
    }

    /**
     * Devuelve la velocidad actual.
     *
     * @return la velocidad en kilómetros por hora
     */
    public double getVelocidad() {
        return velocidad;
    }

    /**
     * Devuelve la velocidad máxima que admite el vehículo.
     *
     * @return la velocidad máxima en kilómetros por hora
     */
    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    /**
     * Devuelve los kilómetros acumulados en el odómetro.
     *
     * @return la distancia total recorrida
     */
    public double getOdometro() {
        return odometro;
    }

    /**
     * Devuelve la coordenada X de la posición actual.
     *
     * @return la coordenada X
     */
    public double getPosicionX() {
        return posicionX;
    }

    /**
     * Devuelve la coordenada Y de la posición actual.
     *
     * @return la coordenada Y
     */
    public double getPosicionY() {
        return posicionY;
    }

    /**
     * Desplaza el vehículo y suma al odómetro la distancia recorrida.
     *
     * @param metrosX desplazamiento en el eje X
     * @param metrosY desplazamiento en el eje Y
     */
    public void mover(double metrosX, double metrosY) {
        this.posicionX += metrosX;
        this.posicionY += metrosY;

        double distancia = Math.sqrt(Math.pow(metrosX, 2) + Math.pow(metrosY, 2));

        this.odometro += distancia;
    }

    /**
     * Cambia la velocidad del vehículo. Solo las subclases pueden hacerlo.
     *
     * @param nuevaVelocidad velocidad en kilómetros por hora
     * @throws VelocidadNoPermitidaException si es negativa o supera la velocidad máxima
     */
    protected void fijarVelocidad(double nuevaVelocidad) {
        if (nuevaVelocidad < 0 || nuevaVelocidad > velocidadMaxima) {
            throw new VelocidadNoPermitidaException("Velocidad no permitida: " + nuevaVelocidad);
        }

        this.velocidad = nuevaVelocidad;
    }

    /**
     * Describe el vehículo en una línea legible para un listado.
     *
     * @return la descripción, distinta en cada subclase
     */
    public abstract String describir();

    /**
     * Devuelve el número de vehículos creados desde que arrancó el programa.
     *
     * @return el total de vehículos
     */
    public static int getTotalVehiculos() {
        return totalVehiculos;
    }

    @Override
    public String toString() {
        return  describir();
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) return true;
        if (otro == null || getClass() != otro.getClass()) return false;
        Vehiculo vehiculo = (Vehiculo) otro;
        return this.matricula.equals(vehiculo.matricula);
    }

    @Override
    public int hashCode() {
        return this.matricula.hashCode();
    }

    @Override
    public int compareTo(Vehiculo otro) {
        return Double.compare(this.velocidadMaxima, otro.velocidadMaxima);
    }
}

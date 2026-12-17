package flota;

import flota.excepciones.CombustibleIncompatibleException;
import flota.excepciones.ManiobraNoPermitidaException;
import flota.excepciones.MatriculaInvalidaException;

/**
 * Aeronave ligera de la flota.
 *
 * <p>Acelera como cualquier vehículo, vuela y reposta: implementa tres interfaces.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
// TODO (fase 2) Completa la declaración: la aeronave NO es un coche.
//   Hereda de la raíz de la jerarquía y ofrece TRES interfaces de este paquete.
public class Aeronave extends Vehiculo implements Acelerable, Volable, Repostable {

    /**
     * Nombre con el que se conoce a la aeronave.
     */
    private final String nombre;
    /**
     * Pasajeros que admite.
     */
    private final int capacidadPasajeros;
    /**
     * Depósito de combustible de la aeronave.
     */
    private final Deposito deposito;
    /**
     * Altura actual en metros; cero si está en tierra.
     */
    private int alturaVuelo;
    /**
     * Cierto mientras la aeronave está en vuelo.
     */
    private boolean volando;

    /**
     * Crea una aeronave en tierra, parada y con el depósito vacío.
     *
     * @param matricula          matrícula en formato oficial español
     * @param velocidadMaxima    velocidad máxima en kilómetros por hora
     * @param capacidadPasajeros pasajeros que admite
     * @param nombre             nombre con el que se conoce a la aeronave
     * @param capacidadDeposito  capacidad del depósito en litros
     * @param tipo               combustible que admite
     * @throws MatriculaInvalidaException si la matrícula no cumple el formato
     */
    public Aeronave(String matricula, double velocidadMaxima, int capacidadPasajeros,
                    String nombre, double capacidadDeposito, TipoCombustible tipo)
            throws MatriculaInvalidaException {
        super(matricula, velocidadMaxima);
        this.nombre = nombre;
        this.capacidadPasajeros = capacidadPasajeros;
        this.deposito = new Deposito(capacidadDeposito, tipo);
        this.alturaVuelo = 0;
        this.volando = false;
    }

    /**
     * Devuelve el nombre de la aeronave.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve cuántos pasajeros admite.
     *
     * @return la capacidad de pasajeros
     */
    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    @Override
    public String describir() {
        String estado = estaVolando() ? ("volando a " + getAlturaVuelo() + " m") : "en tierra";

        return "Aeronave " + getNombre() + " (" + getMatricula() + "), "
                + getCapacidadPasajeros() + " pasajeros, " + estado;
    }

    @Override
    public void acelerar(double incremento) {
        if (incremento <= 0) {
            throw new IllegalArgumentException("El incremento no puede ser negativo: " + incremento);
        }

        fijarVelocidad(getVelocidad() + incremento);
    }

    @Override
    public void frenar(double decremento) {
        if (decremento <= 0) {
            throw new IllegalArgumentException("El decremento no puede ser negativo: " + decremento);
        }

        fijarVelocidad(getVelocidad() - decremento);
    }

    @Override
    public void detener() {
        fijarVelocidad(0);
    }

    @Override
    public void despegar() {
        if (volando) {
            throw new ManiobraNoPermitidaException("La aeronave ya está volando.");
        }

        this.volando = true;
        this.alturaVuelo = Volable.ALTURA_MINIMA_CRUCERO;
    }

    @Override
    public void aterrizar() {
        if (!volando) {
            throw new ManiobraNoPermitidaException("La aeronave está en tierra.");
        }

        this.volando = false;
        this.alturaVuelo = 0;
    }

    @Override
    public void ganarAltura(int metros) {
        if (!volando) {
            throw new ManiobraNoPermitidaException("No puede ganar altura si no está volando.");
        }

        if (metros < 0) {
            throw new IllegalArgumentException("Metros no puede ser negativo: " + metros);
        }

        this.alturaVuelo += metros;
    }

    @Override
    public void perderAltura(int metros) {
        if (!volando) {
            throw new ManiobraNoPermitidaException("No puede ganar altura si no está volando.");
        }

        if (metros < 0) {
            throw new IllegalArgumentException("Metros no puede ser negativo: " + metros);
        }

        if (this.alturaVuelo - metros < Volable.ALTURA_MINIMA_CRUCERO) {
            throw new ManiobraNoPermitidaException("No puedes descender de " + Volable.ALTURA_MINIMA_CRUCERO + " en pleno vuelo");
        }

        this.alturaVuelo -= metros;
    }

    @Override
    public boolean estaVolando() {
        return volando;
    }

    @Override
    public int getAlturaVuelo() {
        return alturaVuelo;
    }

    @Override
    public void repostar(double litros, TipoCombustible tipo) throws CombustibleIncompatibleException {
        if (volando) {
            throw new ManiobraNoPermitidaException("No se puede repostar mientras se está volando");
        }
    }

    /**
     * @deprecated Usar repostar(double litros, TipoCombustible tipo)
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

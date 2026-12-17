package flota;

import flota.excepciones.CargaInsuficienteException;

/**
 * Batería de un vehículo eléctrico o híbrido.
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public class Bateria {

    /**
     * Capacidad máxima de la batería, en kilovatios hora.
     */
    private final double capacidadMaximaKwh;
    /**
     * Energía almacenada ahora mismo, en kilovatios hora.
     */
    private double estadoCargaKwh;

    /**
     * Crea una batería con una carga inicial.
     *
     * @param capacidadMaximaKwh capacidad máxima en kilovatios hora, mayor que cero
     * @param estadoCargaKwh     carga inicial, entre cero y la capacidad máxima
     */
    public Bateria(double capacidadMaximaKwh, double estadoCargaKwh) {
        this.capacidadMaximaKwh = capacidadMaximaKwh;
        this.estadoCargaKwh = estadoCargaKwh;
    }

    /**
     * Carga la batería sin superar nunca su capacidad máxima.
     *
     * @param kilovatiosHora energía que se intenta meter, no negativa
     */
    public void cargar(double kilovatiosHora) {
        if (kilovatiosHora < 0) {
            throw new IllegalArgumentException("La energía a cargar no puede ser negativa: " + kilovatiosHora);
        }
        this.estadoCargaKwh += kilovatiosHora;
        if (this.estadoCargaKwh > this.capacidadMaximaKwh) {
            this.estadoCargaKwh = this.capacidadMaximaKwh;
        }
    }

    /**
     * Consume energía de la batería.
     *
     * @param kilovatiosHora energía necesaria
     * @return la energía realmente consumida
     * @throws CargaInsuficienteException si la batería no tiene esa energía
     */
    public double descargar(double kilovatiosHora) throws CargaInsuficienteException {
        if (kilovatiosHora < 0) {
            throw new IllegalArgumentException("La energía solicitada no puede ser negativa: " + kilovatiosHora);
        }
        if (kilovatiosHora > this.estadoCargaKwh) {
            throw new CargaInsuficienteException("Carga insuficiente. Solicitado: "
                    + kilovatiosHora + " kWh, disponible: " + this.estadoCargaKwh + " kWh");
        }
        this.estadoCargaKwh -= kilovatiosHora;
        return kilovatiosHora;
    }

    /**
     * Devuelve la carga actual.
     *
     * @return la carga en kilovatios hora
     */
    public double getEstadoCargaKwh() {
        return estadoCargaKwh;
    }

    /**
     * Devuelve la capacidad máxima de la batería.
     *
     * @return la capacidad en kilovatios hora
     */
    public double getCapacidadMaximaKwh() {
        return capacidadMaximaKwh;
    }

    /**
     * Devuelve el porcentaje de carga.
     *
     * @return un valor entre {@code 0} y {@code 100}
     */
    public double porcentaje() {
        return estadoCargaKwh * 100 / capacidadMaximaKwh;
    }
}

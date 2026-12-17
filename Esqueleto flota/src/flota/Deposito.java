package flota;

import flota.excepciones.CombustibleIncompatibleException;

/**
 * Depósito de combustible de un vehículo.
 *
 * <p>Un depósito conoce su capacidad, el tipo de combustible que admite y los litros
 * que contiene en cada momento. No es un vehículo ni hereda de ninguno: es una pieza
 * que los vehículos que gastan combustible <em>tienen</em>.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public class Deposito {

    /**
     * Capacidad total del depósito, en litros.
     */
    private final double capacidadLitros;
    /**
     * Combustible que admite el depósito.
     */
    private final TipoCombustible tipo;
    /**
     * Litros que contiene ahora mismo.
     */
    private double litros;

    /**
     * Crea un depósito vacío.
     *
     * @param capacidadLitros capacidad total en litros, mayor que cero
     * @param tipo            tipo de combustible que admite
     * @throws IllegalArgumentException si la capacidad no es mayor que cero
     */
    public Deposito(double capacidadLitros, TipoCombustible tipo) {
        if (capacidadLitros <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero: " + capacidadLitros);
        }
        this.capacidadLitros = capacidadLitros;
        this.tipo = tipo;
        this.litros = 0;
    }

    /**
     * Añade combustible al depósito.
     *
     * <p>Si la cantidad supera lo que cabe, el depósito queda lleno y el sobrante
     * se devuelve para evitar perder dicha cantidad.</p>
     *
     * @param litrosAnadidos litros que se intentan añadir, no negativos
     * @param tipoAnadido    tipo de combustible que se está echando
     * @return los litros que no han cabido, o {@code 0} si ha entrado todo
     * @throws CombustibleIncompatibleException si el combustible no es el del depósito
     * @throws IllegalArgumentException         si la cantidad es negativa
     */
    public double llenar(double litrosAnadidos, TipoCombustible tipoAnadido)
            throws CombustibleIncompatibleException {
        if (litrosAnadidos < 0) {
            throw new IllegalArgumentException("La cantidad a añadir no puede ser negativa: " + litrosAnadidos);
        }
        if (tipoAnadido != this.tipo) {
            throw new CombustibleIncompatibleException(this.tipo, tipoAnadido);
        }

        double espacioDisponible = this.capacidadLitros - this.litros;
        if (litrosAnadidos > espacioDisponible) {
            double sobrante = litrosAnadidos - espacioDisponible;
            this.litros = this.capacidadLitros;
            return sobrante;
        } else {
            this.litros += litrosAnadidos;
            return 0.0;
        }
    }

    /**
     * Saca combustible del depósito.
     *
     * <p>Si los litros pedidos superan los disponibles en el depósito, este queda
     * completamente vacío y se sirven únicamente los litros que quedaban.</p>
     *
     * @param litrosPedidos litros que se necesitan, sin ser número negativo
     * @return los litros realmente servidos: coinciden con {@code litrosPedidos} si había suficiente
     * combustible, o con todos los litros disponibles si no había suficiente
     * @throws IllegalArgumentException si la cantidad pedida es negativa
     */
    public double consumir(double litrosPedidos) {
        if (litrosPedidos < 0) {
            throw new IllegalArgumentException("La cantidad pedida no puede ser negativa: " + litrosPedidos);
        }

        double litrosServidos;

        if (litrosPedidos > this.litros) {
            litrosServidos = this.litros;
            this.litros = 0.0;
        } else {
            litrosServidos = litrosPedidos;
            this.litros -= litrosPedidos;
        }

        return litrosServidos;
    }

    /**
     * Devuelve los litros que contiene ahora mismo el depósito.
     *
     * @return los litros disponibles
     */
    public double getLitros() {
        return litros;
    }

    /**
     * Devuelve la capacidad total del depósito.
     *
     * @return la capacidad en litros
     */
    public double getCapacidadLitros() {
        return capacidadLitros;
    }

    /**
     * Devuelve el tipo de combustible que admite este depósito.
     *
     * @return el tipo de combustible
     */
    public TipoCombustible getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return String.format("%.1f/%.1f l de %s", litros, capacidadLitros, tipo.getDescripcion());
    }
}

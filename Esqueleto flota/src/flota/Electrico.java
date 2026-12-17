package flota;

/**
 * Contrato de todo vehículo con batería.
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public interface Electrico {

    /**
     * Mete energía en la batería.
     *
     * @param kilovatiosHora energía que se aporta, no negativa
     */
    void cargarBateria(double kilovatiosHora);

    /**
     * Devuelve la energía almacenada.
     *
     * @return los kilovatios hora disponibles
     */
    double totalCargaBateria();

    /**
     * Devuelve el porcentaje de carga de la batería.
     *
     * @return un valor entre {@code 0} y {@code 100}
     */
    double porcentajeCarga();
}

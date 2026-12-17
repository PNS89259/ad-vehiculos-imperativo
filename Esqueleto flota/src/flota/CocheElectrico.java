package flota;

import flota.excepciones.MatriculaInvalidaException;

/**
 * Coche con motor eléctrico.
 *
 * @author Departamento de Informática
 * @version 1.0
 */
// TODO (fase 2) Completa la declaración: ¿de quién hereda y qué interfaz ofrece?
public class CocheElectrico extends Coche implements Electrico {

    /** Batería de tracción del coche. */
    private final Bateria bateria;

    /**
     * Crea un coche eléctrico con la batería a cero.
     *
     * @param matricula matrícula en formato oficial español
     * @param velocidadMaxima velocidad máxima en kilómetros por hora
     * @param numeroPlazas plazas del vehículo
     * @param capacidadBateriaKwh capacidad de la batería en kilovatios hora
     * @throws MatriculaInvalidaException si la matrícula no cumple el formato
     */
    public CocheElectrico(String matricula, double velocidadMaxima, int numeroPlazas,
                          double capacidadBateriaKwh) throws MatriculaInvalidaException {
        super(matricula, velocidadMaxima, numeroPlazas);
        this.bateria = new Bateria(capacidadBateriaKwh, 0);
    }

    @Override
    public String describir() {
        return "Coche eléctrico " + getMatricula() + ", " + getNumeroPlazas() + " plazas, batería al "
                + (int) bateria.porcentaje() + " %";
    }

    @Override
    public void cargarBateria(double kilovatiosHora) {
        bateria.cargar(kilovatiosHora);
    }

    @Override
    public double totalCargaBateria() {
        return bateria.getEstadoCargaKwh();
    }

    @Override
    public double porcentajeCarga() {
        return bateria.porcentaje();
    }
}
